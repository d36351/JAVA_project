package  game.menu;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.imageio.ImageIO;

public class ButtonSplitter {
    private static final Path INPUT = Paths.get("src","assets", "image", "setting_buttons.png");
    private static final Path CONFIG_PATH = Paths.get("src","assets", "image", "button_splitter.json");
    private static final Pattern CONFIG_PATTERN = Pattern.compile(
            "^\\s*\\{\\s*\"scale\"\\s*:\\s*(\\d+)\\s*,\\s*\"buttons\"\\s*:\\s*\\{(.*)\\}\\s*\\}\\s*$",
            Pattern.DOTALL);
    private static final Pattern BUTTON_PATTERN = Pattern.compile(
            "\"([A-Za-z0-9_-]+)\"\\s*:\\s*\\[\\s*(-?\\d+)\\s*,\\s*(-?\\d+)\\s*,\\s*(-?\\d+)\\s*,\\s*(-?\\d+)\\s*\\]");
    private static Map<String, BufferedImage> cachedImages;

    public static void main(String[] args) throws IOException {
        System.out.println("Loaded " + splitButtons().size() + " button images.");
    }

    public static synchronized Map<String, BufferedImage> splitButtons() throws IOException {
        if (cachedImages != null) {
            return cachedImages;
        }

        BufferedImage sheet = ImageIO.read(INPUT.toFile());
        if (sheet == null) {
            throw new IOException("Could not read sprite sheet: " + INPUT);
        }

        ButtonConfig config = readConfig();
        Map<String, BufferedImage> images = new LinkedHashMap<>();
        for (Map.Entry<String, int[]> entry : config.buttons.entrySet()) {
            int[] rect = entry.getValue();
            long x = (long) rect[0] * config.scale;
            long y = (long) rect[1] * config.scale;
            long width = (long) rect[2] * config.scale;
            long height = (long) rect[3] * config.scale;
            if (x + width > sheet.getWidth() || y + height > sheet.getHeight()) {
                throw new IOException("Crop is outside the sprite sheet: " + entry.getKey());
            }

            images.put(entry.getKey(), sheet.getSubimage(
                    (int) x, (int) y, (int) width, (int) height));
        }
        cachedImages = Collections.unmodifiableMap(images);
        return cachedImages;
    }

    public static BufferedImage getButtonImage(String name) throws IOException {
        BufferedImage image = splitButtons().get(name);
        if (image == null) {
            throw new IllegalArgumentException("Unknown button image name: " + name);
        }
        return image;
    }

    private static ButtonConfig readConfig() throws IOException {
        String json = new String(Files.readAllBytes(CONFIG_PATH), StandardCharsets.UTF_8);
        Matcher configMatcher = CONFIG_PATTERN.matcher(json);
        if (!configMatcher.matches()) {
            throw new IOException("Invalid button splitter JSON: " + CONFIG_PATH);
        }

        int scale = parseInt(configMatcher.group(1), "scale");
        if (scale <= 0) {
            throw new IOException("The scale must be greater than zero.");
        }

        String buttonJson = configMatcher.group(2);
        Matcher buttonMatcher = BUTTON_PATTERN.matcher(buttonJson);
        Map<String, int[]> buttons = new LinkedHashMap<>();
        int previousEnd = 0;
        while (buttonMatcher.find()) {
            String separator = buttonJson.substring(previousEnd, buttonMatcher.start()).trim();
            if (buttons.isEmpty() ? !separator.isEmpty() : !",".equals(separator)) {
                throw new IOException("Invalid button list in " + CONFIG_PATH);
            }

            String name = buttonMatcher.group(1);
            int[] rect = new int[4];
            for (int i = 0; i < rect.length; i++) {
                rect[i] = parseInt(buttonMatcher.group(i + 2), name);
            }
            if (rect[0] < 0 || rect[1] < 0 || rect[2] <= 0 || rect[3] <= 0) {
                throw new IOException("Invalid crop dimensions for button: " + name);
            }
            if (buttons.put(name, rect) != null) {
                throw new IOException("Duplicate button name: " + name);
            }
            previousEnd = buttonMatcher.end();
        }

        if (buttons.isEmpty() || !buttonJson.substring(previousEnd).trim().isEmpty()) {
            throw new IOException("Invalid or empty button list in " + CONFIG_PATH);
        }
        return new ButtonConfig(scale, buttons);
    }

    private static int parseInt(String value, String field) throws IOException {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IOException("Invalid integer for " + field + " in " + CONFIG_PATH, e);
        }
    }

    private static class ButtonConfig {
        private final int scale;
        private final Map<String, int[]> buttons;

        private ButtonConfig(int scale, Map<String, int[]> buttons) {
            this.scale = scale;
            this.buttons = buttons;
        }
    }
}

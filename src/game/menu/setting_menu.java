
package  game.menu;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.JSlider;
import javax.swing.border.EmptyBorder;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class setting_menu {

    private JFrame frame;
    private JSlider volumeSlider;
    private JLabel volumeLabel;

    private static final Path CONFIG_PATH =
        Paths.get("game", "config", "mainConfig.json");

    private static final Gson gson =
        new GsonBuilder().setPrettyPrinting().create();

    // 設定資料
    public static class Config {
        public int volume = 50;
    }

    private Config config;

    public setting_menu(int option) {

        config = loadConfig();

        frame = new JFrame("GAME SETTINGS");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(450, 350);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        // 主背景
        JPanel background = new JPanel();
        background.setBackground(new Color(15, 12, 25));
        background.setBorder(new EmptyBorder(30, 35, 30, 35));
        background.setLayout(new BoxLayout(
            background, BoxLayout.Y_AXIS
        ));

        // 標題
        JLabel title = new JLabel("GAME SETTINGS");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(190, 130, 255));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("CUSTOMIZE YOUR EXPERIENCE");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 11));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 分隔線
        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(90, 65, 130));
        separator.setMaximumSize(new Dimension(380, 1));

        // 音量標籤
        volumeLabel = new JLabel();
        volumeLabel.setFont(new Font("Arial", Font.BOLD, 17));
        volumeLabel.setForeground(Color.WHITE);
        volumeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // 音量滑桿
        volumeSlider = new JSlider(0, 100, config.volume);
        volumeSlider.setOpaque(false);
        volumeSlider.setForeground(new Color(180, 110, 255));
        volumeSlider.setMajorTickSpacing(25);
        volumeSlider.setPaintTicks(true);
        volumeSlider.setPaintLabels(true);
        volumeSlider.setAlignmentX(Component.CENTER_ALIGNMENT);
        volumeSlider.setMaximumSize(new Dimension(380, 65));

        updateVolumeLabel();

        volumeSlider.addChangeListener(e -> {
            config.volume = volumeSlider.getValue();
            updateVolumeLabel();

            // 拖曳結束時才寫入 JSON
            if (!volumeSlider.getValueIsAdjusting()) {
                saveConfig();
            }
        });

        // 返回按鈕
        JButton backButton = new JButton("BACK");
        styleButton(backButton);

        backButton.addActionListener(e -> {
            saveConfig();
            frame.dispose();
            new main_menu();
        });

        // 版面配置
        background.add(title);
        background.add(Box.createVerticalStrut(5));
        background.add(subtitle);
        background.add(Box.createVerticalStrut(25));
        background.add(separator);
        background.add(Box.createVerticalStrut(25));
        background.add(volumeLabel);
        background.add(Box.createVerticalStrut(15));
        background.add(volumeSlider);
        background.add(Box.createVerticalGlue());
        background.add(Box.createVerticalStrut(20));
        background.add(backButton);

        frame.setContentPane(background);
        frame.setVisible(true);
    }

    // 更新音量文字
    private void updateVolumeLabel() {
        volumeLabel.setText(
            "VOLUME     " + volumeSlider.getValue() + "%"
        );
    }

    // 按鈕樣式
    private void styleButton(JButton button) {

        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(100, 55, 160));
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(10, 30, 10, 30));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.setMaximumSize(new Dimension(180, 45));
    }

    // 讀取 JSON
    private Config loadConfig() {

        try {
            if (Files.exists(CONFIG_PATH)) {
                String json = Files.readString(CONFIG_PATH);
                Config data = gson.fromJson(json, Config.class);

                if (data != null) {
                    data.volume = Math.max(
                        0, Math.min(100, data.volume)
                    );
                    return data;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return new Config();
    }

    // 儲存 JSON
    private void saveConfig() {

        try {
            Files.createDirectories(CONFIG_PATH.getParent());

            String json = gson.toJson(config);

            Files.writeString(
                CONFIG_PATH,
                json,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

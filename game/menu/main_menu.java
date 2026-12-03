package game.menu;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Map;
import javax.swing.*;
import game.menu.*;
import game.game_panel.*;
import game.game_panel.game_start;

public class main_menu {
    private JFrame frame;
    private JButton startButton;
    private JButton exitButton;
    private JButton settingButton;

    public main_menu() {
        frame = new JFrame("Main Menu");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocation(0, 0);
        frame.setSize(1600, 1200);
        Map<String, BufferedImage> buttonImages = loadButtonImages();
        JButton newGameButton = new JButton("New Game");
        newGameButton.setIcon(createButtonIcon(buttonImages, "play"));
        styleMenuButton(newGameButton);
        newGameButton.addActionListener(e -> {
            game_start game = new game_start(0);
            frame.dispose(); 
        });
        
        //跳至遊戲本體

        JButton continueButton = new JButton("Continue");
        continueButton.setIcon(createButtonIcon(buttonImages, "play"));
        styleMenuButton(continueButton);
        continueButton.addActionListener(e -> {
            game_start game = new game_start(1);
            frame.dispose(); 
        });
        //


        exitButton = new JButton("Exit");
        exitButton.setIcon(createButtonIcon(buttonImages, "close"));
        styleMenuButton(exitButton);
        exitButton.addActionListener(e -> System.exit(0));
        //結束運行
        settingButton = new JButton("Settings");
        settingButton.setIcon(createButtonIcon(buttonImages, "settings"));
        styleMenuButton(settingButton);
        settingButton.addActionListener(e -> {
            new setting_menu(0);
            frame.dispose(); // Close the main menu when opening settings
        });
        //跳至設定選單
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
        //
        frame.add(newGameButton);
        if(new gameBuffer_read().isGameStarted()){
            frame.add(continueButton);
        }
        frame.add(settingButton);
        frame.add(exitButton);
        //
        
        //frame.pack();
        frame.setVisible(true);
        //介面渲染
    }

    private void styleMenuButton(JButton button) {
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setOpaque(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setHorizontalTextPosition(SwingConstants.RIGHT);
        button.setIconTextGap(12);
    }

    private Map<String, BufferedImage> loadButtonImages() {
        try {
            return ButtonSplitter_AI.splitButtons();
        } catch (IOException e) {
            throw new IllegalStateException("Could not load button images from the sprite sheet.", e);
        }
    }

    private ImageIcon createButtonIcon(Map<String, BufferedImage> images, String name) {
        BufferedImage image = images.get(name);
        if (image == null) {
            throw new IllegalStateException("Button image is not defined in button_splitter.json: " + name);
        }
        Image scaledImage = image.getScaledInstance(64, 64, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage);
    }
}

package game.menu;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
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

    // 統一管理配色
    private final Color BG_COLOR = new Color(28, 32, 38);        // 視窗背景色
    private final Color BTN_BG = new Color(45, 52, 64);          // 按鈕底色
    private final Color BTN_HOVER_BG = new Color(70, 82, 100);   // 滑鼠懸停底色
    private final Color BTN_BORDER = new Color(200, 210, 225);   // 按鈕外框顏色

    public main_menu() {
        frame = new JFrame("Main Menu");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1600, 1200);
        frame.setLocationRelativeTo(null);

        // 1. 更改視窗背景顏色（必須設在 ContentPane 上）
        frame.getContentPane().setBackground(BG_COLOR);

        Map<String, BufferedImage> buttonImages = loadButtonImages();

        JButton newGameButton = new JButton("New Game");
        newGameButton.setIcon(createButtonIcon(buttonImages, "play"));
        styleMenuButton(newGameButton);
        newGameButton.addActionListener(e -> {
            game_start game = new game_start(0);
            frame.dispose();
        });

        JButton continueButton = new JButton("Continue");
        continueButton.setIcon(createButtonIcon(buttonImages, "play"));
        styleMenuButton(continueButton);
        continueButton.addActionListener(e -> {
            game_start game = new game_start(1);
            frame.dispose();
        });

        settingButton = new JButton("Settings");
        settingButton.setIcon(createButtonIcon(buttonImages, "settings"));
        styleMenuButton(settingButton);
        settingButton.addActionListener(e -> {
            new setting_menu(0);
            frame.dispose();
        });

        exitButton = new JButton("Exit");
        exitButton.setIcon(createButtonIcon(buttonImages, "close"));
        styleMenuButton(exitButton);
        exitButton.addActionListener(e -> System.exit(0));

        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setOpaque(false); // 保持透明，讓底層 frame 的背景色透出來

        menuPanel.add(newGameButton);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        if (new gameBuffer_read().isGameStarted()) {
            menuPanel.add(continueButton);
            menuPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        }

        menuPanel.add(settingButton);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        menuPanel.add(exitButton);

        frame.setLayout(new GridBagLayout());
        frame.add(menuPanel, new GridBagConstraints());

        frame.setVisible(true);
    }

    private void styleMenuButton(JButton button) {
        // 2. 開啟底色與外框繪製
        button.setFocusPainted(false);
        button.setBorderPainted(true);
        button.setContentAreaFilled(true);
        button.setOpaque(true);

        // 3. 設定按鍵底色、文字顏色與字體
        button.setBackground(BTN_BG);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 24));

        // 4. 增加按鍵外框（外層線框 + 內層留白）
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BTN_BORDER, 2),
            BorderFactory.createEmptyBorder(8, 16, 8, 16)
        ));

        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setHorizontalTextPosition(SwingConstants.RIGHT);
        button.setIconTextGap(16);

        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        Dimension fixedSize = new Dimension(280, 80); // 加上外框與內距後稍微加大尺寸
        button.setPreferredSize(fixedSize);
        button.setMaximumSize(fixedSize);

        // （選用）滑鼠移過去時變色，增加選單回饋感
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(BTN_HOVER_BG);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(BTN_BG);
            }
        });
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
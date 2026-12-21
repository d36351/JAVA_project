
package game.game_panel;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

import game.object.player;

public class panel {
    public player p;
    public GamePanel gp;
    
    public panel(player pl){
        p=pl;
    }

    public JPanel createPanel() {
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(
            new BoxLayout(controlPanel, BoxLayout.Y_AXIS)
        );

        controlPanel.setPreferredSize(new Dimension(240, 0));
        controlPanel.setBackground(new Color(25, 22, 40));
        controlPanel.setBorder(
            new EmptyBorder(35, 20, 35, 20)
        );

        // 標題
        JLabel titleLabel = new JLabel("GAME STATUS");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setForeground(new Color(190, 155, 255));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 分數
        JLabel scoreLabel = new JLabel("Score: 0");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 18));
        scoreLabel.setForeground(Color.WHITE);
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 血量
        JLabel healthLabel = new JLabel(
            "Health: " + p.getHealth()
        );
        healthLabel.setFont(new Font("Arial", Font.BOLD, 18));
        healthLabel.setForeground(new Color(120, 230, 160));
        healthLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        p.addHealthListener(event -> {
            int health = (int) event.getNewValue();
            System.err.println("1");
            SwingUtilities.invokeLater(() -> {
                healthLabel.setText("Health: " + health);
            });
        });

        gp.addScoreListener(event -> {
            int score = (int) event.getNewValue();
            System.err.println("1");
            SwingUtilities.invokeLater(() -> {
                scoreLabel.setText("Score: " + score);
            });
        });

        // 資訊區塊
        JPanel statusPanel = new JPanel();
        statusPanel.setLayout(
            new BoxLayout(statusPanel, BoxLayout.Y_AXIS)
        );
        statusPanel.setBackground(new Color(43, 36, 64));
        statusPanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(130, 95, 200), 2
                ),
                new EmptyBorder(20, 10, 20, 10)
            )
        );

        statusPanel.add(scoreLabel);
        statusPanel.add(Box.createVerticalStrut(25));
        statusPanel.add(healthLabel);

        // 按鈕
        JButton settingsButton = new JButton("SETTINGS");
        JButton backButton = new JButton("EXIT");

        styleButton(settingsButton);
        styleButton(backButton);

        /*settingsButton.addActionListener(e -> {
            GamePanel.paused = true;
            new setting_menu(1);
        });*/

        backButton.addActionListener(e -> {
            GamePanel.paused = true;
            closeOption(0);
        });

        controlPanel.add(titleLabel);
        controlPanel.add(Box.createVerticalStrut(45));
        controlPanel.add(statusPanel);
        controlPanel.add(Box.createVerticalGlue());
        controlPanel.add(settingsButton);
        controlPanel.add(Box.createVerticalStrut(15));
        controlPanel.add(backButton);

        return controlPanel;
    }

    // 按鈕外觀
    private void styleButton(JButton button) {
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(75, 55, 110));
        button.setFocusPainted(false);
        button.setBorder(
            BorderFactory.createLineBorder(
                new Color(170, 130, 255), 2
            )
        );
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(200, 45));
        button.setPreferredSize(new Dimension(200, 45));
        button.setCursor(
            java.awt.Cursor.getPredefinedCursor(
                java.awt.Cursor.HAND_CURSOR
            )
        );
    }

    public void closeOption(int i) {

        JFrame optionFrame = new JFrame("Exit Game");
        JLabel L=new JLabel();
        JButton exitButton = new JButton("Exit");
        JButton resumeButton = new JButton("Resume");
        JButton restartButton = new JButton("Restart");
        if(i==0){
            optionFrame.setTitle("Paused Game");
            exitButton.addActionListener(e -> {
            game_start.gameClose();
            optionFrame.dispose();
        });

        resumeButton.addActionListener(e -> {
            optionFrame.dispose();
            GamePanel.paused = false;
            GamePanel.restartFrame();
        });

        restartButton.addActionListener(e -> {
            restart();
            optionFrame.dispose();
        });

        // 對話框外觀
        optionFrame.getContentPane().setBackground(
            new Color(25, 22, 40)
        );
        optionFrame.setLayout(
            new BoxLayout(optionFrame.getContentPane(), BoxLayout.Y_AXIS)
        );

        styleButton(resumeButton);
        styleButton(restartButton);
        styleButton(exitButton);
        styleLabel(L, i);
        L.setText("Paused Game");
        optionFrame.add(L);
        optionFrame.add(Box.createVerticalStrut(15));
        optionFrame.add(Box.createVerticalStrut(15));
        optionFrame.add(resumeButton);
        optionFrame.add(restartButton);
        optionFrame.add(Box.createVerticalStrut(10));
        optionFrame.add(exitButton);
        optionFrame.add(Box.createVerticalStrut(15));

        optionFrame.pack();
        optionFrame.setLocationRelativeTo(null);
        optionFrame.setVisible(true);

        }else if(i==1){
            optionFrame.setTitle("Lose Game");
            exitButton.addActionListener(e -> {
            game_start.gameClose();
            optionFrame.dispose();
        });

        restartButton.addActionListener(e -> {
            restart();
            optionFrame.dispose();
        });

        // 對話框外觀
        optionFrame.getContentPane().setBackground(
            new Color(25, 22, 40)
        );
        optionFrame.setLayout(
            new BoxLayout(optionFrame.getContentPane(), BoxLayout.Y_AXIS)
        );

        styleButton(resumeButton);
        styleButton(restartButton);
        styleButton(exitButton);
        styleLabel(L, i);
        L.setText("YOU LOSE");
        optionFrame.add(L);
        optionFrame.add(Box.createVerticalStrut(10));
        optionFrame.add(restartButton);
        optionFrame.add(Box.createVerticalStrut(10));
        optionFrame.add(exitButton);
        optionFrame.add(Box.createVerticalStrut(15));

        optionFrame.pack();
        optionFrame.setLocationRelativeTo(null);
        optionFrame.setVisible(true);
        }else if(i==2){
optionFrame.setTitle("Win Game");
            exitButton.addActionListener(e -> {
            game_start.gameClose();
            optionFrame.dispose();
        });

        restartButton.addActionListener(e -> {
            restart();
            optionFrame.dispose();
        });

        // 對話框外觀
        optionFrame.getContentPane().setBackground(
            new Color(25, 22, 40)
        );
        optionFrame.setLayout(
            new BoxLayout(optionFrame.getContentPane(), BoxLayout.Y_AXIS)
        );

        styleButton(resumeButton);
        styleButton(restartButton);
        styleButton(exitButton);
        L.setText("YOU WIN!");
        optionFrame.add(L);
        styleLabel(L, i);
        optionFrame.add(Box.createVerticalStrut(10));
        optionFrame.add(restartButton);
        optionFrame.add(Box.createVerticalStrut(10));
        optionFrame.add(exitButton);
        optionFrame.add(Box.createVerticalStrut(15));

        optionFrame.pack();
        optionFrame.setLocationRelativeTo(null);
        optionFrame.setVisible(true);

        }
        // 保留原本按鈕事件
        
    }
    private void styleLabel(JLabel label, int i) {

    label.setFont(new Font("Arial", Font.BOLD, 32));

    if (i == 0) {
        label.setForeground(new Color(180, 180, 255));
    } else if (i == 1) {
        label.setForeground(new Color(255, 85, 85));
    } else {
        label.setForeground(new Color(100, 255, 150));
    }

    label.setHorizontalAlignment(SwingConstants.CENTER);
    label.setAlignmentX(Component.CENTER_ALIGNMENT);

    label.setBorder(
        BorderFactory.createEmptyBorder(15, 30, 15, 30)
    );

    label.setOpaque(false);
}
    static public void restart(){

        game_start.gameClose();
        GamePanel.paused = false;
        new game_start(0);
        
    }
    
}

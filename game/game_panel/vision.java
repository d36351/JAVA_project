package game.game_panel;

import game.menu.main_menu;
import java.awt.BorderLayout;
import java.awt.Color; // 1. 匯入 Color 類別
import javax.swing.JButton;
import javax.swing.JFrame;

public class vision {
    JFrame frame = new JFrame("Game Vision");

    public void gameVision() {
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            main_menu menu = new main_menu();
            game_start.gameClose();
        });
        // frame.add(backButton, BorderLayout.SOUTH);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1600, 1200);

        // 2. 更改背景顏色（需透過 getContentPane() 設定，也可改用 new Color(R, G, B) 自訂顏色）
        frame.getContentPane().setBackground(new Color(108, 59, 170));

        // 3. 讓視窗在螢幕正中央顯示（必須放在 setSize 之後、setVisible 之前）
        frame.setLocationRelativeTo(null);

        frame.setVisible(true);
        // game start
    }

    public void visionClose() {
        frame.dispose();
        // game start
    } // 補上原先缺少的結尾大括號
}
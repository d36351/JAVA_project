package game.game_panel;

import game.menu.main_menu;
import java.awt.BorderLayout;
import java.awt.Color; // 1. 匯入 Color 類別
import javax.swing.JButton;
import javax.swing.JFrame;

public class vision {
    // 保留 main 的 static 宣告，確保 visionClose() 或其他靜態方法能順利存取同一個視窗實例
    static JFrame frame = new JFrame("Game Vision");

    public void gameVision() {
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            main_menu menu = new main_menu();
            game_start.gameClose();
        });
        // frame.add(backButton, BorderLayout.SOUTH);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // 採用 litchi 的視窗尺寸設定 (1600x1200)
        frame.setSize(1600, 1200);

        // 2. 更改背景顏色（保留 litchi 的自訂紫色背景）
        frame.getContentPane().setBackground(new Color(108, 59, 170));

        // 3. 讓視窗在螢幕正中央顯示（優先使用 litchi 的置中設定，取代 main 的固定座標 100,100）
        frame.setLocationRelativeTo(null);

        // 保留 main 加入遊戲主畫面的關鍵程式碼
        frame.add(new GamePanel());

        frame.setVisible(true);
        // game start
    }

    public void visionClose() {
        frame.dispose();
        // game start
    }
}
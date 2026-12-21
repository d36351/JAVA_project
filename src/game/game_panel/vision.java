package  game.game_panel;
import java.awt.BorderLayout;

import javax.swing.JFrame;

import  game.object.player;

public class vision {

    static JFrame frame = new JFrame("Game Vision");
    public player p;
    static public GamePanel gamePanel;
    public void gameVision() {

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1600,  900);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        // 左側：遊戲畫面
        gamePanel = new GamePanel();
        
        frame.add(gamePanel, BorderLayout.CENTER);
        p=gamePanel.getPlayer();
        // 右側：控制面板
        panel controlPanel = new panel(p);
        gamePanel.setPanel(controlPanel);
        controlPanel.gp=gamePanel;
        frame.add(controlPanel.createPanel(), BorderLayout.EAST);

        frame.setVisible(true);
    }

    static public void visionClose() {
        gamePanel.stopGame();
        frame.dispose();

    }
}
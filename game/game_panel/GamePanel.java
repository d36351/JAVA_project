//AI已審查
package game.game_panel;
import game.object.BulletManager;
import game.object.player;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


public class GamePanel extends JPanel {
    static int width = 480;
    static int height = 640;
    static boolean paused = false;
  
    private int score=0;
    private player player;
    public BulletManager bulletManager = new BulletManager();
    private Timer timer;

    public GamePanel() {
        setupKeyBindings();
        setPreferredSize(new Dimension(width, height));
        setBackground(Color.BLACK);
        setFocusable(true);

        player = new player(200, 400);

        // 鍵盤輸入
        

        // 遊戲循環
        timer = new Timer(16, e -> {
            if(paused==false){
                updateGame();
                repaint();
            }else{
                player.clearInput();
                System.out.println("Paused");
            }
            
        });

        timer.start();
    }

    private void updateGame() {
        
        // 更新玩家
        bulletManager.update(getWidth(), getHeight());
        player.update(getWidth(), getHeight());
        if (player.isShooting()) {
            switch (player.getShootingLevel()) {
                case 0:
                    bulletManager.addBullet("player", player.getX() + 20, player.getY(), 0, -10);
                    break;
                
                default:
                    throw new AssertionError();
            }
            
        }

        // 射擊狀態
        if (player.isShooting()) {
            // TODO: BulletManager 射擊邏輯
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        bulletManager.draw(g2);
        // 繪製玩家
        player.draw(g2);
    }
    public void pause(){
        
        paused=true;
        repaint();
        
    }
    public  void conti(){
        
        paused=false;
        setupKeyBindings();
    }

    private void bindKey(String key, String action, boolean pressed) {

    String keyName = key + "_" + action + "_" + pressed;

    KeyStroke keyStroke = KeyStroke.getKeyStroke(
        (pressed ? "pressed " : "released ") + key
    );

    getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
        .put(keyStroke, keyName);

    getActionMap().put(keyName, new AbstractAction() {
        @Override
        public void actionPerformed(ActionEvent e) {
            player.setKeyState(action, pressed);
        }
    });

}

public  void setupKeyBindings() {

    String[][] keys = {
        {"W", "UP"}, {"UP", "UP"},
        {"S", "DOWN"}, {"DOWN", "DOWN"},
        {"A", "LEFT"}, {"LEFT", "LEFT"},
        {"D", "RIGHT"}, {"RIGHT", "RIGHT"},
        {"L", "SLOW"},
        {"J", "SHOOT"},{"Esc","EXIT"}
    };

    for (String[] key : keys) {
        bindKey(key[0], key[1], true);
        bindKey(key[0], key[1], false);
    }
}
    public static void restartFrame(){
        vision.frame.setVisible(true);
        vision.frame.toFront();
        vision.frame.requestFocus();

    // 重新取得 GamePanel 的鍵盤焦點
        SwingUtilities.invokeLater(() -> {
            vision.frame.requestFocusInWindow();
        });

    }
}

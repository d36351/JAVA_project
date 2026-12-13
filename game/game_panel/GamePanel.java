//AI已審查
package game.game_panel;
import game.object.BulletManager;
import game.object.EnemyManager;
import game.object.player;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class GamePanel extends JPanel {
    private boolean active =true;
    static int width = 1600;
    static int height = 1200;
    static boolean paused = false;
    
    private int score=0;
    public player player;
    public BulletManager bulletManager = new BulletManager();
    public EnemyManager enemyManager= new EnemyManager();
    private Timer timer;

    public GamePanel() {
        active=true;
        setupKeyBindings();
        setPreferredSize(new Dimension(width, height));
        setBackground(Color.BLACK);
        setFocusable(true);

        enemyManager.getBulletManger(bulletManager);
        
        player = new player(200, 400);
        player.getBulletManger(bulletManager);
        enemyManager.addEnemy(0,0,0,"123");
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
        if(active==true){
            bulletManager.update(getWidth(), getHeight());
        enemyManager.update();
        enemyManager.checkBulletCollision(bulletManager);
        player.update(getWidth(), getHeight());
        
        // 射擊狀態
        if(player.isDead()){
            endgame();
        }



        }
        // 更新玩家
        
    }

    @Override
    protected void paintComponent(Graphics g) {
        
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        bulletManager.draw(g2);
        // 繪製玩家
        enemyManager.draw(g2);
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
    private  void endgame(){
        int i=GameEnd.end(vision.frame);
        switch (i) {

        case 0: // Restart
            System.out.println("Restart");
            break;

        case 1: // Main Menu
            System.out.println("Main Menu");
            game_start.gameClose();
            //GamePanel();
            active=false;
            remove(this);
            break;

        case 2: // Exit
            System.exit(0);
            break;

        default:
            break;
    }
    }
    
}

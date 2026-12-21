//AI已審查
package  game.game_panel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

import  game.object.BulletManager;
import  game.object.EnemyManager;
import  game.object.player;
//import  game.game_panel.EnemineSpawn;
public class GamePanel extends JPanel {
    private boolean active =true;
    static int width = 1600;
    static int height =  900;
    static boolean paused = false;
    public panel Panel;
    private int hp = 100;
    static public  int score=0;
    public player player;
    public BulletManager bulletManager = new BulletManager();
    public EnemyManager enemyManager= new EnemyManager();
    public  Timer timer;
    EnemineSpawn espw=new EnemineSpawn();
    public GamePanel() {
        score=10000;
        paused = false;
        active=true;
        setupKeyBindings();
        setPreferredSize(new Dimension(width, height));
        setBackground(Color.BLACK);
        setFocusable(true);
        bulletManager.setGamePanel(this);
        enemyManager.getBulletManger(bulletManager);
        enemyManager.getGP(this);
        
        player = new player(1360/2, 800);
        player.getBulletManger(bulletManager);
        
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
        espw.spawnAsTime(enemyManager);
        player.update(getWidth(), getHeight());
        setPlayerShootingLevel();       //EnemineSpawn.spawnAsTime(timer);
        // 射擊狀態
        if(player.isDead()){
            endgame();
        }else{
            hp=player.getHealth();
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
        {"J", "SHOOT"},{"Esc","EXIT"},{"K","BOMB"}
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

        SwingUtilities.invokeLater(() -> {
            vision.frame.requestFocusInWindow();
        });

    }
    private  void endgame(){
        paused=true;
        Panel.closeOption(1);
    }
    public void winGame(){
        paused=true;
        Panel.closeOption(2);
    }
    public void stopGame() {
    if (timer != null) {
        timer.stop();
    }
}
    public player getPlayer(){
        return player;
    }    
    public int getScore() {
        return score;
    }
    private final PropertyChangeSupport changes =
            new PropertyChangeSupport(this);
    public void setScore(int newScore) {
        int oldScore = this.score;
        this.score = newScore;

        changes.firePropertyChange(
            "score",
            oldScore,
            this.score
        );
    }

    public void addScoreListener(PropertyChangeListener listener) {
        changes.addPropertyChangeListener("score", listener);
    }
    public void setPanel(panel p){
        Panel=p;
    }
    public void setPlayerShootingLevel(){
        player.setShootingLevel(score/500);
    }
}

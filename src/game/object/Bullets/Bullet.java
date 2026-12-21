//AI已審查
package  game.object.Bullets;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;

import game.game_panel.GamePanel;

public class Bullet {

    // 子彈位置
    protected double x;
    protected double y;

    // 子彈速度
    protected double vx;
    protected double vy;

    // 子彈尺寸
    protected int width;
    protected int height;

    // 子彈屬性
    public int damage;
    protected Color color;

    protected int dir=1;

    // 是否存活
    protected boolean active = true;
    public Bullet(){}
    public Bullet(
        double x,
        double y,
        double vx,
        double vy,
        int width,
        int height,
        int damage,
        int d,
        Color color
    ) {
        this.x = x;
        this.y = y;

        this.vx = vx;
        this.vy = vy;

        this.width = width;
        this.height = height;
        this.dir=d;
        this.damage = damage;
        this.color = color;
    }

    // 更新位置
    public void update() {
        movent();
    }
    protected void movent(){

    }

    // 繪製子彈
    public void draw(Graphics2D g2) {
        
           
        
    
        
    }

  /*   private static BufferedImage bulletImage;

static {
    try {
        bulletImage = ImageIO.read(
            new File("assets/image/img.png")
        );
    } catch (IOException e) {
        e.printStackTrace();
    }
}*/

    // 碰撞判定範圍
    public Rectangle getBounds() {
        return new Rectangle(
            (int)x,
            (int)y,
            width,
            height
        );
    }

    // 判斷是否超出畫面
    public boolean isOutOfBounds(int screenWidth, int screenHeight) {

        return x + width < -200 ||
               x > screenWidth+200 ||
               y + height < -200 ||
               y > screenHeight+200;
    }

    // 停用子彈
    public void destroy() {
        active = false;
    }

    // Getter
    public boolean isActive() {
        return active;
    }

    public int getDamage() {
        return damage;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
    public    boolean isBulletSourceEnemy(){
        return false;
    }
    public void remove(){
        destroy();
        
    }
    public void setGamePanel(GamePanel g){
        
    }
    public boolean matain(){return false;}
    
}

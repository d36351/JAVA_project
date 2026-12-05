//AI已審查
package game.object;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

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
    protected int damage;
    protected Color color;

    // 是否存活
    protected boolean active = true;

    public Bullet(
        double x,
        double y,
        double vx,
        double vy,
        int width,
        int height,
        int damage,
        Color color
    ) {
        this.x = x;
        this.y = y;

        this.vx = vx;
        this.vy = vy;

        this.width = width;
        this.height = height;

        this.damage = damage;
        this.color = color;
    }

    // 更新位置
    public void update() {
        x += vx;
        y += vy;
        if(x < 0 || x > 480 || y < 0 || y > 640) {
            active = false;
        }
        if (!active) {
            this.destroy();//release
        }
       
    }

    // 繪製子彈
    public void draw(Graphics2D g2) {
        
           
        g2.setColor(color);
        g2.fillRect((int)x, (int)y, width, height);
    
        
    }
    private static BufferedImage bulletImage;

static {
    try {
        bulletImage = ImageIO.read(
            new File("assets/image/img.png")
        );
    } catch (IOException e) {
        e.printStackTrace();
    }
}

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

        return x + width < 0 ||
               x > screenWidth ||
               y + height < 0 ||
               y > screenHeight;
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
}

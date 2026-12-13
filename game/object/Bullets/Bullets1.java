package game.object.Bullets;
import java.awt.*;
public class Bullets1 extends Bullet {
    public Bullets1(
        double a,
        double b,
        double va,
        double vb,
        int w,
        int h,
        int di,
        int d,
        Color c
    ) {
        damage = 100;
        x = a;
        y = b;

        vx = va;
        vy = vb;

        width = w;
        height = h;
        dir=di;
        
        color = c;
    }
    @Override 
    public void movent(){
        x += vx;
        y += vy;
        
        if(x < 0 || x > 1600 || y < 0 || y > 1200) {
            active = false;
        }
        if (!active) {
            destroy();//release
        }
        damage=100;
    }
    @Override 
    public void draw(Graphics2D g2){
        
        g2.setColor(color);
        g2.fillRect((int)x, (int)y, width, height);
    }
    @Override 
    public boolean isBulletSourceEnemy(){
        return false;
    }
}

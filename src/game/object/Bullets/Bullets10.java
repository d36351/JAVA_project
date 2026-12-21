package  game.object.Bullets;
import java.awt.Color;
import java.awt.Graphics2D;
public class Bullets10 extends Bullet{
    double sp;
    int clicker =0;
     public Bullets10(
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
        x = a;
        y = b;
        System.out.println("bullet2 creat");
        vx = va;
        vy = vb;

        width = w;
        height = h;
        dir=di;
        damage = 20;
        color = c;
    }
    @Override 
    public void movent(){
        clicker++;
        if(clicker>=200){remove();}
        
        
    }
    @Override 
    public void draw(Graphics2D g2){
        //System.out.println(".(1)");
        g2.setColor(color);
        g2.fillRect((int)x, (int)y, width, height);
    }
    @Override 
    public boolean isBulletSourceEnemy(){
        return true;
    }
}

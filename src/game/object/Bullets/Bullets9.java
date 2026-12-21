package  game.object.Bullets;
import java.awt.Color;
import java.awt.Graphics2D;
public class Bullets9 extends Bullet{
    double sp;
    int clicker=0;
     public Bullets9(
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

        width = 2000;
        height = 2000;
        dir=di;
        damage = 999999;
        color = c;
    }
    @Override 
    public void movent(){
        clicker++;
        if(clicker<1500){
            if(clicker%5==0)
            y++;
        }
        if(clicker>=1000){
            if(clicker%3==0)
            y++;
        }

    }
    @Override 
    public void draw(Graphics2D g2){
        //System.out.println(".(1)");
        g2.setColor(Color.white);
        g2.fillRect((int)x, (int)y, width, height);
    }
    @Override 
    public boolean isBulletSourceEnemy(){
        return true;
    }

    
}

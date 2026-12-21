package  game.object.Bullets;
import java.awt.Color;
import java.awt.Graphics2D;
public class Bullets11 extends Bullet{
    double sp;
    int clicker=60;
     public Bullets11(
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
        damage = 1;
        color = c;
    }
    @Override 
    public void movent(){
        clicker--;
        if(clicker<=0){remove();}
        //x+=vx;
        //y+=vy;
        /*if(Math.abs(sp)>3){
            x += 5*Math.cos(sp)+vx*.2;
            y += 5*Math.sin(sp)+vy*.2;

        }else{
            x += vx*.2;
            y += vy*.2;
        }
        
        sp+=0.1*dir;
        
        
        if(x < 0 || x > 480 || y < 0 || y > 640) {
            active = false;
        }
        if (!active) {
            destroy();//release
        }*/
    }
    @Override 
    public void draw(Graphics2D g2){
        //System.out.println(".(1)");
        g2.setColor(Color.white);
        g2.fillOval((int)x, (int)y, width, height);
    }
    @Override 
    public boolean isBulletSourceEnemy(){
        return true;
    }
    @Override
    public boolean matain(){return true;}
}

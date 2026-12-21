package  game.object.Bullets;
import java.awt.Color;
import java.awt.Graphics2D;
public class Bullets7 extends Bullet{
    double sp;
    double tp;
    boolean t=false;
     public Bullets7(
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

        vx = va;
        tp = vb;

        width = w;
        height = h;
        dir=di;
        damage = 5;
        color = c;
    }
    @Override 
    public void movent(){
        if(dir>0){
             if(x>=tp){
                t=true;
                
            }
            if(t==true){
                x-=vx;
                y+=5;
                
            }else{
                x+=3;
                y+=vx;
            }
        }else{
            if(x<=tp){
                t=true;
                
            }
            if(t==true){
                x+=vx;
                y+=5;
            }else{
                y+=vx;
                x-=3;
            }
        }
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
        g2.setColor(color);
        g2.fillRect((int)x, (int)y, width, height);
    }
    @Override 
    public boolean isBulletSourceEnemy(){
        return true;
    }
}

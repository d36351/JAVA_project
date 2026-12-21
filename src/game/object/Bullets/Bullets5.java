package  game.object.Bullets;
import java.awt.Color;
import java.awt.Graphics2D;

import game.game_panel.GamePanel;
public class Bullets5 extends Bullet{
     double sp;
     int clicker =0;
     double dirx,diry;
     boolean init =false;
     GamePanel gp;
     public Bullets5(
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
        vy = vb;

        width = w;
        height = h;
        dir=di;
        damage = 10;
        color = c;
        System.out.println("bullet5 creat");
    }
    @Override 
    public void movent(){
      
        
        if(!init){
            double xx = gp.player.getX()-this.x;
            double yy = gp.player.getY()-this.y;
            if(xx==0||yy==0){
                System.out.println(" 00");
            }
            vx=5*(xx)/Math.sqrt(Math.pow(xx, 2)+Math.pow(yy, 2));
            vy=5*(yy)/Math.sqrt(Math.pow(xx, 2)+Math.pow(yy, 2));
            //System.out.println("vx: "+vx);
            System.out.println("init ");
            
            init=true;
        }
            x+=vx;
            y+=vy;
   
        
        
        
        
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
    @Override
    public void setGamePanel(GamePanel g){
        gp=g;
    }
    
}

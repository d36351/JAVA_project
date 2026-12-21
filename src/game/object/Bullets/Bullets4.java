package  game.object.Bullets;
import java.awt.Color;
import java.awt.Graphics2D;

import game.game_panel.GamePanel;
public class Bullets4 extends Bullet{
     double sp;
     int clicker =0;
     double dx,dy,vx1,vy1,gx,gy;
        boolean init =false;
     GamePanel gp;
        int t=0;
     public Bullets4(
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
        System.out.println("bullet4 creat");
        vx = va;
        vy = vb;

        width = w/2;
        height = h/2;
        dir=di;
        damage = 3;
        color = c;

        
    }
    @Override 
    public void movent(){
        if(!init){
            dx=gp.player.getX()-x;
            dy=gp.player.getY()-y;
            double angle=dir*1*Math.PI/6;
            double angle2=Math.PI/2;
            vx1=dx*Math.cos(angle)-dy*Math.sin(angle);
            vy1=dx*Math.sin(angle)+dy*Math.cos(angle);

            gx=dx*Math.cos(angle2)-dy*Math.sin(angle2);
            gy=dx*Math.sin(angle2)+dy*Math.cos(angle2);
            init=true;
        }
        x+=2*vx1/Math.sqrt(Math.pow(vx1, 2)+Math.pow(vy1, 2));
        y+=2*vy1/Math.sqrt(Math.pow(vx1, 2)+Math.pow(vy1, 2));
        vx1-=dir*3*gx/Math.sqrt(Math.pow(gx,2)+Math.pow(gy, 2));
        vy1-=dir*3*gy/Math.sqrt(Math.pow(gx, 2)+Math.pow(gy, 2));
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

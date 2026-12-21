package  game.object.Bullets;
import java.awt.Color;
import java.awt.Graphics2D;

import game.game_panel.GamePanel;
public class Bullets3 extends Bullet{
     double sp;
     int clicker =0;
     double dirx,diry;
     GamePanel gp;
     public Bullets3(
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
        System.out.println("bullet3 creat");
        vx = va;
        vy = vb;

        width = w;
        height = h;
        dir=di;
        damage = 10;
        color = c;
        
    }
    @Override 
    public void movent(){
        clicker+=1;
        
        if(clicker<=100&&clicker>50){
            double xx = gp.player.getX()-x;
            double yy = gp.player.getY()-y;
            vx=(xx)/Math.sqrt(Math.pow(xx, 2)+Math.pow(yy, 2));
            vy=(yy)/Math.sqrt(Math.pow(xx, 2)+Math.pow(yy, 2));
        }
        if(clicker==100){
            vx*=5;
            vy*=5;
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

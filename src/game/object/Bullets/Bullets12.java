package  game.object.Bullets;
import java.awt.Color;
import java.awt.Graphics2D;

import game.game_panel.GamePanel;
public class Bullets12 extends Bullet{
    double sp;
    double tp;
    boolean init=false;
    double g=10;
    int clicker = 0;
    double l;
    GamePanel gp;
    int movStat=0;
    boolean t=false;
     public Bullets12(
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
        vy=3;
        width = w;
        height = h;
        dir=di;
        damage = 10;
        color = c;
    }
    @Override 
    public void movent(){
        clicker++;
        if(movStat==0){
            if(y>=tp){
                movStat=1;
                vy=-3;
            }
            x+=5*dir;
            y+=3;

        }else if(movStat==1){
            if(y<=50){
                movStat=2;
            }
            x+=-dir;
            y-=vy;
            vy+=g/300;
            

        }else if(movStat==2){
            if (!init) {
            vx = gp.player.getX() - x;
            vy = gp.player.getY() - y;

            l = Math.hypot(vx, vy);

             init = true;
            }

            if (l > 0) {
             x += vx / l;
             y += 2 * vy / l;
            }

        }
        
    }
    @Override 
    public void draw(Graphics2D g2){
        //System.out.println(".(1)");
        //g2.setColor(Color.BLACK);
        //g2.fillRect((int)x-5, (int)y-5, width+10, height+10);
        g2.setColor(Color.white);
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

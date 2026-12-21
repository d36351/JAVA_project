package  game.object.Enemies;
import  java.awt.Color;
import java.awt.Graphics2D;
public class Enemies5 extends Enemy{
    int restBullet=3;
    int attackGap=20;
    int clicker =0;

    double angle=Math.PI/2;
    public  Enemies5(int x, int y,int d){
        
        super(x,y,d);
        EnemyType="enm1";
        hp=300;
        score=100;
    }
    @Override 
    public void  movment(){
        clicker++;
        attackGap-=1;
        if(clicker<50){
            y+=3;
        }
        if(clicker>50&&clicker<300){
            
            atk();
        }
        else{

        }
        if(clicker>=50){
            angle+=diType;
        }
        if(clicker>=300){
            y-=3;
        }

    }

    @Override 
    public void draw(Graphics2D g2){
        
        g2.setColor(Color.RED);
        g2.fillRect((int)x, (int)y, width, height);
    }
    public void atk(){
        bm.addBullet(1, x+(width/2), y+(height/2),3*Math.cos(angle), 3*Math.sin(angle), (int)(height*0.3), (int)(height*0.3), x,Color.RED);
    }
}

package  game.object.Enemies;
import  java.awt.*;
public class Enemies1 extends Enemy{
    int restBullet=3;
    int attackGap=20;
    int clicker=0;
    public  Enemies1(int x, int y,int d){
        
        super(x,y,d);
        EnemyType="enm1";
    }
    @Override 
    public void  movment(){
        clicker++;
        attackGap-=1;
        if(attackGap==0||attackGap==10){
            if(attackGap==0 ){ attackGap=60;}
            atk();
        }
        if(clicker<200){
            x+=2*diType;
            y+=1;
        }
        else{
            x+=2*diType;
            y-=2;
        }
        
    }

    @Override 
    public void draw(Graphics2D g2){
        
        g2.setColor(Color.RED);
        g2.fillRect((int)x, (int)y, width, height);
    }
    public void atk(){
        bm.addBullet(1, x+(width/2), y+(height/2),0, 4, (int)(height*0.3), (int)(height*0.3), x,Color.RED);
    }
}

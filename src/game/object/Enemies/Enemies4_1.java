package  game.object.Enemies;
import  java.awt.Color;
import java.awt.Graphics2D;
public class Enemies4_1 extends Enemy{
    int restBullet=3;
    int attackGap=20;
    public  Enemies4_1(int x, int y,int d){
        
        super(x,y,d);
        EnemyType="enm1";
        hp=200;
        score=50;
    }
    @Override 
    public void  movment(){
        attackGap-=1;
        if(attackGap==0||attackGap==10){
            attackGap=100;
            atk();
        }
        if(attackGap<50){
            atk();
                }else if(attackGap>60){
                    x+=0;
                    y+=2;


                }
       
    }

    @Override 
    public void draw(Graphics2D g2){
        
        g2.setColor(Color.RED);
        g2.fillRect((int)x, (int)y, width, height);
    }
    public void atk(){
        bm.addBullet(5, x+(width/2), y+(height/2),2*diType, 0, (int)(height*0.3), (int)(height*0.3), x,Color.RED);
    }
}

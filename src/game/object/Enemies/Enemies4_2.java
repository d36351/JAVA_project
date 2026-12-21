package  game.object.Enemies;
import  java.awt.Color;
import java.awt.Graphics2D;
public class Enemies4_2 extends Enemy{
    int restBullet=3;
    int attackGap=20;
    public  Enemies4_2(int x, int y,int d){
        
        super(x,y,d);
        EnemyType="enm1";
        hp=200;
        score=50;
    }
    @Override 
    public void  movment(){
        attackGap-=1;
        if(attackGap==0||attackGap==10){
            attackGap=80;
            atk();
        }
        if(attackGap<50){
            atk();
                }else if(attackGap>60){
                    x+=diType*5;
                   


                }
       
    }

    @Override 
    public void draw(Graphics2D g2){
        
        g2.setColor(Color.RED);
        g2.fillRect((int)x, (int)y, width, height);
    }
    public void atk(){
        bm.addBullet(5, x+(width/2), y+(height/2),0, 2, (int)(height*0.3), (int)(height*0.3), x,Color.RED);
    }
}

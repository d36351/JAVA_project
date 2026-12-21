package  game.object.Enemies;
import  java.awt.Color;
import java.awt.Graphics2D;
public class Enemies3 extends Enemy{
    int restBullet=3;
    int attackGap=20;
    public  Enemies3(int x, int y,int d){
        
        super(x,y,d);
        EnemyType="enm2";
        score=40;
        hp=100;
    }
    @Override 
    public void  movment(){
        attackGap-=1;
        if(attackGap==0){
            attackGap=150;
            atk1();
        }
        if(attackGap==10||attackGap==140){
            atk2();
        }

        x+=diType;
        y+=0;
    }

    @Override 
    public void draw(Graphics2D g2){
        
        g2.setColor(Color.green);
        g2.fillRect((int)x, (int)y, width, height);
    }


    public void atk1(){
    bm.addBullet(
        3,
        x + width / 2,
        y + height / 2,
        0,
        0,
        (int)(height * 0.3),
        (int)(height * 0.3),
        1,
        Color.green
    );
    bm.addBullet(
        3,
        x + width / 2,
        y + height / 2,
        0,
        0,
        (int)(height * 0.3),
        (int)(height * 0.3),
        -1,
        Color.green
    );
//}
        
    }
    private void atk2(){
        bm.addBullet(
        4,
        x + width / 2,
        y + height / 2,
        0,
        0,
        (int)(height * 0.3),
        (int)(height * 0.3),
        -1,
        Color.green
    );
    }
}

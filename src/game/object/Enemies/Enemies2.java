package  game.object.Enemies;
import  java.awt.*;
public class Enemies2 extends Enemy{
    int restBullet=3;
    int attackGap=20;
    int clicker =0;
    public  Enemies2(int x, int y,int d){
        
        super(x,y,d);
        EnemyType="enm2";
        score=30;
        hp=50;
    }
    @Override 
    public void  movment(){
        clicker++;
        attackGap-=1;
        if(attackGap==0){
            attackGap=220;
            atk();
        }
        
        //x+=2*diType*Math.sin(clicker/100*Math.PI/2);
        
        
        if(clicker<300){
            x+=diType;
            y+=1;
        }
        else{
            y-=2;
        }
        
        

    }

    @Override 
    public void draw(Graphics2D g2){
        
        g2.setColor(Color.BLUE);
        g2.fillRect((int)x, (int)y, width, height);
    }
    public void atk(){
        for (int i = 0; i < 10; i++) {
    double angle = i * 2 * Math.PI / 10;

    double vx = (3 * Math.cos(angle));
    double vy = (3 * Math.sin(angle));

    bm.addBullet(
        2,
        x + width / 2,
        y + height / 2,
        vx,
        vy,
        (int)(height * 0.3),
        (int)(height * 0.3),
        x,
        Color.blue
    );
}
        
    }
}

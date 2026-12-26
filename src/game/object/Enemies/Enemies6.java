package  game.object.Enemies;
import  java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
public class Enemies6 extends Enemy{
    int restBullet=3;
    int attackGap1=20;
    int attackGap2=50;
    int attackGap3=10;
    int attackGap4=100;
    int attackGap5=10;
    int clicker =0;
    int movStat=1;
    int angdir=1;
    int mh=5000;
    int nhp=5000;
    double angle=0;
    boolean mb=false;
    //public record Point(int x, int y) {}
    private ArrayList<Point2D.Double> bul = new ArrayList<>();
    private ArrayList<Vector> bul4 = new ArrayList<>();
    public  Enemies6(int x, int y,int d){
        
        super(x,y,d);
        hp=20000;
        score=1000;
        EnemyType="enm1";
        width*=1.5;
        height*=1.5;
    }
    @Override 
    public void  movment(){

        clicker++;
        if(movStat==1){
            if(y<=50){
            y++;
        }
        if(y>=50){
            movStat=2;
        }
        }else if(movStat==2){
        if(y<=200){
            y++;
        }
        if(y>200){
            movStat=3;
        }
        
        }else if(movStat==3){
            if(y>=100){
            y--;
        }
        if(y<100){
            movStat=2;
        }
        }
        angle +=angdir*Math.PI/271;
        if(hp>11000){
            
            if(attackGap1<5){
                atk();
            }
        if(attackGap1<=0) attackGap1=15;
        attackGap1--;
        }else{if(mb==false){
                atk4();
                mb=true;
            }}
        if(hp>15000){
            
            if(attackGap2==0){

                
                attackGap2=50;
                angdir*=-1;
            }
            if(attackGap2<20&&attackGap2%4==0) {atk2();}
            attackGap2--;
            
            
            
        }
        if(hp<=16000&&hp>9000){
          
            angle +=angdir*Math.PI/271;
            
            if(attackGap3==0){
                atk3_pre();
                bul.add(new Point2D.Double(angle, clicker+50));
                attackGap3=100;
            }
            Iterator<Point2D.Double> iter = bul.iterator();
            while (iter.hasNext()) {
                Point2D.Double it = iter.next();

                if (it.y <= clicker) {
                    atk3(it.x);
                    iter.remove();
                }
            }
            
            attackGap3--;
        }
        if(hp<=12000){
            if(attackGap4<=0){
                attackGap4=200;
            }
            int g;
            if(hp>=9000){
                g=50;
            }else{
                g=75;
            }
            if(attackGap4<=g&&attackGap4%5==0){
                Random rand = new Random(); 
                double d = 1360*rand.nextDouble();      
                double d2 = 1000*(rand.nextDouble()*2-1); 
                atk5_pre(d,-50,d2,1000);
                bul4.add(new Vector(d, -50, d2, 1000, clicker+50));
            }
             if(attackGap4+10<=g&&attackGap4%6==0){
                Random rand = new Random(); 
                double d = 900*rand.nextDouble();      
                double d2 = 2000*(rand.nextDouble()*2-1); 
                atk5_pre(-50,d,1000,d2);
                bul4.add(new Vector(-50, d, 100, d2, clicker+50));
            }

            Iterator<Vector> iter = bul4.iterator();
            while (iter.hasNext()) {
                Vector it = iter.next();

                if (it.clicker <= clicker) {
                    atk5(it.x,it.y,it.vx,it.vy);
                    iter.remove();
                }
            }
            attackGap4--;

            }
            if(hp<=10000){
                if(attackGap5<=1){
                    atk6();

                }
                if(attackGap5<=0){
                    attackGap5=150;
                }
                attackGap5--;
            }
                    

    }

    @Override 
    public void draw(Graphics2D g2){

        
        g2.setColor(Color.black);
        HealthBar(hp, g2);
        g2.fillRect((int)x-10, (int)y-10, width+20, height+20);
        g2.setColor(Color.white);
        g2.fillRect((int)x, (int)y, width, height);
    }
    public void atk(){
        double a=clicker*Math.PI/360;
        a=1+2*Math.sin(a);
        bm.addBullet(6, x+(width/2)-5, y+(height/2),a, x+(width/2)-200, (int)(height*0.3), (int)(height*0.3), -1,Color.WHITE);
        bm.addBullet(6, x+(width/2)-5, y+(height/2),a, x+(width/2)-400, (int)(height*0.3), (int)(height*0.3), -1,Color.WHITE);
        bm.addBullet(6, x+(width/2)-5, y+(height/2),a, x+(width/2)-600, (int)(height*0.3), (int)(height*0.3), -1,Color.WHITE);
        bm.addBullet(6, x+(width/2)-5, y+(height/2),a, x+(width/2)+600, (int)(height*0.3), (int)(height*0.3), 1,Color.WHITE);
        bm.addBullet(6, x+(width/2)-5, y+(height/2),a, x+(width/2)+400, (int)(height*0.3), (int)(height*0.3), 1,Color.WHITE);
        bm.addBullet(6, x+(width/2)-5, y+(height/2),a, x+(width/2)+200, (int)(height*0.3), (int)(height*0.3), 1,Color.WHITE);
    }
    public void atk2(){
        
        for (int i =0; i < 18; i++) {
            bm.addBullet(1, x+(width/2),  y+(height/2), 5*Math.cos(angle+i*Math.PI/9), 5*Math.sin(angle+i*Math.PI/9), (int)(height*0.1), (int)(height*0.1), 1, Color.WHITE);
        }
    }
    public void atk3(double angle){
        int mx=1360/2;
        int my=900/2 ;
        //double angle = new Random().nextDouble();
         //   angle*=Math.PI*2;
        
        
        for (int i =0; i < 72; i++) {
            
            bm.addBullet(1,  mx+300*Math.cos(angle+(i*5*Math.PI/180)),  my+300*Math.sin(angle+(i*5*Math.PI/180)),1*Math.sin(100*angle+(i*5*Math.PI/180)), 1*Math.cos(100*angle+(i*5*Math.PI/180)), (int)(height*0.2), (int)(height*0.2), 1, Color.WHITE);

        }



    }
    public void atk3_pre(){
        int mx=1360/2;
        int my=900/2 ;
        for (int i =0; i < 360; i++) {
            
            bm.addBullet(7,  mx+300*Math.cos(angle+(i*Math.PI/180)),  my+300*Math.sin(angle+(i*Math.PI/180)),1*Math.sin(100*angle+(i*Math.PI/180)), 1*Math.cos(100*angle+(i*Math.PI/180)), (int)(height*0.2), (int)(height*0.2), 1, Color.WHITE);

        }
    }
    public void atk4(){
        bm.addBullet(8, -500,  -2000,0, 0, (int)(height*0.2), (int)(height*0.2), 1, Color.WHITE);


    }

    public void atk5_pre(double x,double y,double vx,double vy){
        double l=Math.sqrt(Math.pow(vx,2)+Math.pow(vy,2));
        for (int i = 00; i < 300; i++) {
            
            bm.addBullet(7, x+i*vx*10/l, y+i*vy*10/l ,0, 0, (int)(height*0.4), (int)(height*0.4), 1, Color.RED);
        }
        

    }
    public void atk5(double x,double y,double vx,double vy){
         double l=Math.sqrt(Math.pow(vx,2)+Math.pow(vy,2));
        for (int i = 0; i < 500; i++) {
           
            bm.addBullet(9, x+i*10*vx/l, y+i*10*vy/l ,0, 0, (int)(height*0.4), (int)(height*0.4), 1, Color.white);
        }


    }
    public void atk6(){
        bm.addBullet(10, x+(width/2)-5, y+(height/2),0, 300, (int)(height*0.3), (int)(height*0.3), -1,Color.WHITE);
        bm.addBullet(10, x+(width/2)-5, y+(height/2),0, 700, (int)(height*0.3), (int)(height*0.3), -1,Color.WHITE);
        bm.addBullet(10, x+(width/2)-5, y+(height/2),0, 500, (int)(height*0.3), (int)(height*0.3), -1,Color.WHITE);
        bm.addBullet(10, x+(width/2)-5, y+(height/2),0,300, (int)(height*0.3), (int)(height*0.3), 1,Color.WHITE);
        bm.addBullet(10, x+(width/2)-5, y+(height/2),0, 700, (int)(height*0.3), (int)(height*0.3), 1,Color.WHITE);
        bm.addBullet(10, x+(width/2)-5, y+(height/2),0, 500, (int)(height*0.3), (int)(height*0.3), 1,Color.WHITE);
    }

    public class Vector {
    public double x, y;
    public double vx, vy;
    int clicker;
    public Vector(double x, double y, double vx, double vy,int c) {
        this.x = x;
        this.y = y;
        this.vx = vx;
        this.vy = vy;
        this.clicker=c;
    }

    public void update() {
        x += vx;
        y += vy;
    }
    }
    public void HealthBar(int h,Graphics2D g2){
        int barWidth = 1000;
        int barHeight = 20;

    // 背景（最大血量）
        g2.setColor(Color.GRAY);
        g2.fillRect(180, 20, barWidth, barHeight);

    // 目前血量
        double hpPercent = (double) hp / 20000;
        hpPercent = Math.max(0, Math.min(1, hpPercent));

        g2.setColor(Color.RED);
        g2.fillRect(
        180,
        20 ,
        (int)(barWidth * hpPercent),
        barHeight
        );

    // 外框
        g2.setColor(Color.BLACK);
        g2.drawRect(180, 20 , barWidth, barHeight);
    }
    @Override
    public boolean isDead() {
        if(hp<=0){ bm.bullets.clear();
        bm.gp.winGame();}
        return (hp<=0)?true:false;
    }
}

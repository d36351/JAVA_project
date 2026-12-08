package game.object.Enemies;

import game.object.BulletManager;
import java.awt.*;

public class Enemy {
    protected  int x, y;
    protected  int width = 40;
    protected  int height = 40;
    private int hp = 1;
    protected  int speed = 2;
    String EnemyType;
    protected  int diType;
    Color color;
    protected  BulletManager bm = null;
    public void Enemy(){};
    public Enemy(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public Enemy(int x, int y,int d) {
        
        this.x = x;
        this.y = y;
        this.diType=d;
    }
    public void update() {
        if (isDead()){
            
        }
        movment();
    }
    protected   void movment(){

    }
    public   void draw(Graphics2D g2) {
        
    }
    public void takeDamage(int damage) {
        if (isDead()) return;

        hp -= damage;

        if (hp < 0) {
            hp = 0;
        }
    }
    public boolean isDead() {
        return (hp<=0)?true:false;
    }

    // 碰撞範圍
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }


 
    public void damage(int damage) {
        hp -= damage;
    }
    public void getBulletManger(BulletManager b){
        bm=b;

    }
    
}
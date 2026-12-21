package  game.object.Enemies;

import java.awt.Color;
import  java.awt.Graphics2D;
import java.awt.Rectangle;

import game.object.BulletManager;

public class Enemy {
    protected  int x, y;
    protected  int width = 40;
    protected  int height = 40;
    protected  int hp = 10;
    protected  int speed = 2;
    public int score=10;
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
        if(isDead()){
            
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
    public boolean isOutOfBounds(int screenWidth, int screenHeight) {

        return x + width < 0 ||
               x > screenWidth ||
               y + height < 0 ||
               y > screenHeight;
    }
    public boolean canClear(){return true;}
    
}
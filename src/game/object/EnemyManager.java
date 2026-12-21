package  game.object;

import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Iterator;

import  game.game_panel.GamePanel;
import  game.object.Bullets.Bullet;
import  game.object.Enemies.Enemies1;
import game.object.Enemies.Enemies2;
import game.object.Enemies.Enemies3;
import game.object.Enemies.Enemies4_1;
import game.object.Enemies.Enemies4_2;
import game.object.Enemies.Enemies5;
import game.object.Enemies.Enemies6;
import game.object.Enemies.Enemy;
public class EnemyManager {

    private ArrayList<Enemy> enemies = new ArrayList<>();
    private BulletManager bm=null;
    GamePanel gp;
    public void update() {
        
        Iterator<Enemy> it = enemies.iterator();
        while (it.hasNext()) {
            
            Enemy enemy = it.next();

            if(enemy.isOutOfBounds(1600,  900)){
                it.remove();
                continue;
            }
                enemy.update();
            

            

        }
    }

    public void draw(Graphics2D g2) {
        for (Enemy enemy : enemies) {
            
            enemy.draw(g2);
        }
    }
    public void addEnemy(int enemyType ,int x,int y,String s,int d){
        Enemy e;
        switch (enemyType) {
            case 0:
                
                e= new Enemies1(x, y,d);
                e.getBulletManger(bm);
                enemies.add(e);
                break;
            case 1:
                
                e= new Enemies2(x, y,d);
                e.getBulletManger(bm);
                enemies.add(e);
                break;
            case 2:
                
                e= new Enemies3(x, y,d);
                e.getBulletManger(bm);
                enemies.add(e);
                break;
            case 3:
                
                e= new Enemies4_1(x, y,d);
                e.getBulletManger(bm);
                enemies.add(e);
                break;  
            case 4:
                e= new Enemies4_2(x, y,d);
                e.getBulletManger(bm);
                enemies.add(e);
                break; 
            case 5:
                
                e= new Enemies5(x, y,d);
                e.getBulletManger(bm);
                enemies.add(e);
                break;  
            case 6:
                
                e= new Enemies6(x, y,d);
                e.getBulletManger(bm);
                enemies.add(e);
                break;
            
            default:
                break;
        }
        

    }
    public  void getBulletManger(BulletManager b){
        bm=b;

    }
    public void checkBulletCollision(BulletManager bm) {

    Iterator<Enemy> enemyIt = enemies.iterator();

    while (enemyIt.hasNext()) {

        Enemy enemy = enemyIt.next();

        Iterator<Bullet> bulletIt = bm.getBullets().iterator();

        while (bulletIt.hasNext()) {

            Bullet bullet = bulletIt.next();

            if (enemy.getBounds().intersects(bullet.getBounds())&&!bullet.isBulletSourceEnemy()) {

                enemy.takeDamage(bullet.getDamage());

                // 子彈命中後移除
               
                    bulletIt.remove();
                
                
                //GamePanel.score+=enemy.score;
                
                break;
            }
        }

        if (enemy.isDead()) {
            gp.setScore(enemy.score+GamePanel.score);
            enemyIt.remove();
        }
    }
}
    public void getGP(GamePanel g){
        gp=g;
    }

}
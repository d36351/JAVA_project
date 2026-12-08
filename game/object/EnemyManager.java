package game.object;

import game.object.Bullets.Bullet;
import game.object.Enemies.Enemies1;
import game.object.Enemies.Enemy;
import java.awt.*;
import java.util.ArrayList;
import java.util.Iterator;

public class EnemyManager {

    private ArrayList<Enemy> enemies = new ArrayList<>();
    private BulletManager bm=null;
 
    public void update() {
        
        Iterator<Enemy> it = enemies.iterator();
        while (it.hasNext()) {
            
            Enemy enemy = it.next();

            enemy.update();

        }
    }

    public void draw(Graphics2D g2) {
        for (Enemy enemy : enemies) {
            System.out.println(".()");
            enemy.draw(g2);
        }
    }
    public void addEnemy(int enemyType ,int x,int y,String s){
        Enemy e;
        switch (enemyType) {
            case 0:
                
                e= new Enemies1(x, y,1);
                e.getBulletManger(bm);
                enemies.add(e);
                break;
            case 1:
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

                break;
            }
        }

        if (enemy.isDead()) {
            System.err.println("123");
            enemyIt.remove();
        }
    }
}
}
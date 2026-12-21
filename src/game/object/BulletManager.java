//AI未審查
package  game.object;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;

import game.game_panel.GamePanel;
import  game.object.Bullets.Bullet;
import  game.object.Bullets.Bullets1;
import  game.object.Bullets.Bullets11;
import  game.object.Bullets.Bullets12;
import  game.object.Bullets.Bullets2;
import  game.object.Bullets.Bullets3;
import  game.object.Bullets.Bullets4;
import  game.object.Bullets.Bullets5;
import  game.object.Bullets.Bullets6;
import  game.object.Bullets.Bullets7;
import  game.object.Bullets.Bullets8;
import  game.object.Bullets.Bullets9;
public class BulletManager {

    public ArrayList<Bullet> bullets = new ArrayList<>();
    public GamePanel gp;
    // 新增子彈
    public void addBullet(int type,double  x, double  y,double  vx, double  vy,int w,int h,int d,Color cl) {
            Color c=cl;
            //System.out.println("bullet added");
            Bullet bullet;
        switch (type) {
            case 0:
                
                bullet= new Bullets1(
                 // X座標隨機生成在螢幕寬度範圍內
                x, y, // 初始位置
                vx, vy, // 速度
                w, h,
                d, // 尺寸
                1, // 傷害
                c // 顏色
                );
                bullets.add(bullet);
                break;
            case 1:
                 bullet = new Bullets2(
                 // X座標隨機生成在螢幕寬度範圍內
                x, y, // 初始位置
                vx, vy, // 速度
                w, h,
                d, // 尺寸
                1, // 傷害
                c // 顏色
                );
                bullets.add(bullet);

                break;
            case 2:
                 bullet = new Bullets3(
                 // X座標隨機生成在螢幕寬度範圍內
                x, y, // 初始位置
                vx, vy, // 速度
                w, h,
                d, // 尺寸
                1, // 傷害
                c // 顏色
                );
                bullet.setGamePanel(gp);
                bullets.add(bullet);
                break;
            case 3:
                 bullet = new Bullets4(
                 // X座標隨機生成在螢幕寬度範圍內
                x, y, // 初始位置
                vx, vy, // 速度
                w, h,
                d, // 尺寸
                1, // 傷害
                c // 顏色
                );
                bullet.setGamePanel(gp);
                bullets.add(bullet);

                break;
            case 4:
                bullet = new Bullets5(
                 // X座標隨機生成在螢幕寬度範圍內
                x, y, // 初始位置
                vx, vy, // 速度
                w, h,
                d, // 尺寸
                1, // 傷害
                c // 顏色
                );
                bullet.setGamePanel(gp);
                bullets.add(bullet);
                break;
             case 5:
                bullet = new Bullets6(
                 // X座標隨機生成在螢幕寬度範圍內
                x, y, // 初始位置
                vx, vy, // 速度
                w, h,
                d, // 尺寸
                1, // 傷害
                c // 顏色
                );
                bullet.setGamePanel(gp);
                bullets.add(bullet);
                break;
            case 6:
                bullet = new Bullets7(
                 // X座標隨機生成在螢幕寬度範圍內
                x, y, // 初始位置
                vx, vy, // 速度
                w, h,
                d, // 尺寸
                1, // 傷害
                c // 顏色
                );
                bullet.setGamePanel(gp);
                bullets.add(bullet);
                break;
            case 7:
                bullet = new Bullets8(
                 // X座標隨機生成在螢幕寬度範圍內
                x, y, // 初始位置
                vx, vy, // 速度
                w, h,
                d, // 尺寸
                1, // 傷害
                c // 顏色
                );
                bullet.setGamePanel(gp);
                bullets.add(bullet);
            break;
            case 8:
                bullet = new Bullets9(
                 // X座標隨機生成在螢幕寬度範圍內
                x, y, // 初始位置
                vx, vy, // 速度
                w, h,
                d, // 尺寸
                1, // 傷害
                c // 顏色
                );
                bullet.setGamePanel(gp);
                bullets.add(bullet);
            break;
            case 9:
                bullet = new Bullets11(
                 // X座標隨機生成在螢幕寬度範圍內
                x, y, // 初始位置
                vx, vy, // 速度
                w, h,
                d, // 尺寸
                1, // 傷害
                c // 顏色
                );
                bullet.setGamePanel(gp);
                bullets.add(bullet);
            break;
            case 10:
                bullet = new Bullets12(
                 // X座標隨機生成在螢幕寬度範圍內
                x, y, // 初始位置
                vx, vy, // 速度
                w, h,
                d, // 尺寸
                1, // 傷害
                c // 顏色
                );
                bullet.setGamePanel(gp);
                bullets.add(bullet);

            break;
            default:
                throw new AssertionError();
        }
            

        
    }
    // 更新所有子彈
    public void update(int screenWidth, int screenHeight) {

        for (Bullet bullet : bullets) {

            bullet.update();

            if (bullet.isOutOfBounds(screenWidth, screenHeight)) {
               
                    bullet.destroy();
                
                
                
                
            }
        }

        // 移除失效子彈
        bullets.removeIf(bullet -> !bullet.isActive());
    }

    // 繪製所有子彈
    public void draw(Graphics2D g2) {

        for (Bullet bullet : bullets) {
            bullet.draw(g2);
        }
    }

    // 取得子彈列表
    public ArrayList<Bullet> getBullets() {
        return bullets;
    }
    public void setGamePanel(GamePanel g){
        gp=g;
    }
    
}

//AI未審查
package game.object;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;

public class BulletManager {

    public ArrayList<Bullet> bullets = new ArrayList<>();

    // 新增子彈
    public void addBullet(String type,int x, int y,int vx, int vy) {
        if (type.equals("player")) {
            System.out.println("bullet added");
            Bullet bullet = new Bullet(
                 // X座標隨機生成在螢幕寬度範圍內
                x, y, // 初始位置
                vx, vy, // 速度
                5, 10, // 尺寸
                1, // 傷害
                Color.YELLOW // 顏色
            );
            System.out.println("Bullet created at: (" + bullet.getX() + ", " + bullet.getY() + ")");
            bullets.add(bullet);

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
}

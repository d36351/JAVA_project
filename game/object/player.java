//AI未審查
package game.object;


import game.object.Bullets.Bullet;
import java.awt.*;
import java.util.Iterator;
public class player {
    
    private int x, y;
    private int healthPower =100;
    private int shootingGap=10;
    private int shootingCoolDown =0;
    private int shootingLevel=2;
    private final int width = 40;
    private final int height = 40;
    private BulletManager b=null;
    private final int normalSpeed = 5;
    private final int slowSpeed = 2;

    private boolean up, down, left, right;
    private boolean slow;
    private boolean shooting;

    public player(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // 接收鍵盤按下事件
   public void setKeyState(String key, boolean pressed) {

        switch (key) {
            case "UP":     up = pressed; break;
            case "DOWN":   down = pressed; break;
            case "LEFT":   left = pressed; break;
            case "RIGHT":  right = pressed; break;
            case "SLOW":   slow = pressed; break;
            case "SHOOT":  shooting = pressed; break;
        }
    }

    // 清除所有按鍵狀態
    public void clearInput() {
        up = down = left = right = false;
        slow = shooting = false;
    }
    
    // 更新玩家位置
    
public void update(int screenWidth, int screenHeight) {
    shootingCoolDown=((shootingCoolDown+1)%shootingGap);
    int speed = slow ? slowSpeed : normalSpeed;
    // 計算移動方向
    double dx = 0;
    double dy = 0;
    if(shooting==true) System.out.println("shing");
    if (up) dy -= 1;
    if (down) dy += 1;
    if (left) dx -= 1;
    if (right) dx += 1;
    if(isShooting()){shoot();}
    // 計算向量長度
    double length = Math.sqrt(dx * dx + dy * dy);
    getDamge();
    // 正規化
    if (length != 0) {
        dx /= length;
        dy /= length;
    }

    // 更新座標
    x += dx * speed;
    y += dy * speed;

    // 限制移動範圍
    x = Math.max(0, Math.min(screenWidth - width, x));
    y = Math.max(0, Math.min(screenHeight - height, y));
}


    // 繪製玩家
      public void draw(Graphics2D g2) {

        g2.setColor(Color.CYAN);

        int[] px = {x + 20, x, x + 40};
        int[] py = {y, y + 40, y + 40};

        g2.fillPolygon(px, py, 3);

        // 低速模式顯示判定點
        if (slow) {
            g2.setColor(Color.RED);
            g2.fillOval(x + 17, y + 17, 8, 8);
        }
    }
  
    public boolean isShooting() {
        return shooting &&(shootingCoolDown==0);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
    public int getShootingLevel(){

        return shootingLevel;
    }
    public void shoot(){
        int sl=Math.min(2,getShootingLevel());
        int s= Math.min(Math.max(1,getShootingLevel()-1),5);
        for(int i=0;i<2*(sl)+1;i++){
                b.addBullet(0, getX() + 20, getY(),(i-sl) , -10,3+2*s,3+2*s,Math.powExact(-1, i),Color.BLUE);
           } 
    }
    public void getBulletManger(BulletManager bb){
        b=bb;
    }
    public void getDamge(){
        Iterator<Bullet> bulletIt = b.getBullets().iterator();
        while (bulletIt.hasNext()) {

            Bullet bullet = bulletIt.next();

            if (getBounds().intersects(bullet.getBounds())&&bullet.isBulletSourceEnemy()) {

                healthPower-=bullet.getDamage();
                System.out.println(healthPower);

                // 子彈命中後移除
                bulletIt.remove();

                break;
            }
        }
    }
    public Rectangle getBounds() {
        return new Rectangle(x+17, y+17, 8, 8);
    }
    public boolean  isDead(){
        return healthPower<=0;
    }
}

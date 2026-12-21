//AI未審查
package  game.object;


import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.Iterator;

import game.object.Bullets.Bullet;
public class player {
    
    private int x, y;
    public  int healthPower =1000;
    private int shootingGap=10;
    private int shootingCoolDown =0;
    private int shootingLevel=2;
    private final int width = 40;
    private final int height = 40;
    private BulletManager b=null;
    private final int normalSpeed = 5;
    private final int slowSpeed = 3;
    public boolean isBomb=false;
    public int mhp=10000;
    private boolean up, down, left, right;
    private boolean slow;
    private boolean shooting;
    private int healthColldown=300;
    public player(int x, int y) {
        healthPower=mhp;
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
            case "BOMB":   isBomb=true;break;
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
    if(healthColldown>0){
        healthColldown--;
    }
    
    //System.out.println("heco: "+healthColldown);
    int speed = slow ? slowSpeed : normalSpeed;
    // 計算移動方向
    double dx = 0;
    double dy = 0;
    //if(shooting==true) System.out.println("shing");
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

    if(healthColldown==0&&healthPower<mhp){
        healthPower+=1;
        changes.firePropertyChange(
            "healthPower", healthPower-1, this.healthPower
        );
        healthColldown=10;
        }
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
        return x+17;
    }

    public int getY() {
        return y+17;
    }
    public int getShootingLevel(){

        return shootingLevel;
    }
    public void shoot(){
        int sl=Math.min(2,getShootingLevel());
        int s= Math.min(Math.max(1,getShootingLevel()-1),5);
        if(slow){ 
            for(int i=0;i<2*(sl)+1;i++){
                b.addBullet(0, getX() , getY(),0.3*(i-sl) , -10,3+2*s,3+2*s,(int)Math.pow(-1, i),Color.BLUE);
           } 
        }else{
        for(int i=0;i<2*(sl)+1;i++){
                b.addBullet(0, getX() , getY(),(i-sl) , -10,3+2*s,3+2*s,(int)Math.pow(-1, i),Color.BLUE);
           } }
    }
    public void getBulletManger(BulletManager bb){
        b=bb;
    }
    public void getDamge(){
        Iterator<Bullet> bulletIt = b.getBullets().iterator();
        while (bulletIt.hasNext()) {

            Bullet bullet = bulletIt.next();

            if (getBounds().intersects(bullet.getBounds())&&bullet.isBulletSourceEnemy()) {

                
                //System.out.println(healthPower);
                setHealth(getHealth() - bullet.getDamage());
                // 子彈命中後移除
                if(!bullet.matain()){
                    bulletIt.remove();
                }
                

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
    public int  getHealth(){
        return healthPower;
    }
    private final PropertyChangeSupport changes =
            new PropertyChangeSupport(this);

    public void setHealth(int newHealth) {
        healthColldown=300;
        int oldHealth = this.healthPower;
        this.healthPower = Math.max(0, newHealth);
        //System.out.println("2");
        changes.firePropertyChange(
            "healthPower", oldHealth, this.healthPower
        );
    }
    
    public void addHealthListener(PropertyChangeListener listener) {
        //System.out.println("1");
        changes.addPropertyChangeListener("healthPower", listener);
    }
    public void setShootingLevel(int i){
        shootingLevel=i;
    }
    
}

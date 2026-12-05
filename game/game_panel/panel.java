
package game.game_panel;
import game.menu.main_menu;
import game.menu.setting_menu;
import java.awt.*;
import javax.swing.*;
public class panel {
    Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

    int screenWidth = screenSize.width;
    int screenHeight = screenSize.height;

    JFrame frame = new JFrame("Game Panel");
    public void gamePanel(){
        
        JButton backButton = new JButton("Exit");
        backButton.addActionListener(e -> {
            //main_menu menu = new main_menu();
            GamePanel.paused=true;
            closeOption();
            
        });
        JButton settingsButton = new JButton("Settings");
        settingsButton.addActionListener(e -> {
            new setting_menu(1);
            
            //closeOption();
        });
        JLabel label = new JLabel("Score: 0");
        JLabel label2 = new JLabel("Health: 100");
        JPanel panel=new JPanel();
        panel.add(label);
        panel.add(label2);
        frame.add(panel);
        frame.add(settingsButton, BorderLayout.NORTH);
   
        frame.add(backButton, BorderLayout.SOUTH);
        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocation(1300,0);
        frame.setSize(400, 1000);
        frame.setVisible(true);
    }
    public void panelClose(){
            frame.dispose();
            main_menu menu = new main_menu();
            //game start
        }
    public void  closeOption(){
       JFrame optionFrame = new JFrame("Exit Game");
       optionFrame.setLocation(screenWidth/2, screenHeight/2-100 );
       optionFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       JButton ExitButton = new JButton("Exit");
       JButton ResumeButton = new JButton("Resume");
       JButton RestartButton = new JButton("Restart");
       ExitButton.addActionListener(e -> {
            game_start.gameClose();
            optionFrame.dispose();
        });

        ResumeButton.addActionListener(e -> {
            optionFrame.dispose();
            GamePanel.paused=false;
            restartFrame();
        });

        RestartButton.addActionListener(e -> {
            game_start.gameClose();
            optionFrame.dispose();
            new game_start(0);
        });
        optionFrame.setLayout(new BoxLayout(optionFrame.getContentPane(), BoxLayout.Y_AXIS));
        
        optionFrame.add(ResumeButton);
        optionFrame.add(RestartButton);
        optionFrame.add(ExitButton);
        optionFrame.pack();
        optionFrame.setVisible(true);
        
    }
    public void restartFrame (){
        GamePanel.restartFrame();
    }
    
}
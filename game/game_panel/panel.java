package game.game_panel;
import javax.swing.*;
import java.awt.*;
import game.menu.setting_menu;
import game.menu.main_menu;
public class panel {
    JFrame frame = new JFrame("Game Panel");
    public void gamePanel(){
        
        JButton backButton = new JButton("Exit");
        backButton.addActionListener(e -> {
            //main_menu menu = new main_menu();
            closeOption();
            
        });
        JButton settingsButton = new JButton("Settings");
        settingsButton.addActionListener(e -> {
            new setting_menu(1);
            //closeOption();
        });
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
        });
        RestartButton.addActionListener(e -> {
            game_start.gameClose();
            new game_start(0);
            optionFrame.dispose();
        });
        optionFrame.setLayout(new BoxLayout(optionFrame.getContentPane(), BoxLayout.Y_AXIS));
        
        optionFrame.add(ResumeButton);
        optionFrame.add(RestartButton);
        optionFrame.add(ExitButton);
        optionFrame.pack();
        optionFrame.setVisible(true);
        
    }
}
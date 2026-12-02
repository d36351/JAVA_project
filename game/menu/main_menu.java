package game.menu;
import javax.swing.*;
import game.menu.*;
import game.game_panel.*;
import game.game_panel.game_start;

public class main_menu {
    private JFrame frame;
    private JButton startButton;
    private JButton exitButton;
    private JButton settingButton;

    public main_menu() {
        frame = new JFrame("Main Menu");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocation(0, 0);
        frame.setSize(1600, 1200);
        JButton newGameButton = new JButton("New Game");
        newGameButton.addActionListener(e -> {
            game_start game = new game_start(0);
            frame.dispose(); 
        });
        
        //跳至遊戲本體

        JButton continueButton = new JButton("Continue");
        continueButton.addActionListener(e -> {
            game_start game = new game_start(1);
            frame.dispose(); 
        });
        //


        exitButton = new JButton("Exit");
        exitButton.addActionListener(e -> System.exit(0));
        //結束運行
        settingButton = new JButton("Settings");
        settingButton.addActionListener(e -> {
            new setting_menu(0);
            frame.dispose(); // Close the main menu when opening settings
        });
        //跳至設定選單
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
        //
        frame.add(newGameButton);
        if(new gameBuffer_read().isGameStarted()){
            frame.add(continueButton);
        }
        frame.add(settingButton);
        frame.add(exitButton);
        //
        
        //frame.pack();
        frame.setVisible(true);
        //介面渲染
    }

}

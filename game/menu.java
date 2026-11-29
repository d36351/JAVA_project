package game;
import javax.swing.*;
public class menu {
    private JFrame frame;
    private JButton startButton;
    private JButton exitButton;
    private JButton settingButton;

    public menu() {
        frame = new JFrame("Main Menu");
        startButton = new JButton("Start Game");
        startButton.addActionListener(e -> {
            test_get_card_img game = new test_get_card_img();
            frame.dispose(); 
        });
        
        //跳至遊戲本體
        exitButton = new JButton("Exit");
        exitButton.addActionListener(e -> System.exit(0));
        //結束運行
        settingButton = new JButton("Settings");
        settingButton.addActionListener(e -> {
            new setting_menu();
            frame.dispose(); // Close the main menu when opening settings
        });
        //跳至設定選單
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
        //
        frame.add(startButton);
        frame.add(settingButton);
        frame.add(exitButton);
        //
        
        frame.pack();
        frame.setVisible(true);
        //介面渲染
    }

}

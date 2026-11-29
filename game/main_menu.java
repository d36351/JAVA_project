package game;
import javax.swing.*;
public class main_menu {
    private JFrame frame;
    private JButton startButton;
    private JButton exitButton;
    private JButton settingButton;

    public main_menu() {
        frame = new JFrame("Main Menu");
        startButton = new JButton("Start Game");
        exitButton = new JButton("Exit");
        //
        settingButton = new JButton("Settings");
        settingButton.addActionListener(e -> {
            new setting_menu();
            frame.dispose(); // Close the main menu when opening settings
        });
        //
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
        //
        frame.add(startButton);
        frame.add(settingButton);
        frame.add(exitButton);
        //
        
        frame.pack();
        frame.setVisible(true);
    }

}

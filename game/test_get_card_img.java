package game;
import javax.swing.*;
import javax.swing.JButton;
import javax.swing.JFrame;

public class test_get_card_img {
        test_get_card_img() {
        JFrame frame = new JFrame("game");

        //
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            menu menu = new menu();
            frame.dispose();
        });
        // Initialize the settings menu
        JLabel colorLabel = new JLabel("Color:");
        JTextArea ColorInput = new JTextArea();
        JLabel numLabel = new JLabel("Number:");
        JTextArea numInput = new JTextArea();
        String color = ColorInput.getText();
        String num = numInput.getText();
        int colorInt = Integer.parseInt(color);
        int numInt = Integer.parseInt(num);
        //
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
        //
        frame.add(colorLabel);
        frame.add(ColorInput);
        frame.add(numLabel);
        frame.add(numInput);
        frame.add(backButton);
        

        //
        frame.pack();
        frame.setVisible(true);
    }
}   
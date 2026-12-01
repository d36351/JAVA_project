package game;
import javax.swing.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import game.object.*;
import game.config.*;
import java.io.File;
import java.io.IOException;
public class game_start  {
        game_start(int gamestatus){ 
        //測試用的程式碼，之後會刪掉
        JFrame frame = new JFrame("game");
        gameBuffer_read game = new gameBuffer_read();
        switch(gamestatus){
            case 0:               
                game.init_game();
                break;
            case 1:
                game.load_game();
                break;
        }
        //test part dont mind
        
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
       
        
        JButton submitButton = new JButton("Submit");
        
        submitButton.addActionListener(e -> {
            System.out.println("Button clicked");
            card c=new card(Integer.parseInt(ColorInput.getText()), Integer.parseInt(numInput.getText()));
            c.showCardInfo();
        });
        //test part dont mind
        
        //
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
        //

        frame.add(colorLabel);
        frame.add(ColorInput);
        
        frame.add(numLabel);
        frame.add(numInput);
        frame.add(submitButton);
        frame.add(backButton);
        

        //
        frame.pack();
        frame.setVisible(true);
    
}   
}
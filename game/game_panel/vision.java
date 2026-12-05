package game.game_panel;
import game.menu.main_menu;
import javax.swing.JButton;
import javax.swing.JFrame;

public class vision {
     static JFrame frame = new JFrame("Game Vision");
    public void gameVision(){
        
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            main_menu menu = new main_menu();
            game_start.gameClose();
        });
        //frame.add(backButton, BorderLayout.SOUTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocation(100,100);
        frame.setSize(500, 500);
        //
        frame.add(new GamePanel());
        frame.setVisible(true);
        
        
        //game start
    }
    public void visionClose(){
            frame.dispose();
            //game start
        }
}

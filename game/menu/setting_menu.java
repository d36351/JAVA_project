package game.menu;
import javax.swing.*;


public class setting_menu {
    public setting_menu(int option) {
        JFrame frame = new JFrame("Settings Menu");
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            main_menu menu = new main_menu();
            frame.dispose();
        });
        //
        JLabel volumeLabel = new JLabel("Volume:");
        JScrollBar volumeSlider = new JScrollBar(JScrollBar.HORIZONTAL);
        volumeSlider.setMinimum(0);
        volumeSlider.setMaximum(100);
        volumeSlider.addAdjustmentListener(e -> {
            int volume = volumeSlider.getValue();
            //JSONObject me = new JSONObject("game/config/mainConfig.json");

            // 以 put(key, value) 新增 JSONObject 的元素
            //me.put("name", volume);
        });
        // Initialize the settings menu
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
        //
        
        frame.add(volumeLabel);
        frame.add(volumeSlider);
        frame.add(backButton);

        frame.pack();
        frame.setVisible(true);
    }
}

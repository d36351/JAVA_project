package  game.object;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
public class image_position {
    public ImageIcon getSettingImagePosition(String imageName) {
        BufferedImage img =null;
        BufferedImage MainImg=null;
        try {
             MainImg= ImageIO.read(new File("assets/image/setting_buttons.png"));
        } catch (IOException e) {
            //System.out.println("Error: Unable to load card image.");
            e.printStackTrace();
        }
        switch (imageName) {
            case "exit_button":
                img = MainImg.getSubimage(0, 0, 100, 50);
                break;
            case "start_button":
                break;
            // Add more cases for other image names and their positions
            default:
                break;
        }
        return new ImageIcon(img);
        
    }
}

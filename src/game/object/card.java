package  game.object;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
public class card {
    int color;
    int value;
    final int originpanelWidth=923;
    final int originpanelHeight=380;
    public card(int color, int value) {
        //System.out.println("Creating card with color: " + color + " and value: " + value);
        this.color = color;
        this.value = value;
        if(color<0||color>3){
            //System.out.println("Error: Invalid color value. Color must be between 0 and 3.");
            color=0;
        }
        if(value<1||value>13){
            //System.out.println("Error: Invalid value. Value must be between 1 and 13.");
            value=1;
        }
    }
    public String getColorName() {
        switch(color) {
            case 0:
                return "heart";
            case 1:
                return "diamond";
            case 2:
                return "club";
            case 3:
                return "spade";
            default:
                return "Unknown";
        }
    }
    public int[] getCardsPosition(){
        int actpos=(value+11)%13;
        
        int[] position = new int[2];
        position[0] = (int)(actpos*(originpanelWidth / 13));
        position[1] = (int)(color*originpanelHeight / 4);
        return position;
    }
    public void showCardInfo() {
        System.out.println("Creating card");
        BufferedImage cardImage = null;
        
        try {
            cardImage = ImageIO.read(new File("assets/image/card_basic.png"));
        } catch (IOException e) {
            //System.out.println("Error: Unable to load card image.");
            e.printStackTrace();
        }
        int[] pos = getCardsPosition();

int cardWidth = originpanelWidth / 13;
int cardHeight = originpanelHeight / 4;

BufferedImage cardPresent = cardImage.getSubimage(
    pos[0],
    pos[1],
    cardWidth,
    cardHeight
);
        JFrame frame = new JFrame(getColorName() + " " + value);
        JLabel cardLabel = new JLabel(new ImageIcon(cardPresent));
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            frame.dispose();
        });
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
        frame.add(cardLabel);

        frame.pack();
        frame.setVisible(true);
        frame.add(backButton);
    
    }
    
    
}

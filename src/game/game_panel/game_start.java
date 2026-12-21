package game.game_panel;
import game.config.gameData;
import game.menu.gameBuffer_read;

public class game_start  {
        //static panel panel = new panel();
        static vision vision = new vision();
        public game_start(int gamestatus){ 
            
        //測試用的程式碼，之後會刪掉
        
        gameBuffer_read game = new gameBuffer_read();
        gameData data;
        switch(gamestatus){
            
            case 0:
                data= game.init_game();
                vision=new vision();
                gameVision();
                break;
            case 1:
                data = game.load_game();

                gameVision();
                break;
            default:
                data = game.init_game();
            
            }      
        


        }
        public void gamePanel(){
            
            
            
        }
        public void gameVision(){
            
            vision.gameVision();
            //game start
        }   
        static public void gameClose(){
            vision.visionClose();
        }
    }


        //test part dont mind
        
        /*JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            main_menu menu = new main_menu();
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
        frame.pack();
        frame.setVisible(true);*/
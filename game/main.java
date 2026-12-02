package game;
import game.object.card;
public class main {
    public static void main(String[] args) {
        game.menu.main_menu menu = new game.menu.main_menu();


        card card1 = new card(0, 1);
        System.out.println("Card Color: " + card1.getColorName());
        System.out.println("Card Position: [" + card1.getCardsPosition()[0] + ", " + card1.getCardsPosition()[1] + "]");
        
    }
}

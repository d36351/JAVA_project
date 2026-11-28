package game.card;

public class card {
    int color;
    int value;
    card(int color, int value) {
        this.color = color;
        this.value = value;
    }
    String getColorName() {
        switch(color) {
            case 0:
                return "space";
            case 1:
                return "heart";
            case 2:
                return "club";
            case 3:
                return "diamond";
            default:
                return "Unknown";
        }
    }
    String getCardsName(){
        return getColorName()  + value;
    }
}

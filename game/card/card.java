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
    int[] getCardsPosition(){
        int actpos=(value+14)%13;
        float originpanelWidth=923f;
        float originpanelHeight=380f;
        int[] position = new int[2];
        position[0] = (int)(actpos*(originpanelWidth / 13));
        position[1] = (int)(color*originpanelHeight / 4);
        return position;
    }
}

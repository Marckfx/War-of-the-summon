package figures;

import com.mygdx.game.Textures;

public class Katapult extends Figures {
    public Katapult(int player, int x, int y, int live) {
        super("Katapult",player, x, y, 1, live, 5, 3, 1, Textures.katapult1, Textures.katapult2, Textures.katapult1click, Textures.katapult2click, 0, false, false);
    }
}

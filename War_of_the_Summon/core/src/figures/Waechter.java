package figures;

import com.mygdx.game.Textures;

public class Waechter extends Figures{
    public Waechter(int player, int x, int y, int live) {
        super("Waechter",player, x, y, 8, live, 4, 1, 3, Textures.waechter1, Textures.waechter2, Textures.waechter1click, Textures.waechter2click, 0, false, false);
    }
}

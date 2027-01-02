package figures;

import com.mygdx.game.Textures;

public class Reiter extends Figures{
    public Reiter(int player, int x, int y, int live) {
        super("Reiter",player, x, y, 5, live, 3, 1, 5, Textures.reiter1, Textures.reiter2, Textures.reiter1click, Textures.reiter2click, 0, false, false);
    }
}

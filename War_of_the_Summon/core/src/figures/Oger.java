package figures;

import com.mygdx.game.Textures;

public class Oger extends Figures{
    public Oger(int player, int x, int y, int live) {
        super("Oger",player, x, y, 8, live, 4, 1, 3, Textures.oger1, Textures.oger2, Textures.oger1click, Textures.oger2click, 0, false, false);
    }
}

package figures;

import com.mygdx.game.Textures;

public class Uruk extends Figures{
    public Uruk(int player, int x, int y, int live) {
        super("Uruk",player, x, y, 6, live, 3, 1, 3, Textures.uruk1, Textures.uruk2, Textures.uruk1click, Textures.uruk2click, 0, false, false);
    }
}

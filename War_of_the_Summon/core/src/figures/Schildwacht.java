package figures;

import com.mygdx.game.Textures;

public class Schildwacht extends Figures{
    public Schildwacht(int player, int x, int y, int live) {
        super("Schildwacht",player, x, y, 9, live, 2, 1, 1, Textures.schildwacht1, Textures.schildwacht2, Textures.schildwacht1click, Textures.schildwacht2click, 0, false, false);
    }
}

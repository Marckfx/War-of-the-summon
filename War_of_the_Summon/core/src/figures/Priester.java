package figures;

import com.mygdx.game.Textures;

public class Priester extends Figures{
    public Priester(int player, int x, int y, int live) {
        super("Priester",player, x, y, 4, live, 1, 1, 3, Textures.priester1, Textures.priester2, Textures.priester1click, Textures.priester2click, 0, false, false);
    }
}

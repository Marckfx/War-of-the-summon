package figures;

import com.mygdx.game.Textures;

public class Armbrustschuetze extends Figures{
    public Armbrustschuetze(int player, int x, int y, int live) {
        super("Armbrustschuetze",player, x, y, 2, live, 3, 3, 3, Textures.armbrustschuetze1, Textures.armbrustschuetze2, Textures.armbrustschuetze1click, Textures.armbrustschuetze2click, 0, false, false);
    }
}

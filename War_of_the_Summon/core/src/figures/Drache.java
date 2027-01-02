package figures;

import com.mygdx.game.Textures;

public class Drache extends Figures{
    public Drache(int player, int x, int y, int live) {
        super("Drache",player, x, y, 3, live, 3, 1, 4, Textures.drache1, Textures.drache2, Textures.drache1click, Textures.drache2click, 0, false, false);
    }
}

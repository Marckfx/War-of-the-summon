package figures;

import com.mygdx.game.Textures;

public class Turm extends Figures{

    public Turm(int player, int x, int y,int live) {
        super("Turm",player, x, y, 5, live,1,1, 0, Textures.turm1, Textures.turm2, Textures.turm1click, Textures.turm2click,2,false,false);
    }
}

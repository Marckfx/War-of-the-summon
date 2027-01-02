package figures;

import com.mygdx.game.Textures;


public class Bauer extends Figures {
    public Bauer(int player, int x, int y,int live) {
        super("Bauer",player, x, y, 3, live,1,1, 2, Textures.bauer1, Textures.bauer2, Textures.bauer1click, Textures.bauer2click,2,false,false);
    }
}

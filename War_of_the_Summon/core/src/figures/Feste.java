package figures;

import com.mygdx.game.Textures;

public class Feste extends Figures {
    public Feste(int player, int x, int y, int live) {
        super("Feste",player, x, y, 40, live, 0, 0, 0, Textures.castle1, Textures.castle2, Textures.castle1, Textures.castle2, 0, false, false);
    }
}

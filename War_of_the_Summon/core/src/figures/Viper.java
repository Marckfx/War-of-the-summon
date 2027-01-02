package figures;

import com.mygdx.game.Textures;

public class Viper extends Figures{
    public Viper(int player, int x, int y, int live) {
        super("Viper",player, x, y, 4, live, 1, 1, 3, Textures.viper1, Textures.viper2, Textures.viper1click, Textures.viper2click, 0, false, false);
    }
}

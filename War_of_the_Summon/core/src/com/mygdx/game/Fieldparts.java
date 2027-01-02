package com.mygdx.game;

import com.badlogic.gdx.graphics.Texture;

import java.util.ArrayList;

/**
 * Diese Klasse repräsentiert eine einzelne Spielfeldkachel und enthält deren Pixel- und Spielfeldkoordinaten sowie die zugehörigen Texturen.
 */
public class Fieldparts {
    int X;
    int Y;
    int Xpix;
    int Ypix;

    ArrayList<Texture> textures = new ArrayList<Texture>();

    /**
     * Erstellt ein neues Feld mit den angegebenen Pixel- und Spielfeldkoordinaten.
     *
     * @param Xpix X-Koordinate in Pixeln
     * @param Ypix Y-Koordinate in Pixeln
     * @param X X-Koordinate im Spielfeld
     * @param Y Y-Koordinate im Spielfeld
     */
    public Fieldparts(int Xpix, int Ypix,int X,int Y) {
        this.X = X;
        this.Y = Y;
        this.Xpix=Xpix;
        this.Ypix=Ypix;
        textures.add(Textures.empty);
        textures.add(Textures.move);
        textures.add(Textures.attack);
        textures.add(Textures.action);
        textures.add(Textures.castle1);
        textures.add(Textures.castle2);
        textures.add(Textures.bauzone1);
        textures.add(Textures.bauzone2);
    }

    /**
     * Gibt die X-Koordinate des Feldes im Spielfeld zurück
     *
     * @return X-Koordinate im Spielfeld
     */
    public int getX() {
        return X;
    }

    /**
     * Gibt die Y-Koordinate des Feldes im Spielfeld zurück
     *
     * @return Y-Koordinate im Spielfeld
     */
    public int getY() {
        return Y;
    }

    /**
     * Gibt die Liste der Texturen des Feldes zurück
     *
     * @return Liste der Texturen
     */
    public ArrayList<Texture> getTextures() {
        return textures;
    }
}


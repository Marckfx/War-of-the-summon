package com.mygdx.game;

import java.util.ArrayList;

import figures.Figures;

public class Prüfungen {
    

     /**
     * Prüft, ob das angeklickte Feld in der eigenen Festungszone liegt.
     * @param activplayerId Spieler-ID des aktiven Spielers
        * @param tileIndex Index des angeklickten Feldes
        * @param figures Liste der Figuren auf dem Spielfeld
        * @param field Das Spielfeld
        * @return 1, wenn das Feld in der Festungszone von Spieler 1 liegt, 2, wenn es in der Festungszone von Spieler 2 liegt, sonst 0
     */
    public int safeplace(int activplayerId, int tileIndex, ArrayList<Figures> figures, Field field) {
        if (activplayerId == 1 && tileIndex <= 39 && tileIndex != 6 && tileIndex != 7 && tileIndex != 8 && isOccupied(tileIndex, figures, field)) {
            return 1;
        } else if (activplayerId == 2 && tileIndex > 130 && tileIndex != 163 && tileIndex != 162
                    && tileIndex != 164 && isOccupied(tileIndex, figures, field)) {
            return 2;
        }
        return 0;
    }

    /** prüfe ob das feld schon von einer anderen Figur belegt ist.
        * @param tileIndex Index des angeklickten Feldes
        * @param figures Liste der Figuren auf dem Spielfeld
        * @param field Das Spielfeld
        * @return true, wenn das Feld frei ist, sonst false
    */
    public boolean isOccupied(int tileIndex, ArrayList<Figures> figures, Field field) {
        Fieldparts tile = field.getFieldparts().get(tileIndex);
        for (Figures figure : figures) {
            if (figure.getX() == tile.X && figure.getY() == tile.Y) {
                return false; // Feld ist belegt
            }
        }
        return true; // Feld ist frei
    }
}

package com.mygdx.game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.Color;
import figures.*;


public class Draw {

    public void drawstats(Figures statsfigur, int player1live, int player2live, int player, SpriteBatch batch, BitmapFont figurstats) {
        if (statsfigur != null) {

            if (statsfigur.getPlayer() == 1) {
                figurstats.setColor(Color.GREEN);
            } else {
                figurstats.setColor(Color.RED);
            }
            figurstats.draw(batch, "Name: " + statsfigur.getName(), 1300, 1017);
            figurstats.draw(batch, "Attacke: " + statsfigur.getAttack(), 1300, 967);
            figurstats.draw(batch, "Bewegung: " + statsfigur.getMove(), 1300, 927);
            figurstats.draw(batch, "Angriffsreichweite: " + statsfigur.getAttackrange(), 1300, 887);
            if (statsfigur instanceof Feste) {
                if (statsfigur.getPlayer() == 1) {
                    figurstats.draw(batch, "Leben: " + player1live, 1300, 847);
                } else {
                    figurstats.draw(batch, "Leben: " + player2live, 1300, 847);
                }

            } else {
                figurstats.draw(batch, "Leben: " + statsfigur.getLive(), 1300, 847);
            }

        }
        figurstats.draw(batch, "Du bist Spieler " + player, 1300, 807);
    }

}

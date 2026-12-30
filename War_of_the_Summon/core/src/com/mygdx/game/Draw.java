package com.mygdx.game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import figures.*;
import java.util.ArrayList;
import button.Button;
import button.Buildbuttons;


public class Draw {
    BitmapFont font= new BitmapFont();
    int brettStartX=1;
    int brettStartY=1;
    int kachelGroesse=64;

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
<<<<<<< Updated upstream
        figurstats.draw(batch, "Du bist Spieler " + player, 1300, 807);
=======
        figurstats.draw(batch, "Du bist Spieler " + player, Gdx.graphics.getWidth() / 2, Gdx.graphics.getWidth() / 32);
        String buchstaben = "ABCDEFGHIJKLM";
        for (int i = 0; i < buchstaben.length(); i++) {
            String zeichen = String.valueOf(buchstaben.charAt(i));
            float x = brettStartX + i * kachelGroesse;
            float y = brettStartY - kachelGroesse / 3f;
            font.draw(batch, zeichen, x, y, kachelGroesse,
                    com.badlogic.gdx.utils.Align.center, false);
            font.draw(batch, zeichen, 565 + i * 64, 1055);
            String k = String.valueOf(i + 1);
            font.draw(batch, k, 501, 230 + i * 64);
            font.draw(batch, k, 1397, 230 + i * 64);
        }

>>>>>>> Stashed changes
    }
    
     /**
     * Malt die Felder, auf denen man sich bewegen und angreifen kann
     *
     * @param fields Gibt das Feld an das geprüft wir
     * @param i      Gibt die zahl an wo das feld im array liegt
     */
    public void drawattackandmove(Fieldparts fields, int i, int[] attackmalen, int[] bewegenmalen, ArrayList<Figures> figures, int playerturn, SpriteBatch batch) {

        if (attackmalen != null) {
            for (int attack : attackmalen) {
                if (attack == i && attack > 0 && attack < 170) {
                    batch.draw(fields.getTextures().get(2), fields.Xpix, fields.Ypix, 81, 81);
                }
            }
            if (bewegenmalen != null) {
                for (int move : bewegenmalen) {
                    for (Figures figure : figures) {
                        if (move == i && move > 0 && move < 170 && fields.X == figure.getX() && fields.Y == figure.getY() && figure.getPlayer() != playerturn) {
                            batch.draw(fields.getTextures().get(2), fields.Xpix, fields.Ypix, 81, 81);
                        } else if (move == i && move > 0 && move < 170 && fields.X == figure.getX() && fields.Y == figure.getY() && figure.getPlayer() == playerturn) {
                            batch.draw(fields.getTextures().get(0), fields.Xpix, fields.Ypix, 81, 81);
                        } else if (move == i && move > 0 && move < 170) {
                            batch.draw(fields.getTextures().get(1), fields.Xpix, fields.Ypix, 81, 81);
                        }
                    }
                }
            }
        }
    }

    
    /**
     * Zeichnet die buttons für die Bauphase
     */
    public int drawbutton(Buildbuttons buildbuttons, int clickx, int clicky, SpriteBatch batch, Figures statsfigur, int playerturn, Maxlive maxlive) {
        int buildfigure = -1;
        for (int j = 0; j < buildbuttons.getButton1().size(); j++) {
            Button button1 = buildbuttons.getButton1().get(j);
            Button button2 = buildbuttons.getButton2().get(j);
            if ((clickx == button2.getX() && clicky == button2.getY()) || (clickx == button1.getX() && clicky == button1.getY())) {
                batch.draw(button1.getTextureclick(), button1.getXpix(), button1.getYpix(), 55, 55);
                batch.draw(button2.getTextureclick2(), button2.getXpix(), button2.getYpix(), 55, 55);
                buildfigure = j;
                if (j == 0 && Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
                    statsfigur = new Bauer(playerturn, 0, 0, maxlive.getMaxlivebauer());
                }
            } else {
                batch.draw(button1.getTexture(), button1.getXpix(), button1.getYpix(), 55, 55);
                batch.draw(button2.getTexture2(), button2.getXpix(), button2.getYpix(), 55, 55);
            }
        }
        return buildfigure;
    }

     /**
     * Zeichnet das Feld
     *
     * @param fields Gibt das Feld an das geprüft wir
     * @param i      Gibt die zahl an wo das feld im array liegt
     */
<<<<<<< Updated upstream
    public void drawfield(Fieldparts fields, int i , boolean build, int playerturn, SpriteBatch batch) {
=======
    public void drawfield(Fieldparts fields, int i, boolean build, int playerturn, SpriteBatch batch
            ) {
        int X = ((fields.Xpix / 82 * 64) + (Gdx.graphics.getWidth() / 4) + (Gdx.graphics.getWidth() / 2 / 15));
        int Y = fields.Ypix / 82 * 64 + 188;
>>>>>>> Stashed changes
        if (playerturn == 1) {
            batch.draw(Textures.spieler1, 1794, 0, 80, 80);
        } else {
            batch.draw(Textures.spieler2, 1794, 0, 80, 80);
        }
        boolean festepos = i == 6 || i == 7 || i == 8 || i == 163 || i == 162 || i == 164;
        if (build) {
            if (festepos) {
                assert true;
            } else if (i <= 13 * 3) {
                batch.draw(fields.getTextures().get(4), fields.Xpix, fields.Ypix, 82, 82);
            } else if (i >= 13 * 10 + 1) {
                batch.draw(fields.getTextures().get(5), fields.Xpix, fields.Ypix, 82, 82);
            }
        } else {
            if (festepos) {
                assert true;
            } else if (i <= 13 * 3) {
                batch.draw(fields.getTextures().get(6), fields.Xpix, fields.Ypix, 81, 81);

            }else if (i >= 13 * 10+1) {
                batch.draw(fields.getTextures().get(7), fields.Xpix, fields.Ypix, 81, 81);
            }
            
            else{
                batch.draw(fields.getTextures().get(0), fields.Xpix, fields.Ypix, 81, 81);
            }
        }
    }

    /**
     * Malt die Figur auf das Spielfeld
     *
     * @param fields Gibt das Feld die geprüft wir an
     * @param figur  Gibt die Figur die geprüft wir an
     */
    public void drawfigures(Fieldparts fields, Figures figur, int clickx, int clicky, boolean build, SpriteBatch batch) {
        if (fields.X == figur.getX() && fields.Y == figur.getY()) {
            if (figur instanceof Feste) {
                if (!build) {
                    batch.draw(figur.getSpriteclick(), fields.Xpix, fields.Ypix, 81, 81);
                }
            } else if (fields.X == clickx && fields.Y == clicky) {
                batch.draw(figur.getSpriteclick(), fields.Xpix + 13, fields.Ypix + 13, 55, 55);
            } else {
                batch.draw(figur.getSprite(), fields.Xpix + 13, fields.Ypix + 13, 55, 55);
            }
        }
    }

<<<<<<< Updated upstream
    /* Zeichnet das Spiel
             */
            public void drawgame(main main, SpriteBatch batch, Field field, ArrayList<Figures> figures, int leftClickX, int leftClickY, int rightClickX, int rightClickY, boolean inSetupPhase,
                    int activePlayerId, int[] attackTargetIndices, int[] moveTargetIndices, Figures displayedStatsFigure, Buildbuttons buildbuttons, int selectedBuildButtonIndex) {
            for (int tileIndex = 1; tileIndex < field.getFieldparts().size(); tileIndex++) {
                    Fieldparts tile = field.getFieldparts().get(tileIndex);
                    drawfield(tile, tileIndex, inSetupPhase, activePlayerId, batch);
                    drawattackandmove(tile, tileIndex, attackTargetIndices, moveTargetIndices, figures,
                            activePlayerId, batch);
                    for (Figures figure : figures) {
                        drawfigures(tile, figure, leftClickX, leftClickY, inSetupPhase, batch);
                        main.clickfigures(tile, tileIndex, figure);
                    }
                    main.movefigur(tile, tileIndex);
                    main.attackfigure(tile, tileIndex);
                }}
=======
    /*
     * Zeichnet das Spiel
     */
    public void drawgame(main main, SpriteBatch batch, Field field, ArrayList<Figures> figures, int leftClickX,
            int leftClickY, int rightClickX, int rightClickY, boolean inSetupPhase,
            int activePlayerId, int[] attackTargetIndices, int[] moveTargetIndices, Figures displayedStatsFigure,
            Buildbuttons buildbuttons, int selectedBuildButtonIndex) {
        for (int tileIndex = 1; tileIndex < field.getFieldparts().size(); tileIndex++) {
            Fieldparts tile = field.getFieldparts().get(tileIndex);
            drawfield(tile, tileIndex, inSetupPhase, activePlayerId, batch);
            drawattackandmove(tile, tileIndex, attackTargetIndices, moveTargetIndices, figures,
                    activePlayerId, batch);
            for (Figures figure : figures) {
                drawfigures(tile, figure, leftClickX, leftClickY, inSetupPhase, batch);
                main.clickfigures(tile, tileIndex, figure);
            }
            main.movefigur(tile, tileIndex);
            main.attackfigure(tile, tileIndex);
        }
    }
>>>>>>> Stashed changes

}

package com.mygdx.game;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import figures.*;
import java.util.ArrayList;
import button.Button;
import button.Buildbuttons;

/**
 * Diese Klasse enthält Methoden zum Zeichnen des Spielfelds, der Figuren und der Benutzeroberfläche.
 */
public class Draw {
    private static final int KACHELGROESSE = 64;
    private static final int BRETT_START_Y = 188;

    private int brettStartX() {
        int breite = Gdx.graphics.getWidth();
        return breite / 4 + breite / 2 / 15;
    }

    /**
     * Zeichnet die Statistiken der ausgewählten Figur und den aktuellen Spielerzug.
     *
     * @param statsfigur Die ausgewählte Figur
     * @param player1live Leben von Spieler 1
     * @param player2live Leben von Spieler 2
     * @param player Aktueller Spieler
     * @param batch SpriteBatch zum Zeichnen
     * @param figurstats BitmapFont für die Figurenstatistiken
     * @param font BitmapFont für den Spielerzug
     * @param sidefont BitmapFont für die Seitenlinie
     */
    public void drawstats(Figures statsfigur, int player1live, int player2live, int player, SpriteBatch batch,
            BitmapFont figurstats, BitmapFont font, BitmapFont sidefont) {

        int zugX = brettStartX() + 5 * KACHELGROESSE;
        int zugY = BRETT_START_Y - 2 * KACHELGROESSE;
        if (statsfigur != null) {
            boolean spielerEins = statsfigur.getPlayer() == 1;
            int textX = spielerEins ? 32 : brettStartX() + 15 * KACHELGROESSE;
            int textY = BRETT_START_Y + 13 * KACHELGROESSE - 24;
            int abstand = 40;
           

            figurstats.setColor(spielerEins ? Color.GREEN : Color.RED);
            figurstats.draw(batch, "Name: " + statsfigur.getName(), textX, textY);
            figurstats.draw(batch, "Attacke: " + statsfigur.getAttack(), textX, textY - abstand);
            figurstats.draw(batch, "Bewegung: " + statsfigur.getMove(), textX, textY - 2 * abstand);
            figurstats.draw(batch, "Angriffsreichweite: " + statsfigur.getAttackrange(), textX, textY - 3 * abstand);

            int leben = statsfigur instanceof Feste
                    ? (spielerEins ? player1live : player2live)
                    : statsfigur.getLive();
            figurstats.draw(batch, "Leben: " + leben, textX, textY - 4 * abstand);
        }
        font.draw(batch, "Spieler " + player + " ist am Zug", zugX, zugY);

        drawsideline(batch, sidefont);
    }

    /**
     * Zeichnet die Seitenlinie mit den Buchstaben und Zahlen zur Orientierung auf dem Spielfeld.
     *
     * @param batch SpriteBatch zum Zeichnen
     * @param font BitmapFont für die Seitenlinie
     */
    public void drawsideline(SpriteBatch batch, BitmapFont font) {
        int brettStartX = brettStartX();
        int brettStartY = BRETT_START_Y;
        int kachelGroesse = KACHELGROESSE;
        float yOben = BRETT_START_Y + 13 * KACHELGROESSE + KACHELGROESSE / 2f;
        String buchstaben = "ABCDEFGHIJKLM";
        for (int i = 0; i < buchstaben.length(); i++) {
            String zeichen = String.valueOf(buchstaben.charAt(i));
            float x = brettStartX + i * kachelGroesse;
            float y = brettStartY - kachelGroesse / 3f;
            font.draw(batch, zeichen, x, y, kachelGroesse,
                    com.badlogic.gdx.utils.Align.center, false);

            font.draw(batch, zeichen, x, yOben, kachelGroesse,
                    com.badlogic.gdx.utils.Align.center, false);
            String zahl = String.valueOf(i + 1);
            float yside = BRETT_START_Y + i * KACHELGROESSE + 2f * KACHELGROESSE / 3;
            float links = brettStartX() - KACHELGROESSE;
            float rechts = brettStartX() + 13 * KACHELGROESSE;

            font.draw(batch, zahl, links, yside, KACHELGROESSE,
                    com.badlogic.gdx.utils.Align.center, false);
            font.draw(batch, zahl, rechts, yside, KACHELGROESSE,
                    com.badlogic.gdx.utils.Align.center, false);
        }

    }

    /**
     * Malt die Felder, auf denen man sich bewegen und angreifen kann
     *
     * @param fields Gibt das Feld an das geprüft wir
     * @param i      Gibt die zahl an wo das feld im array liegt
     */
    public void drawattackandmove(Fieldparts fields, int i, int[] attackmalen, int[] bewegenmalen,
            ArrayList<Figures> figures, int playerturn, SpriteBatch batch) {
        int X = ((fields.Xpix / 82 * 64) + (Gdx.graphics.getWidth() / 4) + (Gdx.graphics.getWidth() / 2 / 15));
        int Y = fields.Ypix / 82 * 64 + 188;

        if (attackmalen != null) {
            for (int attack : attackmalen) {
                if (attack == i && attack > 0 && attack < 170) {
                    batch.draw(fields.getTextures().get(2), X, Y, 64, 64);
                }
            }
            if (bewegenmalen != null) {
                for (int move : bewegenmalen) {
                    for (Figures figure : figures) {
                        if (move == i && move > 0 && move < 170 && fields.X == figure.getX()
                                && fields.Y == figure.getY() && figure.getPlayer() != playerturn) {
                            batch.draw(fields.getTextures().get(2), X, Y, 64, 64);
                        } else if (move == i && move > 0 && move < 170 && fields.X == figure.getX()
                                && fields.Y == figure.getY() && figure.getPlayer() == playerturn) {
                            batch.draw(fields.getTextures().get(0), X, Y, 64, 64);
                        } else if (move == i && move > 0 && move < 170) {
                            batch.draw(fields.getTextures().get(1), X, Y, 64, 64);
                        }
                    }
                }
            }
        }
    }

    /**
     * Zeichnet die Buttons für die Bauphase und überprüft, ob einer davon angeklickt wurde.
     *
     * @param buildbuttons Die Bau-Buttons
     * @param clickx X-Koordinate des Mausklicks
     * @param clicky Y-Koordinate des Mausklicks
     * @param batch SpriteBatch zum Zeichnen
     * @param statsfigur Die ausgewählte Figur
     * @param playerturn Aktueller Spieler
     * @param maxlive Maximales Leben der Figuren
     * @return Index des angeklickten Buttons oder -1, wenn keiner angeklickt wurde
     */
    public int drawbutton(Buildbuttons buildbuttons, int clickx, int clicky, SpriteBatch batch, Figures statsfigur,
            int playerturn, Maxlive maxlive) {
        int xLinks = brettStartX() - (int)(2.5f * KACHELGROESSE);
        int xRechts = brettStartX() + (int)(14.5f * KACHELGROESSE);
        int buildfigure = -1;
        for (int j = 0; j < buildbuttons.getButton1().size(); j++) {
            Button button1 = buildbuttons.getButton1().get(j);
            Button button2 = buildbuttons.getButton2().get(j);
            int yLinks = button1.getYpix() + 64;
            int yRechts = button2.getYpix() + 64;
            boolean linksGetroffen = clickx >= xLinks && clickx < xLinks + 55
                    && clicky >= yLinks && clicky < yLinks + 55;
            boolean rechtsGetroffen = clickx >= xRechts && clickx < xRechts + 55
                    && clicky >= yRechts && clicky < yRechts + 55;
            if (linksGetroffen || rechtsGetroffen) {
                if (linksGetroffen) {
                    batch.draw(button1.getTextureclick(), xLinks, button1.getYpix() + 64, 55, 55);
                    batch.draw(button2.getTexture2(), xRechts, button2.getYpix() + 64, 55, 55);
                } else {
                    batch.draw(button2.getTextureclick2(), xRechts, button2.getYpix() + 64, 55, 55);
                    batch.draw(button1.getTexture(), xLinks, button1.getYpix() + 64, 55, 55);
                }
                buildfigure = j;
                if (j == 0 && Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
                    statsfigur = new Bauer(playerturn, 0, 0, maxlive.getMaxlivebauer());
                }
            } else {
                batch.draw(button1.getTexture(), xLinks, button1.getYpix() + 64, 55, 55);
                batch.draw(button2.getTexture2(), xRechts, button2.getYpix() + 64, 55, 55);
            }
        }
        return buildfigure;
    }

    /**
     * Bestimmt, auf welcher Seite der Bau-Buttons geklickt wurde.
     * @param clickx Die x-Koordinate des Mausklicks.
     * @param clicky Die y-Koordinate des Mausklicks.
     * @param buildbuttons Die Bau-Buttons.
     * @return 1 für die linke Seite, 2 für die rechte Seite, 0 wenn kein Button getroffen wurde.
     * 
     */
    public int buttonSide(int clickx, int clicky, Buildbuttons buildbuttons) {
        int xLinks = brettStartX() - 2 * KACHELGROESSE;
        int xRechts = brettStartX() + 14 * KACHELGROESSE;
        for (int j = 0; j < buildbuttons.getButton1().size(); j++) {
            Button button1 = buildbuttons.getButton1().get(j);
            Button button2 = buildbuttons.getButton2().get(j);
            int yLinks = button1.getYpix() + 64;
            int yRechts = button2.getYpix() + 64;

            boolean linksGetroffen = clickx >= xLinks && clickx < xLinks + 55
                    && clicky >= yLinks && clicky < yLinks + 55;
            boolean rechtsGetroffen = clickx >= xRechts && clickx < xRechts + 55
                    && clicky >= yRechts && clicky < yRechts + 55;
            if (linksGetroffen) {
                return 1;
            } else if (rechtsGetroffen) {
                return 2;
            } 
        }
        return 0;

    }

    /**
     * Zeichnet das Spielfeld.
     *
     * @param fields Das Feld, das gezeichnet wird
     * @param i Index des Feldes im Array
     * @param build Gibt an, ob sich das Spiel im Bau-Modus befindet
     * @param playerturn Aktueller Spieler
     * @param batch SpriteBatch zum Zeichnen
     */
    public void drawfield(Fieldparts fields, int i, boolean build, int playerturn, SpriteBatch batch) {
        int X = ((fields.Xpix / 82 * 64) + (Gdx.graphics.getWidth() / 4) + (Gdx.graphics.getWidth() / 2 / 15));
        int Y = fields.Ypix / 82 * 64 + 188;
        if (playerturn == 1) {
            batch.draw(Textures.spieler1, brettStartX() + 10 * KACHELGROESSE,
                    (int) (BRETT_START_Y - 2.5f * KACHELGROESSE), 64, 64);
        } else {
            batch.draw(Textures.spieler2, brettStartX() + 10 * KACHELGROESSE,
                    (int) (BRETT_START_Y - 2.5f * KACHELGROESSE), 64, 64);
        }
        boolean festepos = i == 6 || i == 7 || i == 8 || i == 163 || i == 162 || i == 164;
        if (build) {
            if (festepos) {
                assert true;
            } else if (i <= 13 * 3) {
                batch.draw(fields.getTextures().get(4), X, Y, 64, 64);
            } else if (i >= 13 * 10 + 1) {
                batch.draw(fields.getTextures().get(5), X, Y, 64, 64);
            }
        } else {
            if (festepos) {
                assert true;
            } else if (i <= 13 * 3) {
                batch.draw(fields.getTextures().get(6), X, Y, 64, 64);

            } else if (i >= 13 * 10 + 1) {
                batch.draw(fields.getTextures().get(7), X, Y, 64, 64);
            }

            else {
                batch.draw(fields.getTextures().get(0), X, Y, 64, 64);
            }

        }
    }

    /**
     * Malt die Figur auf das Spielfeld
     *
     * @param fields Gibt das Feld die geprüft wir an
     * @param figur  Gibt die Figur die geprüft wir an
     * @param clickx X-Koordinate des Mausklicks
     * @param clicky Y-Koordinate des Mausklicks
     * @param build Gibt an, ob sich das Spiel im Bau-Modus befindet
     * @param batch SpriteBatch zum Zeichnen
     */
    public void drawfigures(Fieldparts fields, Figures figur, int clickx, int clicky, boolean build,
            SpriteBatch batch) {
        float versatz = (KACHELGROESSE - 55) / 2f; // 4,5
        if (fields.X == figur.getX() && fields.Y == figur.getY()) {
            if (figur instanceof Feste) {
                if (!build) {
                    batch.draw(figur.getSpriteclick(), brettStartX() + (fields.Xpix / 82 * KACHELGROESSE),
                            BRETT_START_Y + fields.Ypix / 82 * KACHELGROESSE, 64, 64);
                }
            } else if (fields.X == clickx && fields.Y == clicky) {
                batch.draw(figur.getSpriteclick(), brettStartX() + (fields.Xpix / 82 * KACHELGROESSE) + versatz,
                        BRETT_START_Y + fields.Ypix / 82 * KACHELGROESSE + versatz, 55, 55);
            } else {
                batch.draw(figur.getSprite(), brettStartX() + (fields.Xpix / 82 * KACHELGROESSE) + versatz,
                        BRETT_START_Y + fields.Ypix / 82 * KACHELGROESSE + versatz, 55, 55);
            }
        }
    }

    /**
     * Zeichnet das Spiel.
     *
     * @param main Hauptklasse des Spiels
     * @param batch SpriteBatch zum Zeichnen
     * @param field Spielfeld
     * @param figures Liste der Figuren
     * @param leftClickX X-Koordinate des linken Mausklicks
     * @param leftClickY Y-Koordinate des linken Mausklicks
     * @param rightClickX X-Koordinate des rechten Mausklicks
     * @param rightClickY Y-Koordinate des rechten Mausklicks
     * @param inSetupPhase Gibt an, ob sich das Spiel in der Aufbauphase befindet
     * @param activePlayerId ID des aktiven Spielers
     * @param attackTargetIndices Indizes der Angriffsziele
     * @param moveTargetIndices Indizes der Bewegungsziele
     * @param displayedStatsFigure Figur, deren Statistiken angezeigt werden
     * @param buildbuttons Bau-Buttons
     * @param selectedBuildButtonIndex Index des ausgewählten Bau-Buttons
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

    /**
     * Zeichnet den Hintergrund des Spiels.
     * @param batch SpriteBatch zum Zeichnen
     * @param shapeRenderer ShapeRenderer zum Zeichnen der Formen
     */
    public void drawBackground(SpriteBatch batch, ShapeRenderer shapeRenderer) {
        shapeRenderer.setProjectionMatrix(batch.getProjectionMatrix());
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(0.5f, 0.5f, 0.5f, 1f);
        shapeRenderer.rect(0, 0, Gdx.graphics.getWidth()/4, Gdx.graphics.getHeight()); // x, y, Breite, Höhe
        shapeRenderer.rect(Gdx.graphics.getWidth()/4, 0, Gdx.graphics.getWidth()/2, Gdx.graphics.getHeight()/9); // x, y, Breite, Höhe
        shapeRenderer.rect(Gdx.graphics.getWidth()*3/4, 0, Gdx.graphics.getWidth()/4, Gdx.graphics.getHeight()); // x, y, Breite, Höhe
        shapeRenderer.end();
    }

}

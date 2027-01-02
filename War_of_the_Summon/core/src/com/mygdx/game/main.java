package com.mygdx.game;

import button.Buildbuttons;
import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import java.util.ArrayList;

import figures.*;

/**
 * Hauptklasse des Spiels, die das Spielfeld, die Figuren und die Spielmechanik verwaltet.
 */
public class main extends ApplicationAdapter {

   // Zeichnen und Ressourcen
    SpriteBatch batch;
    ShapeRenderer shapeRenderer;
    Texture loading;
    Texture winTexture1;
    Texture winTexture2;
    BitmapFont statsFont;
    BitmapFont fontplayerturn;
    BitmapFont fontside;

    // Spielfeld, Eingabe und Regeln
    Maxlive maxlive = new Maxlive();
    Field field = new Field();
    Click click = new Click();
    Auswahl auswahl = new Auswahl();
    Buildbuttons buildbuttons = new Buildbuttons();
    Calculate calculate = new Calculate();
    private Prüfungen prufungen = new Prüfungen();
    private final Draw draw = new Draw();

    // Spielstart, Aufstellphase und Zugwechsel
    private boolean gameStarted = false;
    private boolean inSetupPhase = true;
    private int setupTurnsCompleted = 0;
    private int activePlayerId = 1;
    private int player = 0; // Übernimmt im lokalen Modus den aktiven Spieler.
    private boolean endTurnRequested = false;

    // Figuren, Auswahl und Zielfelder
    private ArrayList<Figures> figures = new ArrayList<>();
    private Figures pendingPlacement; // Erst nach der Feldauswertung hinzufügen.
    private Figures selectedBoardFigure = null;
    private Figures displayedStatsFigure = null; // Darf von der Brettauswahl abweichen.
    private int selectedBuildButtonIndex = -1; // -1: kein Bau-Button gewählt.
    private int[] moveTargetIndices = null;   // null: keine Zielliste.
    private int[] attackTargetIndices = null;

    // Festungen, Sieg und Countdown
    private int player1CastleHealth = 45;
    private int player2CastleHealth = 45;
    private boolean player1Won = false;
    private boolean player2Won = false;
    int framesUntilClose = 1800;



    /**
     * Initialisiert das Spielbrett, die Buttons und die Festungsteile.
     */
    @Override
    public void create() {
        // connection();
        winTexture1 = new Texture("Player2win.png");
        winTexture2 = new Texture("Player1win.png");
        shapeRenderer = new ShapeRenderer();
        fontplayerturn = new BitmapFont();
        fontplayerturn.getData().setScale(1.5f);
        fontside= new BitmapFont();
        batch = new SpriteBatch();
        statsFont = new BitmapFont();
        statsFont.getData().scale(1.3f);
        field.generatField();
        buildbuttons.Buildbutton();
        Feste castle = new Feste(1, 0, 5, 15);
        figures.add(castle);
        castle = new Feste(1, 0, 6, 15);
        figures.add(castle);
        castle = new Feste(1, 0, 7, 15);
        figures.add(castle);
        castle = new Feste(2, 12, 5, 15);
        figures.add(castle);
        castle = new Feste(2, 12, 6, 15);
        figures.add(castle);
        castle = new Feste(2, 12, 7, 15);
        figures.add(castle);
    }

    /**
     * Hauptschleife: Zeichnet Brett, Figuren, Buttons und Werteanzeige. Prüft
     * Siegbedingungen und Spielerwechsel.
     */
    @Override
    public void render() {
        com.badlogic.gdx.utils.ScreenUtils.clear(0, 0, 0, 1);
        draw.drawBackground(batch, shapeRenderer);
        batch.begin();
        gameStarted = true;

        if (gameStarted && !player1Won && !player2Won) {
            playerturn();
            draw.drawgame(this, batch, field, figures, click.getLeftClickX(), click.getLeftClickY(),
                    click.getRightClickX(), click.getRightClickY(),
                    inSetupPhase, activePlayerId, attackTargetIndices, moveTargetIndices, displayedStatsFigure,
                    buildbuttons,
                    selectedBuildButtonIndex);
                    int buttontreffer=draw.drawbutton(buildbuttons, click.getButtonMausX(), click.getButtonMausY(),batch,displayedStatsFigure, activePlayerId, maxlive);
                    int seite = draw.buttonSide(click.getButtonMausX(), click.getButtonMausY(), buildbuttons);
                    selectedBuildButtonIndex = seite == activePlayerId ? buttontreffer : -1;
            if (Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
                if (displayedStatsFigure == null) {
                    displayedStatsFigure = auswahl.createStatsPreview(buttontreffer, seite, maxlive);
                }
            }
            if (pendingPlacement != null) {
                figures.add(pendingPlacement);
                pendingPlacement = null;
            }
            draw.drawstats(displayedStatsFigure, player1CastleHealth, player2CastleHealth, player, batch,
                    statsFont,fontplayerturn,fontside);
            deletdeadfigurs();
        } else if (!gameStarted && !player1Won && !player2Won) {

            batch.draw(Textures.loading, 700, 900);
        }
        end();
        if (player2Won || player1Won) {
            framesUntilClose--;
            statsFont.draw(batch, "Noch" + Math.round(framesUntilClose / 60f)
                    + " Sekunden bis das Spiel sich Schließt oder drücke Leertaste", 550, 350);
            if (framesUntilClose <= 0 || Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
                System.exit(0);
            }
        }

        batch.end();
    }

    /**
     * Gibt Ressourcen frei, wenn das Spiel beendet wird.
     */
    @Override
    public void dispose() {
        batch.dispose();
        statsFont.dispose();
        fontplayerturn.dispose();
        fontside.dispose();
        shapeRenderer.dispose();
        winTexture1.dispose();
        winTexture2.dispose();
    }

    

    /**
     * Entfernt pro Aufruf höchstens eine besiegte Einheit. Festungsteile bleiben
     * für die Siegprüfung erhalten.
     */
    public void deletdeadfigurs() {
        Figures figureToRemove = null;
        for (Figures candidate : figures) {
            if (!(candidate instanceof Feste))
                if (candidate.getLive() <= 0) {
                    figureToRemove = candidate;
                }
        }
        if (figureToRemove != null) {
            figures.remove(figureToRemove);
        }
    }

    /**
     * Verarbeitet eine Brettauswahl, einen Bauversuch oder das Aufheben der
     * aktuellen Auswahl.
     * @param tile Das angeklickte Feld
     * @param tileIndex Index des angeklickten Felds
     * @param candidate Die ausgewählte Figur, die platziert oder bewegt werden soll.
     */
    public void clickfigures(Fieldparts tile, int tileIndex, Figures candidate) {
        boolean shouldResetSelection = true;
        if (candidate.getX() == click.getLeftClickX() && candidate.getY() == click.getLeftClickY()
                && tile.X == click.getLeftClickX()
                && tile.Y == click.getLeftClickY() && moveTargetIndices == null) {
            moveTargetIndices = calculate.calculatmove(click.getLeftClickX(), click.getLeftClickY(), tileIndex,
                    candidate);
            attackTargetIndices = calculate.calculateattack(click.getLeftClickX(), click.getLeftClickY(), tileIndex,
                    candidate);
            selectedBoardFigure = candidate;
            displayedStatsFigure = candidate;
        } else if (selectedBuildButtonIndex >= 0 && click.getRightClickX() == tile.X
                && click.getRightClickY() == tile.Y) {
            if (buildfigures(tileIndex)) {
                selectedBuildButtonIndex = -1;
                resetclick();
                endTurnRequested = true;
            }
        } else if (selectedBoardFigure != null && click.getRightClickX() > 0 && click.getRightClickY() > 0) {
            // Nach einem Angriff kann es für die Figur keine Angriffsziele mehr geben.
            if (attackTargetIndices != null) {
                for (int targetTileIndex : attackTargetIndices) {
                    if (targetTileIndex >= 0) {
                        if (field.getFieldparts().get(targetTileIndex).getX() == click.getRightClickX()
                                && field.getFieldparts().get(targetTileIndex).getY() == click.getRightClickY()) {
                            shouldResetSelection = false;
                            break;
                        }
                    }
                }
            }
            if (shouldResetSelection) {
                resetclick();
            }
        }
    }

    /**
     * Prüft, ob der gewählte Figurtyp auf diesem Feld platziert werden darf, und
     * bereitet die Figur vor.
     * 
     * @param tileIndex Index des Zielfelds in der Feldliste
     * @return true, wenn eine Figur zur Platzierung vorbereitet wurde
     */
    public boolean buildfigures(int tileIndex) {
        if (prufungen.safeplace(activePlayerId, tileIndex, figures, field)) {
            pendingPlacement = auswahl.selectBuildFigure(activePlayerId, selectedBuildButtonIndex,
                    click.getRightClickX(), click.getRightClickY(), maxlive);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Bewegt die ausgewählte eigene Figur auf das angeklickte Feld, wenn es
     * erreichbar und frei ist.
     *
     * @param tile Das angeklickte Zielfeld
     * @param tileIndex Index des angeklickten Zielfelds
     */
    public void movefigur(Fieldparts tile, int tileIndex) {
        boolean destinationUnoccupied = true;
        if (tile.X == click.getRightClickX() && tile.Y == click.getRightClickY() && moveTargetIndices != null
                && selectedBoardFigure.getPlayer() == activePlayerId) {
            for (int targetTileIndex : moveTargetIndices) {
                for (Figures figure : figures) {
                    if (tile.X == figure.getX() && tile.Y == figure.getY()) {
                        destinationUnoccupied = false;
                        break;
                    }
                }
                if (targetTileIndex == tileIndex && destinationUnoccupied) {
                    selectedBoardFigure.setX(click.getRightClickX());
                    selectedBoardFigure.setY(click.getRightClickY());
                    selectedBoardFigure.setMoved(true);
                    resetclick();
                    break;
                }
            }
        }
    }

    /**
     * Führt einen gültigen Angriff aus. Normale Gegner werden ein Feld Richtung
     * eigener Festung geschoben. Bei Festungsteilen rückt stattdessen der Angreifer
     * vor.
     *
     * @param tile Das angeklickte Zielfeld
     * @param tileIndex Index des angeklickten Zielfelds
     */
    public void attackfigure(Fieldparts tile, int tileIndex) {
        boolean targetFound = false;
        Figures defender = null;
        if (tile.X == click.getRightClickX() && tile.Y == click.getRightClickY() && attackTargetIndices != null
                && selectedBoardFigure.getPlayer() == activePlayerId) {
            for (int targetTileIndex : attackTargetIndices) {
                for (Figures figure : figures) {
                    if (targetTileIndex == tileIndex && tile.X == figure.getX() && tile.Y == figure.getY()
                            && figure.getPlayer() != activePlayerId) {
                        targetFound = true;
                        defender = figure;
                    }
                }

                if (targetFound) {
                    if (defender instanceof Feste) {
                        if (defender.getPlayer() == 1) {
                            selectedBoardFigure.setX(defender.getX() + selectedBoardFigure.getAttackrange());
                        } else {
                            selectedBoardFigure.setX(defender.getX() - selectedBoardFigure.getAttackrange());
                        }
                    } else {
                        if (defender.getPlayer() == 1) {
                            defender.setX(defender.getX() - 1);
                        } else {
                            defender.setX(defender.getX() + 1);
                        }
                        selectedBoardFigure.setX(click.getRightClickX());
                        selectedBoardFigure.setY(click.getRightClickY());
                    }
                    defender.setLive(defender.getLive() - selectedBoardFigure.getAttack());
                    selectedBoardFigure.setMoved(true);
                    selectedBoardFigure.setAttacked(true);
                    resetclick();
                    break;
                }
            }
        }
    }

    /**
     * Wechselt nach einem Bauzug oder per Leertaste den Spieler. Nach zehn Zügen
     * endet die Aufstellphase.
     */
    public void buildphase() {
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE) || endTurnRequested) {
            if (activePlayerId == 1) {
                activePlayerId = 2;
            } else if (activePlayerId == 2) {
                activePlayerId = 1;
            }
            setupTurnsCompleted += 1;
            endTurnRequested = false;
            resetclick();
        }
        if (setupTurnsCompleted == 10) {
            inSetupPhase = false;
        }
    }

    /**
     * Wechselt per Leertaste den Spieler und setzt Bewegungs- und Angriffsstatus
     * für den nächsten Zug zurück.
     */
    public void gamephase() {
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            if (activePlayerId == 1) {
                activePlayerId = 2;
            } else if (activePlayerId == 2) {
                activePlayerId = 1;
            }
            for (Figures figure : figures) {
                figure.setMoved(false);
                figure.setAttacked(false);
            }

            resetclick();
        }

    }

    /**
     * Löscht die Brettauswahl und ihre Ziele. Setzt Klickkoordinaten auf -1 und
     * lässt die Stats-Anzeige stehen.
     */
    public void resetclick() {
        moveTargetIndices = null;
        attackTargetIndices = null;
        click.cleanRightClick();
        click.cleanLeftClick();
        selectedBoardFigure = null;

    }

    /**
     * Erfasst neue Mausklicks. Ein Linksklick verwirft zuerst die alte
     * Brettauswahl.
     */
    public void clickhandler() {
        leftClick();
        click.rightClick();
    }

    public void leftClick() {

        if (click.wasleftClick()) {
            resetclick();
            displayedStatsFigure = null;
            click.captureLeftClick();
        }
    }

    /**
     * Summiert die Lebenspunkte der Festungsteile je Spieler und zeigt bei einem
     * Sieg den Gewinner an.
     */
    public void end() {
        if (figures != null) {
            player1CastleHealth = 0;
            player2CastleHealth = 0;
            for (Figures castlePart : figures) {
                if (castlePart instanceof Feste) {
                    if (castlePart.getPlayer() == 1) {
                        player1CastleHealth += castlePart.getLive();
                    } else if (castlePart.getPlayer() == 2) {
                        player2CastleHealth += castlePart.getLive();
                    }
                }
            }
        }
        if (player1CastleHealth <= 0) {
            resetclick();
            player2Won = true;

        } else if (player2CastleHealth <= 0) {
            resetclick();
            player1Won = true;

        }
        if (player1Won || player2Won) {
            figures = null;
            field = null;
            if (player2Won) {
                batch.draw(winTexture1, 550, 400);
            } else if (player1Won) {
                batch.draw(winTexture2, 550, 400);
            }
        }
    }

    /*
     * Bestimmt, welcher Spieler am Zug ist und ruft die entsprechenden Methoden
     * auf, um Klicks zu verarbeiten und die Spielphase zu bestimmen.
     */
    public void playerturn() {
        player = activePlayerId;
        if (player == activePlayerId) {
            clickhandler();
            if (inSetupPhase) {
                buildphase();
            } else {
                gamephase();
            }
        }
    }
}
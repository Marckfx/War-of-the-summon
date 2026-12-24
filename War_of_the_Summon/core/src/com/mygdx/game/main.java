package com.mygdx.game;

import button.Buildbuttons;
import button.Button;
import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;

import java.io.*;
import java.net.*;
import java.util.ArrayList;

import figures.*;

public class main extends ApplicationAdapter {

    // Zeichenressourcen und Bausteine für Brett, Eingabe und Regeln.
    SpriteBatch batch;
    Maxlive maxlive = new Maxlive();
    Field field = new Field();
    Click click = new Click();
    Buildbuttons buildbuttons = new Buildbuttons();
    Calculate calculate = new Calculate();
    // Klickkoordinaten auf dem Brett. -1 bedeutet: kein Klick gespeichert.
    private int leftClickX = -1;
    private int leftClickY = -1;
    private int rightClickX = -1;
    private int rightClickY = -1;
    // Spieler, der aktuell am Zug ist. Die beiden nächsten Felder zählen die
    // Festungs-Lebenspunkte.
    private int activePlayerId = 1;
    private int player1CastleHealth = 45;
    private int player2CastleHealth = 45;
    // Index des gewählten Bau-Buttons. -1 bedeutet: kein Button gewählt.
    private int selectedBuildButtonIndex = -1;
    // Anzahl abgeschlossener Züge in der anfänglichen Aufstellphase.
    private int setupTurnsCompleted = 0;
    // Im lokalen Modus übernimmt dieser Wert den aktiven Spieler.
    private int player = 0;
    private boolean newturn = false;
    // Nur während der anfänglichen Aufstellung; die Bauzonen sind davon unabhängig.
    private boolean inSetupPhase = true;
    // Ein erfolgreicher Bauzug fordert den nächsten Spielerwechsel an.
    private boolean endTurnRequested = false;
    // Siegerstatus für Anzeige und Countdown.
    private boolean player1Won = false;
    private boolean player2Won = false;
    private boolean gameStarted = false;
    // Merker aus der früheren Ergebnisübertragung.
    private boolean sendpoints = false;
    // Indizes in der Feldliste. null bedeutet, dass dafür keine Zielliste vorliegt.
    private int[] moveTargetIndices = null;
    private int[] attackTargetIndices = null;
    // Bereits erzeugt; erst nach der Auswertung aller Felder zur Figurenliste
    // hinzufügen.
    private Figures pendingPlacement;
    // Ausgewählte Brettfigur für Bewegung und Angriff.
    private Figures selectedBoardFigure = null;
    // Figur für die Werteanzeige; darf von der Brettauswahl abweichen.
    private Figures displayedStatsFigure = null;
    // Figuren auf dem Brett, einschließlich der Festungsteile.
    private ArrayList<Figures> figures = new ArrayList<>();
    // Verbindung und Nachrichten aus dem früheren Netzwerkmodus.
    private Socket socket;
    private String outgoingMessage;
    private String receivedBoardState;
    // Zeichenwerkzeuge für Brett, Figuren und Buttons.
    private final Draw draw = new Draw();
    // Lade-Textur für den Startbildschirm.
    Texture loading;
    // Verbleibende Render-Durchläufe bis zum Schließen nach einem Sieg.
    int framesUntilClose = 1800;
    // Felder des alten Login-Ablaufs; lokales Spiel überspringt ihn.
    int ID;
    String username = null;
    String password = null;
    boolean singup = false;
    boolean textshown = false;
    Keyboard keyboard = new Keyboard();
    String key = "marck1826158128561825621785618";
    // Schrift für Werteanzeige und Statusmeldungen.
    BitmapFont statsFont;

    /**
     * Initialisiert das Spielbrett, die Buttons und die Festungsteile.
     */
    @Override
    public void create() {
        // connection();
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
        ScreenUtils.clear(0, 0, 0, 1);
        batch.begin();
        if (username != null && password != null && !singup) {
            // singin();
        }
        gameStarted = true;
        singup = true;

        if (singup) {
            if (gameStarted && !player1Won && !player2Won) {
                /*
                 * if (newturn) {
                 * getsend();
                 * }
                 */
                player = activePlayerId;
                if (player == activePlayerId) {
                    clickhandler();
                    if (inSetupPhase) {
                        buildphase();
                    } else {
                        gamephase();
                    }
                }
                for (int tileIndex = 1; tileIndex < field.getFieldparts().size(); tileIndex++) {
                    Fieldparts tile = field.getFieldparts().get(tileIndex);
                    draw.drawfield(tile, tileIndex, inSetupPhase, activePlayerId, batch);
                    draw.drawattackandmove(tile, tileIndex, attackTargetIndices, moveTargetIndices, figures,
                            activePlayerId, batch);
                    for (Figures figure : figures) {
                        draw.drawfigures(tile, figure, leftClickX, leftClickY, inSetupPhase, batch);
                        clickfigures(tile, tileIndex, figure);
                    }
                    movefigur(tile, tileIndex);
                    attackfigure(tile, tileIndex);
                }
                selectedBuildButtonIndex = draw.drawbutton(buildbuttons, leftClickX, leftClickY, batch,
                        displayedStatsFigure, activePlayerId, maxlive);
                if (Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
                    displayedStatsFigure = creatstatsfigure(selectedBuildButtonIndex);
                }
                if (pendingPlacement != null) {
                    figures.add(pendingPlacement);
                    pendingPlacement = null;
                }
                draw.drawstats(displayedStatsFigure, player1CastleHealth, player2CastleHealth, player, batch,
                        statsFont);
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
        } else {

            if (!textshown && username == null) {
                statsFont.draw(batch, "bitte gib dein Usernamen ein und bestätige mit Enter", 350, 750);
                String input = keyboard.buttonpress();
                statsFont.draw(batch, input, 450, 550);
                if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
                    username = input;
                    textshown = true;
                    keyboard.setX("");
                    System.out.println(username);
                }
            }
            if (textshown && password == null) {
                statsFont.draw(batch, "bitte gib dein Passwort ein und bestätige mit enter", 350, 750);
                String input = keyboard.buttonpress();
                statsFont.draw(batch, input, 450, 550);
                if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER) && input.length() > 0) {
                    password = input;
                    System.out.println(password);
                    textshown = false;
                }
            }
        }
        batch.end();
    }

    /**
     * Gibt die Zeichenressourcen frei.
     */
    @Override
    public void dispose() {
        batch.dispose();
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
     * Liest den übertragenen Brettstand ein und ersetzt die aktuelle Figurenliste.
     */
    public void getsend() {

        String boardState = receivedBoardState;
        String[] figureRecords = boardState.split("/");
        ArrayList<Figures> receivedFigures = new ArrayList<>();
        for (String figureRecord : figureRecords) {
            String[] figureFields = figureRecord.split("#");
            int ownerId = Integer.parseInt(figureFields[1]);
            int currentHealth = Integer.parseInt(figureFields[2]);
            int boardX = Integer.parseInt(figureFields[3]);
            int boardY = Integer.parseInt(figureFields[4]);
            getrightfigure(figureFields[0], ownerId, boardX, boardY, currentHealth, receivedFigures);
        }
        figures = receivedFigures;
        newturn = false;
    }

    /**
     * Erzeugt anhand des übertragenen Figurentyps eine Figur und fügt sie der
     * empfangenen Figurenliste hinzu.
     */
    public void getrightfigure(String figureType, int ownerId, int boardX, int boardY, int currentHealth,
            ArrayList<Figures> receivedFigures) {
        switch (figureType) {
            case "Bauer":
                receivedFigures.add(new Bauer(ownerId, boardX, boardY, currentHealth));
                break;
            case "Feste":
                receivedFigures.add(new Feste(ownerId, boardX, boardY, currentHealth));
                break;
            case "Armbrustschuetze":
                receivedFigures.add(new Armbrustschuetze(ownerId, boardX, boardY, currentHealth));
                break;
            case "Drache":
                receivedFigures.add(new Drache(ownerId, boardX, boardY, currentHealth));
                break;
            case "Katapult":
                receivedFigures.add(new Katapult(ownerId, boardX, boardY, currentHealth));
                break;
            case "Oger":
                receivedFigures.add(new Oger(ownerId, boardX, boardY, currentHealth));
                break;
            case "Priester":
                receivedFigures.add(new Priester(ownerId, boardX, boardY, currentHealth));
                break;
            case "Reiter":
                receivedFigures.add(new Reiter(ownerId, boardX, boardY, currentHealth));
                break;
            case "Schildwacht":
                receivedFigures.add(new Schildwacht(ownerId, boardX, boardY, currentHealth));
                break;
            case "Turm":
                receivedFigures.add(new Turm(ownerId, boardX, boardY, currentHealth));
                break;
            case "Uruk":
                receivedFigures.add(new Uruk(ownerId, boardX, boardY, currentHealth));
                break;
            case "Viper":
                receivedFigures.add(new Viper(ownerId, boardX, boardY, currentHealth));
                break;
            case "Waechter":
                receivedFigures.add(new Waechter(ownerId, boardX, boardY, currentHealth));
                break;
        }
    }

    /**
     * Verarbeitet eine Brettauswahl, einen Bauversuch oder das Aufheben der
     * aktuellen Auswahl.
     */
    public void clickfigures(Fieldparts tile, int tileIndex, Figures candidate) {
        boolean shouldResetSelection = true;
        if (candidate.getX() == leftClickX && candidate.getY() == leftClickY && tile.X == leftClickX
                && tile.Y == leftClickY && moveTargetIndices == null) {
            moveTargetIndices = calculate.calculatmove(leftClickX, leftClickY, tileIndex, candidate);
            attackTargetIndices = calculate.calculateattack(leftClickX, leftClickY, tileIndex, candidate);
            selectedBoardFigure = candidate;
            displayedStatsFigure = candidate;
        } else if (selectedBuildButtonIndex >= 0 && rightClickX == tile.X && rightClickY == tile.Y) {
            if (buildfigures(tileIndex)) {
                selectedBuildButtonIndex = -1;
                resetclick();
                endTurnRequested = true;
            }
        } else if (selectedBoardFigure != null && rightClickX > 0 && rightClickY > 0) {
            // Nach einem Angriff kann es für die Figur keine Angriffsziele mehr geben.
            if (attackTargetIndices != null) {
                for (int targetTileIndex : attackTargetIndices) {
                    if (targetTileIndex >= 0) {
                        if (field.getFieldparts().get(targetTileIndex).getX() == rightClickX
                                && field.getFieldparts().get(targetTileIndex).getY() == rightClickY) {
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
    public Figures creatstatsfigure(int tileIndex) {
        if (Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
            Gdx.app.log("Buildbutton", "Button " + selectedBuildButtonIndex + " wurde gewählt.");
            tileIndex = 6;
            if (selectedBuildButtonIndex == 0) {
                    return new Bauer(activePlayerId, 0, 0, maxlive.getMaxlivebauer());           
                
            } else if (selectedBuildButtonIndex == 1) {
               
                    return new Armbrustschuetze(activePlayerId, 0, 0, maxlive.getMaxlivearmbrustschuetze());
             
            } else if (selectedBuildButtonIndex == 2) {
               
                    return new Drache(activePlayerId, 0, 0, maxlive.getMaxlivedrache());
                
            } else if (selectedBuildButtonIndex == 3) {
                
                    return new Katapult(activePlayerId, 0, 0, maxlive.getMaxlivekatapult());
                
            } else if (selectedBuildButtonIndex == 4) {
              
                    return new Oger(activePlayerId, 0, 0, maxlive.getMaxliveoger());
                
            } else if (selectedBuildButtonIndex == 5) {
                    return new Priester(activePlayerId, 0, 0, maxlive.getMaxlivepriester()); 
            } else if (selectedBuildButtonIndex == 6) {

                    return new Reiter(activePlayerId, 0, 0, maxlive.getMaxlivereiter()); 
                
            } else if (selectedBuildButtonIndex == 7) {
                return new Schildwacht(activePlayerId, 0, 0, maxlive.getMaxliveschildwacht());
                
            } else if (selectedBuildButtonIndex == 8) {
              
                    return new Turm(activePlayerId, 0, 0, maxlive.getMaxliveturm());
                
            } else if (selectedBuildButtonIndex == 9) {
              
                    return new Uruk(activePlayerId, 0, 0, maxlive.getMaxliveuruk());
                
            } else if (selectedBuildButtonIndex == 10) {
               
                    return new Viper(activePlayerId, 0, 0, maxlive.getMaxliveViper());
                
            } else if (selectedBuildButtonIndex == 11) {
               
                    return new Waechter(activePlayerId, 0, 0, maxlive.getMaxlivewaechter());
                
            }
        }
        return null;
    }

    /**
     * Prüft, ob der gewählte Figurtyp auf diesem Feld platziert werden darf, und
     * bereitet die Figur vor.
     * 
     * @param tileIndex Index des Zielfelds in der Feldliste
     * @return true, wenn eine Figur zur Platzierung vorbereitet wurde
     */
    public boolean buildfigures(int tileIndex) {
        if (selectedBuildButtonIndex == 0) {
            if (activePlayerId == 1 && tileIndex <= 39 && tileIndex != 6 && tileIndex != 7 && tileIndex != 8) {
                pendingPlacement = new Bauer(activePlayerId, rightClickX, rightClickY, maxlive.getMaxlivebauer());
                return true;
            } else if (activePlayerId == 2 && tileIndex > 130 && tileIndex != 163 && tileIndex != 162
                    && tileIndex != 164) {
                pendingPlacement = new Bauer(activePlayerId, rightClickX, rightClickY, maxlive.getMaxlivebauer());
                return true;
            }
        } else if (selectedBuildButtonIndex == 1) {
            if (activePlayerId == 1 && tileIndex <= 39 && tileIndex != 6 && tileIndex != 7 && tileIndex != 8) {
                pendingPlacement = new Armbrustschuetze(activePlayerId, rightClickX, rightClickY,
                        maxlive.getMaxlivearmbrustschuetze());
                return true;
            } else if (activePlayerId == 2 && tileIndex > 130 && tileIndex != 163 && tileIndex != 162
                    && tileIndex != 164) {
                pendingPlacement = new Armbrustschuetze(activePlayerId, rightClickX, rightClickY,
                        maxlive.getMaxlivearmbrustschuetze());
                return true;
            }
        } else if (selectedBuildButtonIndex == 2) {
            if (activePlayerId == 1 && tileIndex <= 39 && tileIndex != 6 && tileIndex != 7 && tileIndex != 8) {
                pendingPlacement = new Drache(activePlayerId, rightClickX, rightClickY, maxlive.getMaxlivedrache());
                return true;
            } else if (activePlayerId == 2 && tileIndex > 130 && tileIndex != 163 && tileIndex != 162
                    && tileIndex != 164) {
                pendingPlacement = new Drache(activePlayerId, rightClickX, rightClickY, maxlive.getMaxlivedrache());
                return true;
            }
        } else if (selectedBuildButtonIndex == 3) {
            if (activePlayerId == 1 && tileIndex <= 39 && tileIndex != 6 && tileIndex != 7 && tileIndex != 8) {
                pendingPlacement = new Katapult(activePlayerId, rightClickX, rightClickY, maxlive.getMaxlivekatapult());
                return true;
            } else if (activePlayerId == 2 && tileIndex > 130 && tileIndex != 163 && tileIndex != 162
                    && tileIndex != 164) {
                pendingPlacement = new Katapult(activePlayerId, rightClickX, rightClickY, maxlive.getMaxlivekatapult());
                return true;
            }
        } else if (selectedBuildButtonIndex == 4) {
            if (activePlayerId == 1 && tileIndex <= 39 && tileIndex != 6 && tileIndex != 7 && tileIndex != 8) {
                pendingPlacement = new Oger(activePlayerId, rightClickX, rightClickY, maxlive.getMaxliveoger());
                return true;
            } else if (activePlayerId == 2 && tileIndex > 130 && tileIndex != 163 && tileIndex != 162
                    && tileIndex != 164) {
                pendingPlacement = new Oger(activePlayerId, rightClickX, rightClickY, maxlive.getMaxliveoger());
                return true;
            }
        } else if (selectedBuildButtonIndex == 5) {
            if (activePlayerId == 1 && tileIndex <= 39 && tileIndex != 6 && tileIndex != 7 && tileIndex != 8) {
                pendingPlacement = new Priester(activePlayerId, rightClickX, rightClickY, maxlive.getMaxlivepriester());
                return true;
            } else if (activePlayerId == 2 && tileIndex > 130 && tileIndex != 163 && tileIndex != 162
                    && tileIndex != 164) {
                pendingPlacement = new Priester(activePlayerId, rightClickX, rightClickY, maxlive.getMaxlivepriester());
                return true;
            }
        } else if (selectedBuildButtonIndex == 6) {
            if (activePlayerId == 1 && tileIndex <= 39 && tileIndex != 6 && tileIndex != 7 && tileIndex != 8) {
                pendingPlacement = new Reiter(activePlayerId, rightClickX, rightClickY, maxlive.getMaxlivereiter());
                return true;
            } else if (activePlayerId == 2 && tileIndex > 130 && tileIndex != 163 && tileIndex != 162
                    && tileIndex != 164) {
                pendingPlacement = new Reiter(activePlayerId, rightClickX, rightClickY, maxlive.getMaxlivereiter());
                return true;
            }
        } else if (selectedBuildButtonIndex == 7) {
            if (activePlayerId == 1 && tileIndex <= 39 && tileIndex != 6 && tileIndex != 7 && tileIndex != 8) {
                pendingPlacement = new Schildwacht(activePlayerId, rightClickX, rightClickY,
                        maxlive.getMaxliveschildwacht());
                return true;
            } else if (activePlayerId == 2 && tileIndex > 130 && tileIndex != 163 && tileIndex != 162
                    && tileIndex != 164) {
                pendingPlacement = new Schildwacht(activePlayerId, rightClickX, rightClickY,
                        maxlive.getMaxliveschildwacht());
                return true;
            }
        } else if (selectedBuildButtonIndex == 8) {
            if (activePlayerId == 1 && tileIndex <= 39 && tileIndex != 6 && tileIndex != 7 && tileIndex != 8) {
                pendingPlacement = new Turm(activePlayerId, rightClickX, rightClickY, maxlive.getMaxliveturm());
                return true;
            } else if (activePlayerId == 2 && tileIndex > 130 && tileIndex != 163 && tileIndex != 162
                    && tileIndex != 164) {
                pendingPlacement = new Turm(activePlayerId, rightClickX, rightClickY, maxlive.getMaxliveturm());
                return true;
            }
        } else if (selectedBuildButtonIndex == 9) {
            if (activePlayerId == 1 && tileIndex <= 39 && tileIndex != 6 && tileIndex != 7 && tileIndex != 8) {
                pendingPlacement = new Uruk(activePlayerId, rightClickX, rightClickY, maxlive.getMaxliveuruk());
                return true;
            } else if (activePlayerId == 2 && tileIndex > 130 && tileIndex != 163 && tileIndex != 162
                    && tileIndex != 164) {
                pendingPlacement = new Uruk(activePlayerId, rightClickX, rightClickY, maxlive.getMaxliveuruk());
                return true;
            }
        } else if (selectedBuildButtonIndex == 10) {
            if (activePlayerId == 1 && tileIndex <= 39 && tileIndex != 6 && tileIndex != 7 && tileIndex != 8) {
                pendingPlacement = new Viper(activePlayerId, rightClickX, rightClickY, maxlive.getMaxliveViper());
                return true;
            } else if (activePlayerId == 2 && tileIndex > 130 && tileIndex != 163 && tileIndex != 162
                    && tileIndex != 164) {
                pendingPlacement = new Viper(activePlayerId, rightClickX, rightClickY, maxlive.getMaxliveViper());
                return true;
            }
        } else if (selectedBuildButtonIndex == 11) {
            if (activePlayerId == 1 && tileIndex <= 39 && tileIndex != 6 && tileIndex != 7 && tileIndex != 8) {
                pendingPlacement = new Waechter(activePlayerId, rightClickX, rightClickY, maxlive.getMaxlivewaechter());
                return true;
            } else if (activePlayerId == 2 && tileIndex > 130 && tileIndex != 163 && tileIndex != 162
                    && tileIndex != 164) {
                pendingPlacement = new Waechter(activePlayerId, rightClickX, rightClickY, maxlive.getMaxlivewaechter());
                return true;
            }
        }
        return false;
    }

    /**
     * Bewegt die ausgewählte eigene Figur auf das angeklickte Feld, wenn es
     * erreichbar und frei ist.
     */
    public void movefigur(Fieldparts tile, int tileIndex) {
        boolean destinationUnoccupied = true;
        if (tile.X == rightClickX && tile.Y == rightClickY && moveTargetIndices != null
                && selectedBoardFigure.getPlayer() == activePlayerId) {
            for (int targetTileIndex : moveTargetIndices) {
                for (Figures figure : figures) {
                    if (tile.X == figure.getX() && tile.Y == figure.getY()) {
                        destinationUnoccupied = false;
                        break;
                    }
                }
                if (targetTileIndex == tileIndex && destinationUnoccupied) {
                    selectedBoardFigure.setX(rightClickX);
                    selectedBoardFigure.setY(rightClickY);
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
     */
    public void attackfigure(Fieldparts tile, int tileIndex) {
        boolean targetFound = false;
        Figures defender = null;
        if (tile.X == rightClickX && tile.Y == rightClickY && attackTargetIndices != null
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
                        selectedBoardFigure.setX(rightClickX);
                        selectedBoardFigure.setY(rightClickY);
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
        rightClickX = -1;
        rightClickY = -1;
        leftClickX = -1;
        leftClickY = -1;
        selectedBoardFigure = null;

    }

    /**
     * Erfasst neue Mausklicks. Ein Linksklick verwirft zuerst die alte
     * Brettauswahl.
     */
    public void clickhandler() {
        if (Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
            resetclick();
            displayedStatsFigure = null;
            leftClickY = click.clicksx();
            leftClickX = click.clicksy();

        }
        if (Gdx.input.isButtonJustPressed(Input.Buttons.RIGHT)) {
            rightClickY = click.clicksx();
            rightClickX = click.clicksy();
        }
    }

    /**
     * Summiert die Lebenspunkte der Festungsteile je Spieler und zeigt bei einem
     * Sieg den Gewinner an.
     */
    public void end() {
        Texture winTexture;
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
                winTexture = new Texture("Player2win.png");
                batch.draw(winTexture, 550, 400);
                outgoingMessage = "win2";
                if (!sendpoints && player == 2) {

                    sendpoints = true;
                }
            } else if (player1Won) {
                winTexture = new Texture("Player2win.png");
                batch.draw(winTexture, 550, 400);
                outgoingMessage = "win1";
                if (!sendpoints && player == 1) {

                    sendpoints = true;
                }
            }
        }
    }
}
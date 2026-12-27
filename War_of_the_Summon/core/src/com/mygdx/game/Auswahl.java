package com.mygdx.game;

import java.util.ArrayList;

import figures.*;

public class Auswahl {
    Prüfungen prufungen = new Prüfungen();

    /**
     * Wählt eine Figur zum Bauen aus.
     *
     * @param activePlayerId ID des aktiven Spielers
     * @param selectedBuildButtonIndex Index des ausgewählten Bau-Buttons
     * @param rightClickX X-Koordinate des Rechtsklicks
     * @param rightClickY Y-Koordinate des Rechtsklicks
     * @param maxlive Maximalleben der Figur
     * @return Die ausgewählte Figur oder null, wenn keine Figur ausgewählt wurde
     */
    public Figures selectBuildFigure(int activePlayerId, int selectedBuildButtonIndex, int rightClickX, int rightClickY, Maxlive maxlive) {
            switch (selectedBuildButtonIndex) {
                case 0:
                    return new Bauer(activePlayerId, rightClickX, rightClickY, maxlive.getMaxlivebauer());
                case 1:
                    return new Armbrustschuetze(activePlayerId, rightClickX, rightClickY,
                            maxlive.getMaxlivearmbrustschuetze());
                case 2:
                    return new Drache(activePlayerId, rightClickX, rightClickY, maxlive.getMaxlivedrache());
                case 3:
                    return new Katapult(activePlayerId, rightClickX, rightClickY,
                            maxlive.getMaxlivekatapult());
                case 4:
                    return new Oger(activePlayerId, rightClickX, rightClickY, maxlive.getMaxliveoger());
                case 5:
                    return new Priester(activePlayerId, rightClickX, rightClickY,
                            maxlive.getMaxlivepriester());
                case 6:
                    return new Reiter(activePlayerId, rightClickX, rightClickY, maxlive.getMaxlivereiter());
                case 7:
                    return new Schildwacht(activePlayerId, rightClickX, rightClickY,
                            maxlive.getMaxliveschildwacht());
                case 8:
                    return new Turm(activePlayerId, rightClickX, rightClickY, maxlive.getMaxliveturm());
                case 9:
                    return new Uruk(activePlayerId, rightClickX, rightClickY, maxlive.getMaxliveuruk());
                case 10:
                    return new Viper(activePlayerId, rightClickX, rightClickY, maxlive.getMaxliveViper());
                case 11:
                    return new Waechter(activePlayerId, rightClickX, rightClickY,
                            maxlive.getMaxlivewaechter());
                default:
                    return null;
            }
        } 

        /**
     * Erzeugt eine Figur für die Stats-Vorschau, ohne sie aufs Brett zu setzen.
     *
     * @param buttonIndex Index des angeklickten Figuren-Buttons
     * @return Vorschaufigur oder null, wenn kein Figuren-Button getroffen wurde
     */
    public Figures createStatsPreview(int buttonIndex, int activePlayerId, Maxlive maxlive) {
        switch (buttonIndex) {
            case 0:
                return new Bauer(activePlayerId, 0, 0, maxlive.getMaxlivebauer());
            case 1:
                return new Armbrustschuetze(activePlayerId, 0, 0, maxlive.getMaxlivearmbrustschuetze());
            case 2:
                return new Drache(activePlayerId, 0, 0, maxlive.getMaxlivedrache());
            case 3:
                return new Katapult(activePlayerId, 0, 0, maxlive.getMaxlivekatapult());
            case 4:
                return new Oger(activePlayerId, 0, 0, maxlive.getMaxliveoger());
            case 5:
                return new Priester(activePlayerId, 0, 0, maxlive.getMaxlivepriester());
            case 6:
                return new Reiter(activePlayerId, 0, 0, maxlive.getMaxlivereiter());
            case 7:
                return new Schildwacht(activePlayerId, 0, 0, maxlive.getMaxliveschildwacht());
            case 8:
                return new Turm(activePlayerId, 0, 0, maxlive.getMaxliveturm());
            case 9:
                return new Uruk(activePlayerId, 0, 0, maxlive.getMaxliveuruk());
            case 10:
                return new Viper(activePlayerId, 0, 0, maxlive.getMaxliveViper());
            case 11:
                return new Waechter(activePlayerId, 0, 0, maxlive.getMaxlivewaechter());
            default:
                return null;
        }
    }
        }



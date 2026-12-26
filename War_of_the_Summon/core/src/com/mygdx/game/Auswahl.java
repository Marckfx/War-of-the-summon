package com.mygdx.game;

import java.util.ArrayList;

import figures.*;

public class Auswahl {
    Prüfungen prufungen = new Prüfungen();

    /**
     * Prüft, ob der gewählte Figurtyp auf diesem Feld platziert werden darf, und
     * bereitet die Figur vor.
     * 
 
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
        }



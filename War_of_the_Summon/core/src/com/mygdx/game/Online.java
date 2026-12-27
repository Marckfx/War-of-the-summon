package com.mygdx.game;

public class Online {
     /**
     * Liest den übertragenen Brettstand ein und ersetzt die aktuelle Figurenliste.
     */
    /*public void getsend() {

        String boardState = receivedBoardState;
        String[] figureRecords = boardState.split("/");
        ArrayList<Figures> receivedFigures = new ArrayList<>();
        for (String figureRecord : figureRecords) {
            String[] figureFields = figureRecord.split("#");
            int ownerId = Integer.parseInt(figureFields[1]);
            int currentHealth = Integer.parseInt(figureFields[2]);
            int boardX = Integer.parseInt(figureFields[3]);
            int boardY = Integer.parseInt(figureFields[4]);
            receivedFigures.add(auswahl.getrightfigure(figureFields[0], ownerId, boardX, boardY, currentHealth, receivedFigures, maxlive));
        }
        figures = receivedFigures;
        newturn = false;
    }*/

    /**
     * Erzeugt anhand des übertragenen Figurentyps eine Figur und fügt sie der
     * empfangenen Figurenliste hinzu.
     */
    /*public void getrightfigure(String figureType, int ownerId, int boardX, int boardY, int currentHealth,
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
    }*/
                                //Render


        // if (singup) {
         /*
                 * if (newturn) {
                 * getsend();
                 * }
                 */
        /*} else {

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
        }*/



}

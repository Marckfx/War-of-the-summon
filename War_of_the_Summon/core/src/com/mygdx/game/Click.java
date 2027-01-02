package com.mygdx.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

/**
 * Diese Klasse enthält Methoden zur Verarbeitung von Mausklicks.
 */
public class Click {
        public int leftClickX = -1;
        public int leftClickY = -1;
        public int rightClickX = -1;
        public int rightClickY = -1;
        private int buttonMausX = -1;
        private int buttonMausY = -1;

        /**
         * Wertet den X Wert des Mausklicks aus
         *
         * @return den X Wert des Mausklicks
         */
        public int clicksx() {
                int breite = Gdx.graphics.getWidth();
                float mausX = Gdx.input.getX() * (1920f / breite);
                int brettStartX = breite / 4 + breite / 2 / 15; // wie in Draw.java
                float xAufBrett = mausX - brettStartX;

                if (xAufBrett < 0 || xAufBrett >= 13 * 64) {
                        return -1;
                }
                return (int) (xAufBrett / 64);
        }

        /**
         * Wertet den Y Wert des Mausklicks aus
         *
         * @return den Y Wert des Mausklicks
         */
        public int clicksy() {
                int hoehe = Gdx.graphics.getHeight();
                float mausY = (hoehe - 1 - Gdx.input.getY()) * (1080f / hoehe);
                float yAufBrett = mausY - 188;

                if (yAufBrett < 0 || yAufBrett >= 13 * 64) {
                        return -1;
                }
                return (int) (yAufBrett / 64);
        }

        /**
         * wertet aus, ob die linke Maustaste gedrückt wurde
         * 
         * @return true, wenn die linke Maustaste gedrückt wurde, sonst false
         */
        public boolean wasleftClick() {
                if (Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
                        return true;
                } else {
                        return false;
                }
        }

        /**
         * wertet aus, ob die rechte Maustaste gedrückt wurde
         * 
         * @return true, wenn die rechte Maustaste gedrückt wurde, sonst false
         */
        public boolean wasrightClick() {
                if (Gdx.input.isButtonJustPressed(Input.Buttons.RIGHT)) {
                        return true;
                } else {
                        return false;
                }
        }
        /**
         * Gibt die X-Koordinate des rechten Mausklicks zurück
         *
         * @return X-Koordinate des rechten Mausklicks
         */
        public int getRightClickX() {
                return rightClickX;
        }

        /**
         * Gibt die Y-Koordinate des rechten Mausklicks zurück
         *
         * @return Y-Koordinate des rechten Mausklicks
         */
        public int getRightClickY() {
                return rightClickY;
        }

        /**
         * Erfasst die Koordinaten des rechten Mausklicks
         */
        public void captureRightClick() {
       
                rightClickY = clicksx();
                rightClickX = clicksy();
        }

        /**
         * Setzt die Koordinaten des rechten Mausklicks zurück
         */
        public void cleanRightClick() {
                rightClickY = -1;
                rightClickX = -1;
        }

        /**
         * Verarbeitet einen rechten Mausklick
         */
        public void rightClick() {
                if (wasrightClick()) {
                        captureRightClick();
                }
        }

        /**
         * Gibt die X-Koordinate des linken Mausklicks zurück
         *
         * @return X-Koordinate des linken Mausklicks
         */
        public int getLeftClickX() {
                return leftClickX;
        }

        /**
         * Gibt die Y-Koordinate des linken Mausklicks zurück
         *
         * @return Y-Koordinate des linken Mausklicks
         */
        public int getLeftClickY() {
                return leftClickY;
        }

        /**
         * Erfasst die Koordinaten des linken Mausklicks
         */
        public void captureLeftClick() {
                leftClickY = clicksx();
                leftClickX = clicksy();
                int breite = Gdx.graphics.getWidth();
                int hoehe = Gdx.graphics.getHeight();
                buttonMausX = (int) (Gdx.input.getX() * (1920f / breite));
                buttonMausY = (int) ((hoehe - 1 - Gdx.input.getY()) * (1080f / hoehe));
        }

        /**
         * Setzt die Koordinaten des linken Mausklicks zurück
         */
        public void cleanLeftClick() {
                leftClickY = -1;
                leftClickX = -1;
                buttonMausX = -1;
                buttonMausY = -1;
        }

        /**
         * Verarbeitet einen linken Mausklick
         */
        public void leftClick() {
                if (wasleftClick()) {
                        captureLeftClick();
                }
        }

        /**
         * Gibt die X-Koordinate der Mausposition relativ zu den Buttons zurück
         *
         * @return X-Koordinate der Mausposition relativ zu den Buttons
         */
        public int getButtonMausX() {
                return buttonMausX;
        }

        /**
         * Gibt die Y-Koordinate der Mausposition relativ zu den Buttons zurück
         *
         * @return Y-Koordinate der Mausposition relativ zu den Buttons
         */
        public int getButtonMausY() {
                return buttonMausY;
        }
}

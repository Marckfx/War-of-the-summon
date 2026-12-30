package com.mygdx.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;


public class Click {
        private int mousex = 0;
        private int mousey = 0;
        public int leftClickX = -1;
        public int leftClickY = -1;
        public int rightClickX = -1;
        public int rightClickY = -1;

        /**
         * Wertet den X Wert des Mausklicks aus
         *
         * @return den X Wert des Mausklicks
         */
        public int clicksx() {
                mousex = (int)(Gdx.input.getX() * (1920f / Gdx.graphics.getWidth()) / 82);
                return mousex;
        }

        /**
         * Wertet den Y Wert des Mausklicks aus
         *
         * @return den Y Wert des Mausklicks
         */
        public int clicksy() {
                mousey = Math.abs((Gdx.graphics.getHeight() - 1 - Gdx.input.getY()) * (1080 / Gdx.graphics.getHeight()) / 82);
                return mousey;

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

        public int getRightClickX() {
                return rightClickX;
        }

        public int getRightClickY() {
                return rightClickY;
        }

        public void captureRightClick() {
                rightClickY = clicksx();
                rightClickX = clicksy();
        }

        public void cleanRightClick() {
                rightClickY = -1;
                rightClickX = -1;
        }

        public void rightClick() {
                if (wasrightClick()) {
                        captureRightClick();
                }
        }

        public int getLeftClickX() {
                return leftClickX;
        }

        public int getLeftClickY() {
                return leftClickY;
        }

        public void captureLeftClick() {
                leftClickY = clicksx();
                leftClickX = clicksy();
        }

        public void cleanLeftClick() {
                leftClickY = -1;
                leftClickX = -1;
        }

        public void leftClick() {
                if (wasleftClick()) {
                        captureLeftClick();
                }
        }

}

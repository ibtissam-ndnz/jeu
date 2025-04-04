package jeu;

import jeu.vue.GameView;
import jeu.controleur.GameController;

public class MainSwing {
    public static void main(String[] args) {
        GameView view = new GameView();
        new GameController(view);
        view.setVisible(true);
    }
}


package jeu.testsSwing;

import jeu.controleur.GameController;
import jeu.vue.GameView;
import javax.swing.*;

public class TestShipsPlacement {
    public static void main(String[] args) {
            GameView view = new GameView();
            GameController controller = new GameController(view);
            // Simule un clic sur un bouton de la grille pour placer un bateau
            JButton[][] placeGrid = view.getPlaceG();
            placeGrid[0][0].doClick(); // Clique sur une case
            System.out.println("Placement de bateau tenté en (0,0).");
    }
}

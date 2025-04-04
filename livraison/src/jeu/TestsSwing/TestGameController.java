package jeu.testsSwing;

import jeu.controleur.GameController;
import jeu.vue.GameView;
import javax.swing.*;

public class TestGameController {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameView view = new GameView();
            GameController controller = new GameController(view);
            
            // Test de démarrage de la partie
            view.getStartBtn().doClick(); // Simule un clic sur "Start"
            System.out.println("Bouton Start cliqué, initialisation du jeu.");
            // Vérification du changement d'écran
            if (view.getPlaceMsg() != null) {
                System.out.println("Écran de placement affiché.");
            } else {
                System.out.println("Erreur!! Écran de placement non affiché.");
            }
        });
    }
}

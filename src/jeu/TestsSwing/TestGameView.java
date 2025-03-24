package jeu.TestsSwing;
import javax.swing.*;
import jeu.controleur.GameController;
import jeu.vue.GameView;
public class TestGameView {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            jeu.vue.GameView view = new jeu.vue.GameView();
            view.setVisible(true);
            // Vérifie si la fenêtre s'affiche
            if (view.isVisible()) {
                System.out.println(" Fenêtre GameView affichée.");
            } else {
                System.out.println("Erreur : GameView ne s'affiche pas.");
            }
            // Vérifie la présence du bouton Start
            if (view.getStartBtn() != null) {
                System.out.println(" Bouton Start présent.");
            } else {
                System.out.println(" Erreur : Bouton Start manquant.");
            }
        });
    }
}


package jeu.VC;
import jeu.modele.players.*;
import jeu.modele.logics.BatailleNavale;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameController {
    private BatailleNavale modele;
    private GameView view;

    public GameController(BatailleNavale modele, GameView view) {
        this.modele = modele;
        this.view = view;

        // Lorsqu'on clique sur le bouton "Tirer", on effectue un tir
        view.addShootButtonListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int x = view.getShootX();
                int y = view.getShootY();
                boolean hit = modele.isHitValid(x, y);
                if (hit) {
                    view.updateButton(x, y, "X"); // X pour hit
                    view.setStatus("Touché !");
                } else {
                    view.updateButton(x, y, "0"); // 0 pour miss
                    view.setStatus("Raté !");
                }

                if (modele.isOver()) {
                    view.setStatus("Jeu terminé !");
                }
            }
        });
    
}

}

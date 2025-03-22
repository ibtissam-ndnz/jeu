package jeu.VC;
import jeu.VC.GameView;
import jeu.VC.GameController;

public class MainSwing {
    public static void main(String[] args) {
            GameView view = new GameView();
            GameController controller = new GameController(view);
            view.setVisible(true);
    }
}


package jeu.VC;
import jeu.modele.players.*;
import jeu.modele.logics.BatailleNavale;
import java.util.Scanner;
public class MainSwing {
    public static void main(String[] args) {
    	Scanner scanner = new Scanner(System.in);
    	Player player1 = new Human("Joueur 1",scanner);
	Player player2 = new RandomPlayer(); 
        BatailleNavale modele = new BatailleNavale(player1,player2);
        GameView view = new GameView();
        GameController controller = new GameController(modele,view);
    }
}


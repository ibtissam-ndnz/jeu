package jeu.modele;

import jeu.modele.logics.Grid;
import jeu.modele.ships.Carrier;
import java.util.Scanner;
import jeu.modele.players.*;
import jeu.modele.BatailleNavale;
import jeu.modele.plays.*;
import jeu.modele.ships.*;

public class Demo {
    public static void main(String[] args) {
        Player human = new Human("Andrea", new Scanner(System.in));
        Player human2 = new Human("Mila", new Scanner(System.in));
        
        Player random = new RandomPlayer();
        BatailleNavale game = new BatailleNavale(human, random);
        Orchestrator playing = new Orchestrator(game);
        playing.play();
        
    }
}


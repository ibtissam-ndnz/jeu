package jeu.modele;

import jeu.modele.logics.Grid;
import jeu.modele.ships.Carrier;
import java.util.Scanner;
import jeu.modele.players.*;
import jeu.modele.logics.BatailleNavale;
import jeu.modele.plays.*;
import jeu.modele.ships.*;

public class Demo {
    public static void main(String[] args) {
        System.out.println("Bienvenue dans le jeu Bataille Navale!");

        Scanner scanner = new Scanner(System.in);

        System.out.println("Voulez-vous jouer contre un ami (0) ou contre l'ordinateur (1) ?");
        int choice = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Entrez le nom du premier joueur: ");
        String playerName1 = scanner.nextLine();
        Player human = new Human(playerName1, scanner);

        Player opponent;

        if (choice == 0) {
            System.out.print("Entrez le nom du deuxième joueur: ");
            String playerName2 = scanner.nextLine();
            System.out.println("Vous jouez contre un ami !");
            Player human2 = new Human(playerName2, scanner);
            opponent = human2;
        } else {
            System.out.println("Vous jouez contre l'ordinateur !");
            opponent = new RandomPlayer();
        }

        BatailleNavale game = new BatailleNavale(human, opponent);

        Orchestrator playing = new Orchestrator(game);
        playing.play();

        scanner.close();
    }
}


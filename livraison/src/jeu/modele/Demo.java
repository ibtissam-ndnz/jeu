package jeu.modele;

import jeu.modele.logics.Grid;
import jeu.modele.ships.Carrier;
import java.util.Scanner;
import jeu.modele.players.*;
import jeu.modele.logics.BatailleNavale;
import jeu.modele.plays.*;
import jeu.modele.ships.*;

/**
 * La classe Demo sert de point d'entrée pour lancer une partie de Bataille Navale en mode console.
 * L'utilisateur peut choisir de jouer contre un autre joueur humain ou contre l'ordinateur.
 */
public class Demo {

    /**
     * Méthode principale qui initialise et lance une partie de Bataille Navale.
     *
     * @param args arguments passés en ligne de commande (non utilisés ici)
     */
    public static void main(String[] args) {
        System.out.println("Bienvenue dans le jeu Bataille Navale!");

        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        while (choice != 0 && choice != 1) {
            try {
                System.out.println("Voulez-vous jouer contre un ami (0) ou contre l'ordinateur (1) ?");
                String input = scanner.nextLine(); 
                choice = Integer.parseInt(input); 

                if (choice != 0 && choice != 1) {
                    throw new IllegalArgumentException("Erreur: Vous devez entrer 0 pour un ami ou 1 pour l'ordinateur.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erreur: Veuillez entrer un nombre entier, 0 pour un ami ou 1 pour l'ordinateur.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        System.out.print("Veuillez entrer le nom du premier joueur: ");
        String playerName1 = scanner.nextLine();
        Player human = new Human(playerName1, scanner);

        Player opponent;

        if (choice == 0) {
            System.out.print("Veuillez entrer le nom du deuxième joueur: ");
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


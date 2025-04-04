package jeu.modele.plays;

import jeu.modele.players.*;
import jeu.modele.logics.*;

/**
 * La classe Orchestrator est responsable de l'orchestration de la partie de bataille navale.
 * Elle gère le déroulement du jeu en suivant les étapes suivantes : 
 * - Placement des navires par chaque joueur.
 * - Gestion des tours de jeu, en alternant entre les joueurs.
 * - Affichage de l'état des grilles pour chaque joueur et du statut de la partie.
 * - Détermination du gagnant une fois la partie terminée.
 */
public class Orchestrator {

    BatailleNavale game;

    /**
     * Constructeur de la classe Orchestrator.
     * Initialise l'orchestrateur avec un objet BatailleNavale, qui est responsable de la gestion du jeu.
     *
     * @param game l'objet BatailleNavale qui gère les règles et l'état de la partie.
     */
    public Orchestrator(BatailleNavale game) {
        this.game = game;
    }

    /**
     * Démarre le déroulement complet de la partie.
     * Ce processus inclut les actions suivantes :
     * - Le placement des navires des deux joueurs.
     * - Le déroulement des tours de chaque joueur où ils attaquent l'un l'autre.
     * - La gestion de l'affichage des grilles et des messages relatifs à l'état du jeu.
     * - Le suivi de la partie jusqu'à ce qu'un joueur gagne ou que la partie soit terminée.
     */
    public void play() {
        System.out.println(this.game.getCurrentPlayer() + ", c'est à vous de choisir vos bateaux !");
        this.game.player1.placeShips(this.game); 
        this.game.changePlayer(); 
        
        System.out.println("C'est à " + this.game.getCurrentPlayer() + " de choisir les bateaux.");
        this.game.player2.placeShips(this.game);
        
        while (!game.isOver()) {
            game.changePlayer(); 
            System.out.println("C'est le tour de " + this.game.getCurrentPlayer()); 
            System.out.println("Voici l'état de votre grille : "); 
            System.out.println(this.game.getCurrentGrid());
            System.out.println("Voici l'état de la grille de votre adversaire : ");
            System.out.println(this.game.getOppositeGrid().shotGridToString());
            this.game.getCurrentPlayer().attack(this.game); 
        }

        System.out.println("La partie est terminée ! Le gagnant est " + this.game.getWinner() + " !");
    }

}


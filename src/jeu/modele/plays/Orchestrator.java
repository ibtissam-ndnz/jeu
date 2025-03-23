package jeu.modele.plays;

import jeu.modele.players.*;
import jeu.modele.logics.*;

public class Orchestrator{

    BatailleNavale game;

    public Orchestrator(BatailleNavale game) {
        this.game = game;
    }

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



package jeu.modele.plays;

import jeu.util.*;
import jeu.modele.players.*;
import jeu.modele.logics.*;

public class Orchestrator implements EcouteurModele {

    BatailleNavale game;

    public Orchestrator(BatailleNavale game) {
        this.game = game;
        this.game.ajoutEcouteur(this); 
    }

    public void play() {
        System.out.println(this.game.player1 + ", c'est votre tour de choisir vos bateaux!");
        this.game.player1.placeShips(this.game);

        this.game.changePlayer();

        System.out.println("C'est le tour de " + this.game.player2 + " de choisir ses bateaux.");
        this.game.player2.placeShips(this.game);

        while (!game.isOver()) {
            game.changePlayer();
            System.out.println("C'est le tour de " + this.game.getCurrentPlayer());
            System.out.println("La situation de votre grille : ");
            System.out.println(this.game.getCurrentGrid());
            System.out.println("La situation de la grille de votre opposant : ");
            System.out.println(this.game.getOppositeGrid().shotGridToString());
            this.game.getCurrentPlayer().attack(this.game);
        }

        System.out.println("Le jeu est terminé! Le gagnant est " + this.game.getWinner() + "!");
    }

    @Override
    public void modeleMisAJour(Object source) {
        if (source instanceof BatailleNavale) {
            BatailleNavale game = (BatailleNavale) source;
            System.out.println("L'état du jeu a changé!");
        }
    }
}


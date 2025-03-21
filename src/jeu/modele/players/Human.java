package jeu.modele.players;

import jeu.modele.logics.*;
import jeu.modele.ships.*;
import java.awt.Point;
import java.util.List;
import java.util.Scanner;

public class Human extends AbstractPlayer {

    private Scanner scan;

    public Human(String name, Scanner scanner) {
        super(name);  
        this.scan = scanner;
    }

    @Override
    public void attack(BatailleNavale game) {
        System.out.println("Choisissez un coup");
        Point p = chooseMove();

        while (!game.isHitValid(p.x, p.y)) {
            System.out.println("Invalide! Choisissez un autre coup");
            p = chooseMove();
        }

        int status = game.fireShot(p.x, p.y, game.getOppositeGrid());

        if (status == 0) {
            System.out.println("Touché!");
            game.getOppositeGrid().getGrid()[p.x][p.y].setClicked(true);
            if (!game.isOver()) {
                attack(game);
            }
        } else if (status == 1) {
            System.out.println("Touché-coulé!");
            game.getOppositeGrid().getGrid()[p.x][p.y].setClicked(true);
        } else {
            System.out.println("Déjà choisi!");
            attack(game); 
        }
    }

    @Override
    public Point chooseMove() {
        String input = this.scan.next().toUpperCase();
        char columnChar = input.charAt(0);
        int row = Integer.parseInt(input.substring(1));

        int x = row - 1;
        int y = columnChar - 'A';

        return new Point(x, y);
    }

    @Override
    public void placeShips(BatailleNavale game) {
        if (ships.isEmpty()) {
            initialiseShips();
        }

        for (Ship ship : ships) {
            System.out.println("Choisissez la direction pour le bateau " + ship + " (0 --> horizontale, 1 --> verticale)");
            int d = this.scan.nextInt();
            ship.setDirection(d);

            while (d != 0 && d != 1) {
                System.out.println("Direction invalide! Vous devez choisir entre 0 et 1.");
                d = this.scan.nextInt();
                ship.setDirection(d);
            }

            System.out.println("Choisissez les coordonnees pour le bateau " + ship.getClass().getSimpleName() + "(x, y)");
            int x = this.scan.nextInt();
            int y = this.scan.nextInt();

            ship.setPosition(x, y);

            while (game.isPlacementValid(ship) != 0) {
                if (game.isPlacementValid(ship) == 1)
                    System.out.println("Coordonnees invalides ! Choisissez un autre coup.");
                else
                    System.out.println("Vous avez deja un bateau a ces coordonnees ! Choisissez un autre coup.");

                x = this.scan.nextInt();
                y = this.scan.nextInt();
                ship.setPosition(x, y);
            }

            game.placeShip(ship);
        }

        System.out.println("Votre grille initiale : ");
        System.out.println(game.getCurrentGrid());
    }
}


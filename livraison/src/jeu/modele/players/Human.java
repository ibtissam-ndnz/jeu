package jeu.modele.players;

import jeu.modele.logics.*;
import jeu.modele.ships.*;
import java.awt.Point;
import java.util.List;
import java.util.Scanner;

/**
 * Représente un joueur humain. 
 */
public class Human extends AbstractPlayer {

    private Scanner scan;  // Scanner pour la saisie des coordonnées du joueur

    /**
     * Constructeur d'un joueur humain.
     * @param name Le nom du joueur.
     * @param scanner L'instance de scanner pour la saisie.
     */
    public Human(String name, Scanner scanner) {
        super(name);
        this.scan = scanner;
    }

    /**
     * Méthode qui permet au joueur humain d'attaquer un autre joueur.
     * @param game Le jeu BatailleNavale.
     */
    @Override
    public void attack(BatailleNavale game) {
        Point p = chooseMove();

        while (!game.isHitValid(p.x, p.y)) {
            System.out.println("Coup invalide! Choisissez un autre tir.");
            p = chooseMove();
        }

        int status = game.fireShot(p.x, p.y, game.getOppositeGrid());
        handleAttackResult(status, game, p);
    }

    /**
     * Méthode qui demande au joueur de choisir un coup en saisissant les coordonnées.
     * @return Le point choisi par le joueur.
     */
    @Override
    public Point chooseMove() {
        Point p = null;
        boolean valid = false;

        while (!valid) {
            System.out.println("Entrez vos coordonnées pour le tir (ex : A1, B3, C10) :");
            String input = this.scan.next().toUpperCase();

            if (input.length() < 2 || input.length() > 3) {
                System.out.println("Format invalide! Utilisez le format A1, B3, C10.");
                continue;
            }

            char columnChar = input.charAt(0);
            int row = 0;

            try {
                row = Integer.parseInt(input.substring(1));
            } catch (NumberFormatException e) {
                System.out.println("Erreur: Le numéro de ligne est invalide. Veuillez entrer un numéro entre 1 et 10.");
                continue;
            }

            if (columnChar < 'A' || columnChar > 'J' || row < 1 || row > 10) {
                System.out.println("Coordonnées invalides! Assurez-vous que la lettre est entre A et J.");
            } else {
                int x = row - 1; 
                int y = columnChar - 'A'; 
                p = new Point(x, y);
                valid = true;
            }
        }

        return p;
    }

    /**
     * Méthode qui permet au joueur de placer ses navires sur la grille du jeu.
     * @param game Le jeu BatailleNavale.
     */
    @Override
    public void placeShips(BatailleNavale game) {
        if (ships.isEmpty()) {
            initialiseShips();
        }

        for (Ship ship : ships) {
            int d = -1;
            while (d != 0 && d != 1) {
                System.out.println("Choisissez la direction pour le bateau " + ship + " (0 --> horizontale, 1 --> verticale)");

                try {
                    d = this.scan.nextInt();

                    if (d != 0 && d != 1) {
                        throw new IllegalArgumentException("Erreur: Direction invalide! Vous devez choisir entre 0 et 1.");
                    }

                    ship.setDirection(d);

                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                    this.scan.nextLine(); 
                } catch (Exception e) {
                    System.out.println("Erreur: Vous devez entrer un nombre entier (0 ou 1).");
                    this.scan.nextLine(); 
                }
            }

            boolean validCoordinates = false;
            int x = 0, y = 0;

            while (!validCoordinates) {
                System.out.println("Choisissez les coordonnées pour le bateau " + ship + " (x, y)");

                try {
                    x = this.scan.nextInt();
                    y = this.scan.nextInt();

                    if (x < 0 || x >= 10 || y < 0 || y >= 10) {
                        throw new IllegalArgumentException("Les coordonnées doivent être entre 0 et 9.");
                    }

                    ship.setPosition(x, y);

                    if (game.isPlacementValid(ship) == 0) {
                        validCoordinates = true;
                    } else {
                        if (game.isPlacementValid(ship) == 1)
                            System.out.println("Coordonnées invalides ! Choisissez un autre coup.");
                        else
                            System.out.println("Vous avez déjà un bateau à ces coordonnées ! Choisissez un autre coup.");
                    }

                } catch (Exception e) {
                    System.out.println("Erreur: Les coordonnées doivent être des entiers entre 1 et 9. Essayez encore.");
                    this.scan.nextLine();
                }
            }

            game.placeShip(ship);
        }

        System.out.println("Votre grille initiale : ");
        System.out.println(game.getCurrentGrid());
    }
}


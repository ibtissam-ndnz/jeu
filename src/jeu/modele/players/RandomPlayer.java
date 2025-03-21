package jeu.modele.players;

import jeu.modele.logics.*;
import jeu.modele.ships.*;
import java.awt.Point;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.Random;

public class RandomPlayer extends AbstractPlayer {

    private Set<Point> attackedPositions;
    private Random random;

    public RandomPlayer() {
        super("Joueur aléatoire");
        this.attackedPositions = new HashSet<>();
        this.random = new Random();
    }

    @Override
    public void attack(BatailleNavale game) {
        Point p = chooseMove();

        while (attackedPositions.contains(p)) {
            p = chooseMove();
        }

        int status = game.fireShot(p.x, p.y, game.getOppositeGrid());

        if (status == 0) {
            System.out.println("Touché!");
            game.getOppositeGrid().getGrid()[p.x][p.y].setClicked(true);
        } else if (status == 1) {
            System.out.println("Touché-coulé!");
            game.getOppositeGrid().getGrid()[p.x][p.y].setClicked(true);
        }

        attackedPositions.add(p);
    }

    @Override
    public Point chooseMove() {
        int x = random.nextInt(10);
        int y = random.nextInt(10);
        return new Point(x, y);
    }

    @Override
    public void placeShips(BatailleNavale game) {
       	if (ships.isEmpty()) {
            initialiseShips();
        }

        for (Ship ship : ships) {
            boolean placed = false;
            while (!placed) {
                int x = random.nextInt(10);
                int y = random.nextInt(10);
                int direction = random.nextInt(2);
                ship.setPosition(x, y);

                ship.setDirection(direction);

                if (game.isPlacementValid(ship) == 0) {
                    game.placeShip(ship);
                    placed = true;
                }
            }
        }
    }
}


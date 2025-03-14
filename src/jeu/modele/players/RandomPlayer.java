package jeu.modele.players;

import jeu.modele.logics.*;
import jeu.modele.ships.*;
import java.awt.Point;
import java.util.HashSet;
import java.util.Set;
import java.util.Random;
import java.util.List;
import java.util.ArrayList;

public class RandomPlayer implements Player {

    private Set<Point> attackedPositions; 
    private Random random;

    public RandomPlayer() {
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
            if(!game.isOver())
		    	attack(game);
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
        List<Ship> ships = new ArrayList<>();
        ships.add(new Carrier(0, 0, 0)); 
        ships.add(new Battleship(0, 1, 0)); 
        ships.add(new Destroyer(0, 2, 0)); 
        ships.add(new Submarine(0, 3, 0)); 
        ships.add(new PatrolBoat(0, 4, 0));

        for (Ship ship : ships) {
            int x = random.nextInt(10);
            int y = random.nextInt(10);
            int direction = random.nextInt(2);  
            ship.setDirection(direction);
            ship.setPosition(x, y);

            while (game.isPlacementValid(ship) != 0) {
                x = random.nextInt(10);
                y = random.nextInt(10);
                ship.setPosition(x, y);
            }

            game.placeShip(ship);
        }
        System.out.println(game.getCurrentGrid());
    }

    @Override
    public String toString() {
        return "Joueur aléatoire n° " + this.hashCode(); 
    }
}


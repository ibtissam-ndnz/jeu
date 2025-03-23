package jeu.modele.players;

import jeu.modele.ships.*;
import java.awt.Point;
import java.util.List;
import java.util.ArrayList;
import jeu.modele.logics.BatailleNavale;

public abstract class AbstractPlayer implements Player {
    
    protected List<Ship> ships;  
    protected String name; 

    public AbstractPlayer(String name) {
        this.name = name;
        this.ships = new ArrayList<>(); 
    }

    @Override
    public List<Ship> getShips() {
        return ships;
    }

    @Override
    public void setShips(List<Ship> ships) {
        this.ships = ships;
    }

    @Override
    public String toString() {
        return this.name;
    }

    @Override
    public abstract void attack(BatailleNavale game);

    @Override
    public abstract Point chooseMove();

    @Override
    public abstract void placeShips(BatailleNavale game);
    
    public void initialiseShips() {
        ships.add(new Carrier(0, 0, 0));
        ships.add(new Battleship(0, 1, 0));
        ships.add(new Destroyer(0, 2, 0));
        ships.add(new Submarine(0, 3, 0));
        ships.add(new PatrolBoat(0, 4, 0));
    }
    
    public void handleAttackResult(int status, BatailleNavale game, Point p) {
        if (status == 0) {
            System.out.println("Touché!");
            game.getOppositeGrid().getGrid()[p.x][p.y].setClicked(true);
            if (!game.isOver()) {
                attack(game);
            }
        } 
        else if (status == 1) {
            System.out.println("Raté!");
            game.getOppositeGrid().getGrid()[p.x][p.y].setClicked(true);
        } 
        else if (status == 2) {
            System.out.println("Coulé!");
            game.getOppositeGrid().getGrid()[p.x][p.y].setClicked(true);
            if (!game.isOver()) {
                attack(game);
            }
        } 
        else {
            System.out.println("Déjà choisi!");
            attack(game); 
        }
    }

}


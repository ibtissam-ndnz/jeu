package jeu.modele.players;
import jeu.modele.logics.*;
import jeu.modele.ships.*;
import java.util.Scanner;
import java.awt.Point;
import java.util.List;

public interface Player{
    void attack(BatailleNavale game);
    void placeShips(BatailleNavale game);
    String toString();
    List<Ship> getShips();
    void setShips(List<Ship> ships);
    Point chooseMove();
}

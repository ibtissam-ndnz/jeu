package jeu.modele.players;
import jeu.modele.*;
import jeu.modele.ships.*;
import java.util.Scanner;
import java.awt.Point;

public interface Player{
    Point chooseMove(BatailleNavale game);
    String toString();
}

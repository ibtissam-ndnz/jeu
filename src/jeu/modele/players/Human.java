package jeu.modele.players;
import jeu.modele.*;
import jeu.modele.ships.*;
import java.util.Scanner;
import java.awt.Point;

public class Human implements Player{

    public String name;
    public Scanner scan;

    public Human(String name, Scanner scanner) {
        this.name = name;
        this.scan = scanner;
	}

    @Override

    public Point chooseMove(BatailleNavale game){
    	System.out.println("Choisissez un coup");
        int x = this.scan.nextInt();
        int y = this.scan.nextInt();
        
        
        while(!game.isValid(x,y)){
        	System.out.println("Choisissez un autre coup");
        	 x = this.scan.nextInt();
        	 y = this.scan.nextInt();
        }
        Point move = new Point(x,y);
	
        return move;
    }

    @Override

    public String toString(){
        return this.name;
    }
}

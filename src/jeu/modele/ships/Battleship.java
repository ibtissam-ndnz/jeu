package jeu.modele.ships;

public class Battleship extends Ship{
	public Battleship(int x, int y, int direction){
		super(4, direction, "BattleShip");
		setPosition(x,y);
	}

}

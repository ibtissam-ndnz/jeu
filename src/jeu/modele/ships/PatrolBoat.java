package jeu.modele.ships;


public class PatrolBoat extends Ship{
	public PatrolBoat(int x, int y, int direction){
		super(2, direction, "PatrolBoat");
		setPosition(x,y);
	}
	
}

package jeu.modele;

public class Grid{
	
	public static final int SIZE = 10;
	public Cell[][] grid;

	public Grid(){
		this.grid = new Cell[SIZE][SIZE];
		for(int i=0;i<SIZE;i++){
			for(int j=0;j<SIZE;j++){
				this.grid[i][j] = new Cell(true);
			}
		}
	}
	
	@Override
	public String toString(){
		String s = "";
		for(int i=0;i<SIZE;i++){
			for(int j=0;j<SIZE;j++){
				if(this.grid[i][j].isClicked()){
					s += " X ";
				}
				else{
					s += " . ";
				}
			}
			s += "\n";
		}
		return s;
	}
	
	/*public void placeShip(Ship ship){
		
	
	}*/

}

package jeu.modele.logics;

import java.util.Iterator;

public class MyIterator implements Iterator<Cell>{
	public Cell[][] grid;
	public int i = 0; 
	public int j = 0;

	public MyIterator(Cell[][] grid) {
		this.grid=grid;	
	}

	@Override
	public boolean hasNext() {
		return i < Grid.SIZE;
		
	}

	@Override
	public Cell next() {
		Cell cell = grid[i][j];
		j++;
		if (j >= Grid.SIZE ){
			j = 0;
			i++;
		}
		return cell;
	}

/*	@Override
	public void remove() {

	}
*/
}

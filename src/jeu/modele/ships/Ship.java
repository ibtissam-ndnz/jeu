package jeu.modele.ships;

import java.util.List;
import java.util.ArrayList;
import java.awt.Point;


public abstract class Ship{
    public int size;
    public boolean[][] pos;
    public boolean[] hit;
    public boolean horizontal;
    public int x;
    public int y;


    public Ship(int x, int y, int size, boolean horizontal){
        this.size = size;
        this.horizontal = horizontal;
		  this.pos = new boolean[10][10];
	     this.hit = new boolean[size]; 

        if (this.horizontal){
            for(int i = 0; i < this.size; i++){
                this.pos[x][y+i]=true;
            }
        }
        else{
            for(int j = 0; j < this.size; j++){
                this.pos[x+j][y]=true;
            }
        }
        
        for(int i = 0; i < this.size; i++){
            this.hit[i]=false;
        }
    }

    public boolean isHorizontal(){
        return this.horizontal;
    }


    //public boolean occupies
    public boolean shipIsHit(){
    	for(int i=0;i<this.size;i++){
    		if (!this.hit[i])
    			return false;
    	}
    	return true;
    }
    
    public List<Point> getPos(){
    	List<Point> ret = new ArrayList<>(); 
    	for(int i=0;i<10;i++){
			for(int j=0;j<10;j++){
				if (this.pos[i][j] == true){
					ret.add(new Point(i,j));
				}
			}
		}
	return ret;
    }

}

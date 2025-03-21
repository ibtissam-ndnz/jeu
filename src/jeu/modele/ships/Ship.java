package jeu.modele.ships;

import java.util.List;
import java.util.ArrayList;
import java.awt.Point;

public abstract class Ship {

	public String name;
    public int size; 
    public List<Point> pos;  
    public List<Point> hit;  
    public int direction;
    public int x; 
    public int y; 

    public Ship(int size, int direction, String name) {
        this.size = size;
        this.direction = direction;
        this.pos = new ArrayList<>();
        this.hit = new ArrayList<>();
        this.name = name;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
        this.pos.clear();
        
        if (this.direction == 0) { 
            for (int i = 0; i < this.size; i++) {
                if (this.x >= 0 && this.x < 10 && this.y + i >= 0 && this.y + i < 10) {
                    this.pos.add(new Point(x, y + i));
                }
            }
        } else { 
            for (int i = 0; i < this.size; i++) {
                if (this.x + i >= 0 && this.x + i < 10 && this.y >= 0 && this.y < 10) {
                    this.pos.add(new Point(x + i, y));
                }
            }
        }
    }

	public void setDirection(int d){
		this.direction = d;
	}
	
	public int getDirection(){
		return this.direction;
	}
	
	public int getSize(){
		return this.size;
	}

    public List<Point> getPos() {
        return pos;
    }

    public boolean isSunk() {
        return hit.size() == size;
    }

    public void registerHit(Point shot) {
        if (pos.contains(shot) && !hit.contains(shot)) {
            hit.add(shot);
        }
    }

    @Override
    public String toString() {
        return this.name+ " ---> taille " + this.size;
    }
}


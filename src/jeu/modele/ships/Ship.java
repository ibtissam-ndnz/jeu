package jeu.modele.ships;

import java.util.List;
import java.util.ArrayList;
import java.awt.Point;

public abstract class Ship {
    public int size; 
    public boolean[][] pos;
    public boolean[][] hit; 
    public int direction;
    public int x; 
    public int y; 

    public Ship(int size, int direction) {
        this.size = size;
        this.direction = direction;
        this.pos = new boolean[10][10]; 
        this.hit = new boolean[10][10]; 
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                hit[i][j] = false; 
            }
        }
        
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                pos[i][j] = false; 
            }
        }

        if (this.direction == 0) { 
            for (int i = 0; i < this.size; i++) {
                if (this.x >= 0 && this.x < 10 && this.y + i >= 0 && this.y + i < 10) {
                    this.pos[x][y + i] = true; 
                }
            }
        } else { 
            for (int j = 0; j < this.size; j++) {
                if (this.x + j >= 0 && this.x + j < 10 && this.y >= 0 && this.y < 10) {
                    this.pos[x + j][y] = true; 
                }
            }
        }
    }

    public List<Point> getPos() {
        List<Point> ret = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (this.pos[i][j]) {
                    ret.add(new Point(i, j));
                }
            }
        }
        return ret;
    }

    public int getSize() {
        return this.size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public int getX() {
        return this.x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return this.y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getDirection() {
        return this.direction;
    }

    public void setDirection(int direction) {
        this.direction = direction;
    }
}


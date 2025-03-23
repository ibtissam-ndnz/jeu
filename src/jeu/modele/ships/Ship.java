package jeu.modele.ships;

import jeu.modele.iterators.ShipIterator;
import java.util.List;
import java.util.ArrayList;
import java.awt.Point;

/**
 * Classe abstraite représente un navire dans le jeu.
 * Un navire a une taille, une position et une direction. Il peut être frappé et peut être coulé.
 * La position d'un navire est définie par un ensemble de points (x, y) qui représentent les cases qu'il occupe.
 */
public abstract class Ship {

    public String name;
    public int size; 
    public List<Point> pos;  
    public List<Point> hit;  
    public int direction;
    public int x; 
    public int y; 

    /**
     * Constructeur de la classe Ship.
     * Initialise un navire avec une taille, une direction et un nom.
     * 
     * @param size La taille du navire (nombre de cases qu'il occupe)
     * @param direction La direction du navire (0 pour vertical, 1 pour horizontal)
     * @param name Le nom du navire
     */
    public Ship(int size, int direction, String name) {
        this.size = size;
        this.direction = direction;
        this.pos = new ArrayList<>();
        this.hit = new ArrayList<>();
        this.name = name;
    }
    
    /**
     * Retourne la liste des positions occupées par le navire.
     * 
     * @return La liste des positions du navire
     */
    public List<Point> getPos() {
        return this.pos;
    }

    /**
     * Définit la position initiale du navire.
     * En fonction de la direction, le navire occupe une série de cases.
     * 
     * @param x La coordonnée x de la position de départ
     * @param y La coordonnée y de la position de départ
     */
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
        this.pos.clear();
        if (this.direction == 0) { 
            for (int i = 0; i < this.size; i++) {
                this.pos.add(new Point(x, y + i));
            }
        } 
        else { 
            for (int i = 0; i < this.size; i++) { 
                this.pos.add(new Point(x + i, y)); 
            }
        }
    }

	/**
     * Retourne la direction actuelle du navire.
     * 
     * @return La direction du navire (0 pour vertical, 1 pour horizontal)
     */
    public int getDirection(){
        return this.direction;
    }

    /**
     * Modifie la direction du navire.
     * 
     * @param d La nouvelle direction du navire (0 pour vertical, 1 pour horizontal)
     */
    public void setDirection(int d){
        this.direction = d;
    }

    /**
     * Retourne la taille du navire.
     * 
     * @return La taille du navire (nombre de cases qu'il occupe)
     */
    public int getSize(){
        return this.size;
    }
    
    /**
     * Modifie la taille du navire.
     * 
     * @param size La nouvelle taille du navire 
     */
    public void setSize(int size){
    	this.size = size;
    }


    /**
     * Vérifie si le navire est coulé.
     * Un navire est coulé lorsque toutes ses positions ont été touchées.
     * 
     * @return true si le navire est coulé, false sinon
     */
    public boolean isSunk() {
        return hit.size() == size;
    }

    /**
     * Enregistre un coup porté au navire.
     * Si la position du coup correspond à une des positions du navire et que cette position n'a pas déjà été touchée, 
     * le coup est enregistré.
     * 
     * @param shot La position du coup (un objet Point représentant les coordonnées)
     */
	public void registerHit(Point shot) {
		ShipIterator iterator = new ShipIterator(this.pos);
		while (iterator.hasNext()) {
		    Point p = iterator.next();
		    if (p.equals(shot)) {
		        if (!this.hit.contains(shot)) {
		            this.hit.add(shot);
		        }
		        break;
		    }
		}
	}


    /**
     * Retourne une chaîne de caractères représentant le navire.
     * La chaîne contient le nom et la taille du navire.
     * 
     * @return Une chaîne représentant le navire
     */
    @Override
    public String toString() {
        return this.name + " ---> taille " + this.size;
    }
}


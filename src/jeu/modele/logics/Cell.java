package jeu.modele.logics;

public class Cell {

    private boolean clicked; 
    private boolean hasShip;

    public Cell(boolean clicked, boolean hasShip) {
        this.clicked = clicked;
        this.hasShip = hasShip;
    }


    public boolean getClicked() {
        return this.clicked;
    }


    public void setClicked(boolean clicked) {
        this.clicked = clicked;
    }
    
    public boolean getHasShip() {
        return this.hasShip;
    }


    public void setHasShip(boolean hasShip) {
        this.hasShip = hasShip;
    }
}


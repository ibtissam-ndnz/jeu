package jeu.modele;

public class Cell {

    public boolean clicked; 

    public Cell(boolean clicked) {
        this.clicked = clicked;
    }


    public boolean isClicked() {
        return this.clicked;
    }


    public void setClicked(boolean clicked) {
        this.clicked = clicked;
    }
}


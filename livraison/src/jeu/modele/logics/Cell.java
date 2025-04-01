package jeu.modele.logics;

/**
 * La classe {@code Cell} représente une case dans la grille de jeu de la bataille navale.
 * Elle garde une trace de deux informations :
 * - Si la case a été touchée ou non.
 * - Si un bateau est présent sur cette case.
 * 
 * Cette classe permet de vérifier et de modifier l'état des cases dans la grille.
 * 
 */
public class Cell {

    private boolean clicked; // Indique si la case a été cliquée
    private boolean hasShip; // Indique si la case contient un bateau

    /**
     * Constructeur de la classe {@code Cell}.
     * Initialise une case avec son état de clic et la présence d'un bateau.
     * 
     * @param clicked État initial de la case : si elle a été cliquée (true) ou non (false).
     * @param hasShip État initial de la case : si elle contient un bateau (true) ou non (false).
     */
    public Cell(boolean clicked, boolean hasShip) {
        this.clicked = clicked;
        this.hasShip = hasShip;
    }

    /**
     * Retourne l'état de la case : si elle a été cliquée ou non.
     * 
     * @return {@code true} si la case a été cliquée, {@code false} sinon.
     */
    public boolean getClicked() {
        return this.clicked;
    }

    /**
     * Modifie l'état de la case, pour indiquer si elle a été cliquée ou non.
     * 
     * @param clicked Le nouvel état de la case : {@code true} si elle est cliquée, {@code false} sinon.
     */
    public void setClicked(boolean clicked) {
        this.clicked = clicked;
    }

    /**
     * Retourne l'état de la case : si elle contient un bateau ou non.
     * 
     * @return {@code true} si la case contient un bateau, {@code false} sinon.
     */
    public boolean getHasShip() {
        return this.hasShip;
    }

    /**
     * Modifie l'état de la case pour indiquer si elle contient un bateau ou non.
     * 
     * @param hasShip Le nouvel état de la case : {@code true} si elle contient un bateau, {@code false} sinon.
     */
    public void setHasShip(boolean hasShip) {
        this.hasShip = hasShip;
    }
}


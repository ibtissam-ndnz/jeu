package jeu.modele.logics;

import jeu.modele.ships.Ship;
import java.awt.Point;

/**
 * La classe {@code Grid} représente la grille de jeu de la bataille navale.
 * Elle contient un tableau de cases (Cell) et permet de gérer l'état de la grille,
 * l'affichage des tirs et la gestion des bateaux.
 * 
 */
public class Grid {
    
    public static final int SIZE = 10;
    public Cell[][] grid;

    /**
     * Constructeur de la grille. Initialise une grille vide (10x10) avec des cases sans bateau et non cliquées.
     */
    public Grid() {
        this.grid = new Cell[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                this.grid[i][j] = new Cell(false, false);
            }
        }
    }

    /**
     * Retourne la grille de jeu sous forme d'un tableau de cellules.
     * 
     * @return Le tableau de cellules représentant la grille.
     */
    public Cell[][] getGrid() {
        return this.grid;
    }

    /**
     * Affiche l'état de la grille des tirs (les cases cliquées, avec les résultats).
     * 
     * @return Une chaîne de caractères représentant la grille des tirs.
     */
    public String shotGridToString() {
        StringBuilder s = new StringBuilder("   A B C D E F G H I J \n");

        for (int i = 0; i < SIZE; i++) {
            s.append(i + 1).append(i < 9 ? "  " : " ");
            for (int j = 0; j < SIZE; j++) {
                s.append(getShotSymbol(i, j)).append(" ");
            }
            s.append("\n");
        }
        return s.toString();
    }

    /**
     * Affiche l'état de la grille avec les bateaux et les résultats des tirs.
     * 
     * @return Une chaîne de caractères représentant la grille de jeu.
     */
    @Override
    public String toString() {
        StringBuilder s = new StringBuilder("   A B C D E F G H I J \n");

        for (int i = 0; i < SIZE; i++) {
            s.append(i + 1).append(i < 9 ? "  " : " ");
            for (int j = 0; j < SIZE; j++) {
                s.append(getCellSymbol(i, j)).append(" ");
            }
            s.append("\n");
        }
        return s.toString();
    }

    /**
     * Retourne le symbole à afficher pour une case de la grille des tirs.
     * 
     * @param i La ligne de la case.
     * @param j La colonne de la case.
     * @return Le symbole représentant l'état de la case dans la grille des tirs.
     */
    private String getShotSymbol(int i, int j) {
        if (grid[i][j].getClicked()) {
            return grid[i][j].getHasShip() ? "X" : "O";
        }
        return ".";
    }

    /**
     * Retourne le symbole à afficher pour une case de la grille de jeu.
     * 
     * @param i La ligne de la case.
     * @param j La colonne de la case.
     * @return Le symbole représentant l'état de la case dans la grille de jeu.
     */
    private String getCellSymbol(int i, int j) {
        if (grid[i][j].getClicked() && grid[i][j].getHasShip()) {
            return "X";
        } else if (grid[i][j].getClicked() && !grid[i][j].getHasShip()) {
            return "!";
        } else if (grid[i][j].getHasShip()) {
            return "S";
        }
        return ".";
    }
}


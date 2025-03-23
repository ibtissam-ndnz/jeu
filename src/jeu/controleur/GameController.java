package jeu.controleur;

import jeu.vue.GameView;
import jeu.modele.logics.BatailleNavale;
import jeu.modele.players.*;
import jeu.modele.ships.Ship;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.util.Scanner;

public class GameController {
    private GameView v;
    private BatailleNavale g;
    private Human p1;
    private Player p2;
    private boolean comp;
    private Player currPl;
    private int index = 0;
    private int dir = 0;

    public GameController(GameView v) {
        this.v = v;
        initStart();
    }

    private void initStart() {
        v.getStartBtn().addActionListener(e -> {
            comp = v.isCompSelected();
            String nm1 = v.getName1();
            String nm2 = v.getName2();
            if (nm1.isEmpty()) {
                nm1 = "Joueur1";
            }
            p1 = new Human(nm1, new Scanner(System.in));
            p1.initialiseShips();
            if (comp) {
                p2 = new RandomPlayer();
            } else {
                if (nm2.isEmpty()) {
                    nm2 = "Joueur2";
                }
                p2 = new Human(nm2, new Scanner(System.in));
                ((Human)p2).initialiseShips();
            }
            g = new BatailleNavale(p1, p2);
            g.ajoutEcouteur(v);
            currPl = p1;
            g.setCurrentPlayer(currPl);
            v.showPlacementScreen();
            setPlaceMsg();
            initPlace();
        });
    }

    private void initPlace() {
        v.addPlaceListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JButton b = (JButton)e.getSource();
                CPos pos = findPlace(b);
                if (pos != null) {
                    placeShip(pos.x, pos.y);
                }
            }
        });
        v.getOrientBtn().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (dir == 0) {
                    dir = 1;
                    v.getOrientBtn().setText("Changer orientation (actuel: Vertical)");
                } else {
                    dir = 0;
                    v.getOrientBtn().setText("Changer orientation (actuel: Horizontal)");
                }
                setPlaceMsg();
            }
        });
    }

    private class CPos {
        int x, y;
        CPos(int xx, int yy) {
		x=xx; y=yy; 
	}
    }

    private CPos findPlace(JButton b) {
        JButton[][] arr = v.getPlaceG();
        for (int r = 0; r < 10; r++){
            for (int c = 0; c < 10; c++){
                if (arr[r][c] == b) {
                    return new CPos(r,c);
                }
            }
        }
        return null;
    }

    private void setPlaceMsg() {
        String nm = currPl.toString();
        String o;
        if (dir == 0) {
            o = "Horizontal";
        } else {
            o = "Vertical";
        }
        v.getPlaceMsg().setText(nm + ", placez vos bateaux. Orientation: " + o);
    }

    private void placeShip(int x, int y) {
        if (index >= currPl.getShips().size()) return;
        Ship s = currPl.getShips().get(index);
        s.setDirection(dir);
        s.setPosition(x, y);
        g.setCurrentPlayer(currPl);
        int val = g.isPlacementValid(s);
        if (val == 0) {
            g.placeShip(s);
            for (Point p : s.getPos()) {
                v.setPlaceColor(p.x, p.y, Color.BLACK);
            }
            index++;
            if (index >= currPl.getShips().size()) {
                if (!comp && currPl == p1) {
                    currPl = p2;
                    index = 0;
                    g.setCurrentPlayer(currPl);
                    resetPlace();
                    setPlaceMsg();
                } else {
                    if (comp && currPl == p1) {
                        g.setCurrentPlayer(p2);
                        p2.placeShips(g);
                    }
                    g.setCurrentPlayer(p1);
                    v.showGameScreen();
                    initGame();
                }
            } else {
                setPlaceMsg();
            }
        } else {
            v.getPlaceMsg().setText("Placement invalide. Réessayez.");
        }
    }

    private void resetPlace() {
        for (int r = 0; r < 10; r++){
            for (int c = 0; c < 10; c++){
                v.setPlaceColor(r, c, Color.WHITE);
            }
        }
    }

    private void initGame() {
        v.addRightListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!comp && g.getCurrentPlayer() != p1) return;
                if (comp && g.getCurrentPlayer() != p1) return;
                JButton b = (JButton)e.getSource();
                CPos pos = findRight(b);
                if (pos != null) {
                    humanAtk(pos.x, pos.y, p1, true);
                }
            }
        });
        if (!comp) {
            v.addLeftListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (g.getCurrentPlayer() == p1) return;
                    JButton b = (JButton)e.getSource();
                    CPos pos = findLeft(b);
                    if (pos != null) {
                        humanAtk(pos.x, pos.y, p2, false);
                    }
                }
            });
        }
        updEnable();
        v.getGameMsg().setText("C'est à " + g.getCurrentPlayer() + " de jouer.");
    }

    private CPos findRight(JButton b) {
        JButton[][] arr = v.getRightG();
        for (int r = 0; r < 10; r++){
            for (int c = 0; c < 10; c++){
                if (arr[r][c] == b) {
                    return new CPos(r,c);
                }
            }
        }
        return null;
    }

    private CPos findLeft(JButton b) {
        JButton[][] arr = v.getLeftG();
        for (int r = 0; r < 10; r++){
            for (int c = 0; c < 10; c++){
                if (arr[r][c] == b) {
                    return new CPos(r,c);
                }
            }
        }
        return null;
    }

    private void humanAtk(int x, int y, Player who, boolean rightSide) {
        if (!g.isHitValid(x, y)) {
            v.getGameMsg().setText("Déjà cliqué! Réessayez.");
            return;
        }
        int res = g.fireShot(x, y, g.getOppositeGrid());
        if (rightSide) {
            colorRight(x, y, res);
        } else {
            colorLeft(x, y, res);
        }
        if (isOver()) return;
        if (res == 1) {
            g.changePlayer();
            v.getGameMsg().setText("Raté! " + g.getCurrentPlayer() + " joue.");
            updEnable();
            if (comp && g.getCurrentPlayer() != p1) {
                compAtk();
            }
        } else {
            if (res == 2) {
                v.getGameMsg().setText("Coulé! " + who + " rejoue.");
            } else {
                v.getGameMsg().setText("Touché! " + who + " rejoue.");
            }
            updEnable();
        }
    }

    private void compAtk() {
        enLeft(false);
        enRight(false);
        Point mv;
        do {
            mv = p2.chooseMove();
        } while (!g.isHitValid(mv.x, mv.y));
        int r = g.fireShot(mv.x, mv.y, g.getOppositeGrid());
        colorLeft(mv.x, mv.y, r);
        if (isOver()) return;
        if (r == 1) {
            g.changePlayer();
            v.getGameMsg().setText("Ordi raté! " + g.getCurrentPlayer() + " joue.");
            updEnable();
        } else {
            if (r == 2) {
                v.getGameMsg().setText("Ordi coulé! Il rejoue.");
            } else {
                v.getGameMsg().setText("Ordi touché! Il rejoue.");
            }
            Timer t = new Timer(800, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    ((Timer)e.getSource()).stop();
                    compAtk();
                }
            });
            t.setRepeats(false);
            t.start();
        }
    }

    private void colorRight(int x, int y, int r) {
        if (r == 0 || r == 2) {
            v.setRightColor(x, y, Color.RED);
        } else if (r == 1) {
            v.setRightColor(x, y, Color.GREEN);
        }
    }

    private void colorLeft(int x, int y, int r) {
        if (r == 0 || r == 2) {
            v.setLeftColor(x, y, Color.RED);
        } else if (r == 1) {
            v.setLeftColor(x, y, Color.GREEN);
        }
    }

    private boolean isOver() {
        if (g.isOver()) {
            String w = g.getWinner().toString();
            v.getGameMsg().setText("La partie est terminée! Gagnant: " + w);
            disAll();
            return true;
        }
        return false;
    }

    private void updEnable() {
        if (g.isOver()) {
            disAll();
            return;
        }
        if (comp) {
            if (g.getCurrentPlayer() == p1) {
                enLeft(false);
                enRight(true);
            } else {
                enLeft(false);
                enRight(false);
            }
        } else {
            Player cur = g.getCurrentPlayer();
            if (cur == p1) {
                enLeft(false);
                enRight(true);
            } else {
                enLeft(true);
                enRight(false);
            }
        }
    }

    private void enLeft(boolean b) {
        JButton[][] arr = v.getLeftG();
        for (int r = 0; r < 10; r++){
            for (int c = 0; c < 10; c++){
                arr[r][c].setEnabled(b);
            }
        }
    }

    private void enRight(boolean b) {
        JButton[][] arr = v.getRightG();
        for (int r = 0; r < 10; r++){
            for (int c = 0; c < 10; c++){
                arr[r][c].setEnabled(b);
            }
        }
    }

    private void disAll() {
        enLeft(false);
        enRight(false);
    }
}


package jeu.vue;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;
import java.awt.event.ActionListener;
import jeu.util.EcouteurModele;
import jeu.modele.logics.BatailleNavale;

/**
 * La classe GameView représente la vue graphique du jeu de Bataille Navale. 
 * Elle est responsable de l'affichage des différentes étapes du jeu : 
 * l'écran de démarrage, l'écran de placement des navires, et l'écran de jeu.
 */
public class GameView extends JFrame implements EcouteurModele {

    private CardLayout cLay; 
    private JPanel mainP; 
    private JRadioButton compRad; 
    private JRadioButton humRad; 
    private JTextField name1Field; 
    private JTextField name2Field; 
    private JButton startBtn; 
    private JPanel placeP; 
    private JButton[][] placeG; 
    private JButton orientBtn; 
    private JLabel placeMsg;
    private JPanel gameP; 
    private JButton[][] leftG; 
    private JButton[][] rightG; 
    private JLabel gameMsg; 
    
    /**
     * Constructeur de la classe GameView.
     */
    public GameView() {
        setTitle("Bataille Navale"); 
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setLocationRelativeTo(null); 
        cLay = new CardLayout(); 
        mainP = new JPanel(cLay); 
        initStart(); 
        initPlace(); 
        initGame(); 
        add(mainP); 
    }

    /**
     * Initialise l'écran de démarrage du jeu.
     */
    private void initStart() {
        JPanel panel = new JPanel(new GridBagLayout()); 
        GridBagConstraints gbc = new GridBagConstraints(); 
        JLabel title = new JLabel("Bienvenue"); 
        title.setFont(new Font("Arial", Font.BOLD, 24)); 
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(title, gbc); 

        compRad = new JRadioButton("Vs Ordinateur");
        humRad = new JRadioButton("Vs Humain", true);
        ButtonGroup grp = new ButtonGroup(); 
        grp.add(compRad);
        grp.add(humRad);
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        panel.add(compRad, gbc); 
        gbc.gridx = 1;
        panel.add(humRad, gbc); 

        JLabel name1 = new JLabel("Nom1:");
        name1Field = new JTextField(8);
        gbc.gridy = 2;
        gbc.gridx = 0;
        panel.add(name1, gbc);
        gbc.gridx = 1;
        panel.add(name1Field, gbc);

        JLabel name2 = new JLabel("Nom2:");
        name2Field = new JTextField(8);
        gbc.gridy = 3;
        gbc.gridx = 0;
        panel.add(name2, gbc);
        gbc.gridx = 1;
        panel.add(name2Field, gbc);

        startBtn = new JButton("Début du placement des bateaux");
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        panel.add(startBtn, gbc);

        // Écouteurs pour cacher/afficher le champ de nom du joueur 2
        compRad.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                if (compRad.isSelected()) {
                    name2Field.setVisible(false); 
                    name2.setVisible(false);
                }
            }
        });
        humRad.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                if (humRad.isSelected()) {
                    name2Field.setVisible(true); 
                    name2.setVisible(true);
                }
            }
        });

        mainP.add(panel, "start");
    }

    /**
     * Initialise l'écran de placement des bateaux.
     */
    private void initPlace() {
        placeP = new JPanel(new BorderLayout()); 
        placeMsg = new JLabel("Placez bateaux. Orientation: Horizontal", SwingConstants.CENTER);
        placeMsg.setFont(new Font("Arial", Font.PLAIN, 16));
        placeP.add(placeMsg, BorderLayout.NORTH); 

        JPanel gridP = new JPanel(new GridLayout(11, 11)); 
        placeG = new JButton[10][10]; 
        for (int r = 0; r < 11; r++) {
            for (int c = 0; c < 11; c++) {
                if (r == 0 && c == 0) {
                    gridP.add(new JLabel("")); 
                } else if (r == 0) {
                    char letter = (char) ('A' + c - 1); 
                    gridP.add(new JLabel("" + letter));
                } else if (c == 0) {
                    gridP.add(new JLabel("" + r)); 
                } else {
                    JButton b = new JButton(); 
                    b.setPreferredSize(new Dimension(40, 40)); 
                    b.setBackground(Color.WHITE); 
                    placeG[r - 1][c - 1] = b;
                    gridP.add(b); 
                }
            }
        }
        placeP.add(gridP, BorderLayout.CENTER); 
        orientBtn = new JButton("Changer orientation (actuel: Horizontal)"); 
        placeP.add(orientBtn, BorderLayout.SOUTH); 
        mainP.add(placeP, "placement");
    }

    /**
     * Initialise l'écran principal du jeu.
     */
    private void initGame() {
        gameP = new JPanel(new BorderLayout()); 
        gameMsg = new JLabel("La partie commence !", SwingConstants.CENTER);
        gameMsg.setFont(new Font("Arial", Font.BOLD, 16));
        gameP.add(gameMsg, BorderLayout.NORTH); 

        JPanel gridsP = new JPanel(new GridLayout(1, 2)); 

        // Grille du joueur 1 (gauche)
        JPanel leftPan = new JPanel(new GridLayout(11, 11));
        leftG = new JButton[10][10]; 
        for (int r = 0; r < 11; r++) {
            for (int c = 0; c < 11; c++) {
                if (r == 0 && c == 0) {
                    leftPan.add(new JLabel("")); 
                } else if (r == 0) {
                    char letter = (char) ('A' + c - 1); 
                    leftPan.add(new JLabel("" + letter));
                } else if (c == 0) {
                    leftPan.add(new JLabel("" + r)); 
                } else {
                    JButton b = new JButton(); 
                    b.setPreferredSize(new Dimension(40, 40)); 
                    b.setBackground(Color.WHITE); 
                    leftG[r - 1][c - 1] = b;
                    leftPan.add(b); 
                }
            }
        }
        leftPan.setBorder(BorderFactory.createTitledBorder("Grille1")); 

        // Grille du joueur 2 (droite)
        JPanel rightPan = new JPanel(new GridLayout(11, 11)); 
        rightG = new JButton[10][10]; 
        for (int r = 0; r < 11; r++) {
            for (int c = 0; c < 11; c++) {
                if (r == 0 && c == 0) {
                    rightPan.add(new JLabel("")); 
                } else if (r == 0) {
                    char letter = (char) ('A' + c - 1);
                    rightPan.add(new JLabel("" + letter));
                } else if (c == 0) {
                    rightPan.add(new JLabel("" + r));
                } else {
                    JButton b = new JButton(); 
                    b.setPreferredSize(new Dimension(40, 40)); 
                    b.setBackground(Color.WHITE);
                    rightG[r - 1][c - 1] = b;
                    rightPan.add(b);
                }
            }
        }
        rightPan.setBorder(BorderFactory.createTitledBorder("Grille2")); 

        gridsP.add(leftPan);
        gridsP.add(rightPan);
        gameP.add(gridsP, BorderLayout.CENTER); 
        mainP.add(gameP, "game");
    }

    /**
     * Affiche l'écran de démarrage.
     */
    public void showStartScreen() {
        cLay.show(mainP, "start");
    }

    /**
     * Affiche l'écran de placement des bateaux.
     */
    public void showPlacementScreen() {
        cLay.show(mainP, "placement");
    }

    /**
     * Affiche l'écran de jeu.
     */
    public void showGameScreen() {
        cLay.show(mainP, "game");
    }

    /** @return le bouton de démarrage */
    public JButton getStartBtn() {
        return startBtn;
    }

    /** @return true si le mode ordinateur est sélectionné */
    public boolean isCompSelected() {
        return compRad.isSelected();
    }

    /** @return le nom du joueur 1 */
    public String getName1() {
        return name1Field.getText().trim();
    }

    /** @return le nom du joueur 2 */
    public String getName2() {
        return name2Field.getText().trim();
    }

    /** @return la grille de placement */
    public JButton[][] getPlaceG() {
        return placeG;
    }

    /** @return le bouton de changement d'orientation */
    public JButton getOrientBtn() {
        return orientBtn;
    }

    /** @return le label de message de placement */
    public JLabel getPlaceMsg() {
        return placeMsg;
    }

    /** @return la grille de gauche (joueur 1) */
    public JButton[][] getLeftG() {
        return leftG;
    }

    /** @return la grille de droite (joueur 2) */
    public JButton[][] getRightG() {
        return rightG;
    }

    /** @return le message de la partie */
    public JLabel getGameMsg() {
        return gameMsg;
    }

    /**
     * Ajoute un listener aux boutons de la grille de placement.
     * @param a l'action à écouter
     */
    public void addPlaceListener(ActionListener a) {
        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                placeG[r][c].addActionListener(a);
            }
        }
    }

    /**
     * Ajoute un listener aux boutons de la grille de droite.
     * @param a l'action à écouter
     */
    public void addRightListener(ActionListener a) {
        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                rightG[r][c].addActionListener(a);
            }
        }
    }

    /**
     * Ajoute un listener aux boutons de la grille de gauche.
     * @param a l'action à écouter
     */
    public void addLeftListener(ActionListener a) {
        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                leftG[r][c].addActionListener(a);
            }
        }
    }

    /**
     * Change la couleur d'un bouton dans la grille de placement.
     * @param x ligne
     * @param y colonne
     * @param col couleur à appliquer
     */
    public void setPlaceColor(int x, int y, Color col) {
        placeG[x][y].setBackground(col);
    }

    /**
     * Change la couleur d'un bouton dans la grille de gauche.
     * @param x ligne
     * @param y colonne
     * @param col couleur à appliquer
     */
    public void setLeftColor(int x, int y, Color col) {
        leftG[x][y].setBackground(col);
    }

    /**
     * Change la couleur d'un bouton dans la grille de droite.
     * @param x ligne
     * @param y colonne
     * @param col couleur à appliquer
     */
    public void setRightColor(int x, int y, Color col) {
        rightG[x][y].setBackground(col);
    }

    /**
     * Méthode appelée lorsque le modèle est mis à jour.
     * @param source le modèle mis à jour
     */
    @Override
    public void modeleMisAJour(Object source) {
        if (source instanceof BatailleNavale) {
            repaint(); 
        }
    }
}


package jeu.vue;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;
import java.awt.event.ActionListener;
import jeu.util.EcouteurModele;
import jeu.modele.logics.BatailleNavale;
/**
 * La classe GameView représente la vue graphique du jeu de Bataille Navale. Elle est responsable de l'affichage 
 * des différentes étapes du jeu : l'écran de démarrage, l'écran de placement des navires, et l'écran de jeu. 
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
     * Constructeur de la classe GameView
     */
    public GameView() {
        setTitle("Bataille Navale"); 
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setLocationRelativeTo(null); 
        cLay = new CardLayout(); // Initialisation du layout pour la gestion des vues
        mainP = new JPanel(cLay); // Initialisation du panel principal avec le layout CardLayout
        initStart(); // Initialisation de l'écran de démarrage
        initPlace(); // Initialisation de l'écran de placement des bateaux
        initGame(); // Initialisation de l'écran de jeu
        add(mainP); // Ajout du panel principal à la fenêtre
    }
    /**
     * Initialisation de l'écran de démarrage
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

        // Écouteurs pour masquer ou afficher le champ de nom 2
        compRad.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                if (compRad.isSelected()) {
                    name2Field.setVisible(false); // Cache le champ du joueur 2 si l'adversaire est l'ordinateur
                    name2.setVisible(false);
                }
            }
        });
        humRad.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                if (humRad.isSelected()) {
                    name2Field.setVisible(true); // Affiche le champ du joueur 2 si l'adversaire est un humain
                    name2.setVisible(true);
                }
            }
        });

        mainP.add(panel, "start");
    }

    // Initialisation de l'écran de placement des bateaux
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

    // Initialisation de l'écran de jeu
    private void initGame() {
        gameP = new JPanel(new BorderLayout()); 
        gameMsg = new JLabel("La partie commence !", SwingConstants.CENTER);
        gameMsg.setFont(new Font("Arial", Font.BOLD, 16));
        gameP.add(gameMsg, BorderLayout.NORTH); 
        JPanel gridsP = new JPanel(new GridLayout(1, 2)); 

        // Initialisation de la grille du joueur 1 (gauche)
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

        // Initialisation de la grille du joueur 2 (droite)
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
     * Méthodes pour naviguer entre les écrans (start, placement, game)
     */
    public void showStartScreen() {
        cLay.show(mainP, "start");
    }

    public void showPlacementScreen() {
        cLay.show(mainP, "placement");
    }

    public void showGameScreen() {
        cLay.show(mainP, "game");
    }
    /**
     * Méthodes pour accéder aux différents éléments de la vue
     */
    public JButton getStartBtn() {
        return startBtn;
    }

    public boolean isCompSelected() {
        return compRad.isSelected();
    }
    
    public String getName1() {
        return name1Field.getText().trim();
    }

    public String getName2() {
        return name2Field.getText().trim();
    }

    public JButton[][] getPlaceG() {
        return placeG;
    }

    public JButton getOrientBtn() {
        return orientBtn;
    }

    public JLabel getPlaceMsg() {
        return placeMsg;
    }

    public JButton[][] getLeftG() {
        return leftG;
    }

    public JButton[][] getRightG() {
        return rightG;
    }

    public JLabel getGameMsg() {
        return gameMsg;
    }
    /**
     * Méthodes pour ajouter des listeners aux boutons
     */
    public void addPlaceListener(ActionListener a) {
        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                placeG[r][c].addActionListener(a);
            }
        }
    }

    public void addRightListener(ActionListener a) {
        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                rightG[r][c].addActionListener(a);
            }
        }
    }

    public void addLeftListener(ActionListener a) {
        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                leftG[r][c].addActionListener(a);
            }
        }
    }
    /**
     * Méthodes pour changer la couleur des boutons dans les grilles
     */
    public void setPlaceColor(int x, int y, Color col) {
        placeG[x][y].setBackground(col);
    }

    public void setLeftColor(int x, int y, Color col) {
        leftG[x][y].setBackground(col);
    }

    public void setRightColor(int x, int y, Color col) {
        rightG[x][y].setBackground(col);
    }
    /**
     * Méthode appelée lors d'une mise à jour du modèle
     */
    @Override
    public void modeleMisAJour(Object source) {
        if (source instanceof BatailleNavale) {
            repaint(); // Redessine la vue
        }
    }
}


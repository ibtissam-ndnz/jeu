package jeu.vue;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;
import java.awt.event.ActionListener;
import jeu.util.EcouteurModele;
import jeu.modele.logics.BatailleNavale;

public class GameView extends JFrame implements EcouteurModele {
    
    // Déclarations des éléments de l'interface graphique
    private CardLayout cLay; // Layout pour la gestion des différentes vues de l'application
    private JPanel mainP; // Panel principal contenant toutes les vues
    private JRadioButton compRad; // Radio button pour sélectionner le mode contre l'ordinateur
    private JRadioButton humRad; // Radio button pour sélectionner le mode contre un humain
    private JTextField name1Field; // Champ de texte pour le nom du premier joueur
    private JTextField name2Field; // Champ de texte pour le nom du deuxième joueur
    private JButton startBtn; // Bouton pour démarrer la partie
    private JPanel placeP; // Panel pour la vue de placement des bateaux
    private JButton[][] placeG; // Grille des boutons pour le placement des bateaux
    private JButton orientBtn; // Bouton pour changer l'orientation des bateaux
    private JLabel placeMsg; // Message affiché dans la vue de placement des bateaux
    private JPanel gameP; // Panel pour la vue de la partie en cours
    private JButton[][] leftG; // Grille des boutons pour le joueur 1
    private JButton[][] rightG; // Grille des boutons pour le joueur 2
    private JLabel gameMsg; // Message affiché pendant le jeu
    
    // Constructeur de la vue
    public GameView() {
        setTitle("Bataille Navale"); // Titre de la fenêtre
        setSize(900, 700); // Taille de la fenêtre
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Action de fermeture de la fenêtre
        setLocationRelativeTo(null); // Centre la fenêtre à l'écran
        cLay = new CardLayout(); // Initialisation du layout pour la gestion des vues
        mainP = new JPanel(cLay); // Initialisation du panel principal avec le layout CardLayout
        initStart(); // Initialisation de l'écran de démarrage
        initPlace(); // Initialisation de l'écran de placement des bateaux
        initGame(); // Initialisation de l'écran de jeu
        add(mainP); // Ajoute le panel principal à la fenêtre
    }

    // Initialisation de l'écran de démarrage
    private void initStart() {
        JPanel panel = new JPanel(new GridBagLayout()); // Panel avec GridBagLayout pour organiser les éléments
        GridBagConstraints gbc = new GridBagConstraints(); // Contraintes de mise en page pour le GridBagLayout
        JLabel title = new JLabel("Bienvenue"); // Titre de l'écran
        title.setFont(new Font("Arial", Font.BOLD, 24)); // Style du titre
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(title, gbc); // Ajoute le titre au panel

        // Initialisation des boutons radio pour choisir l'adversaire
        compRad = new JRadioButton("Vs Ordinateur");
        humRad = new JRadioButton("Vs Humain", true);
        ButtonGroup grp = new ButtonGroup(); // Groupe de boutons pour n'en sélectionner qu'un seul à la fois
        grp.add(compRad);
        grp.add(humRad);
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        panel.add(compRad, gbc); // Ajoute le bouton radio pour l'ordinateur
        gbc.gridx = 1;
        panel.add(humRad, gbc); // Ajoute le bouton radio pour un autre humain

        // Initialisation des champs de texte pour les noms des joueurs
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

        // Bouton pour commencer la phase de placement des bateaux
        startBtn = new JButton("Début du placement des bateaux");
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        panel.add(startBtn, gbc);

        // Écouteurs pour masquer ou afficher le champ de nom 2 en fonction du mode de jeu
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

        // Ajout du panel de démarrage au CardLayout
        mainP.add(panel, "start");
    }

    // Initialisation de l'écran de placement des bateaux
    private void initPlace() {
        placeP = new JPanel(new BorderLayout()); // Panel avec BorderLayout pour organiser les éléments
        placeMsg = new JLabel("Placez bateaux. Orientation: Horizontal", SwingConstants.CENTER);
        placeMsg.setFont(new Font("Arial", Font.PLAIN, 16));
        placeP.add(placeMsg, BorderLayout.NORTH); // Ajoute le message en haut du panel
        JPanel gridP = new JPanel(new GridLayout(11, 11)); // Grille pour afficher les cases de placement
        placeG = new JButton[10][10]; // Grille de boutons pour le placement des bateaux
        for (int r = 0; r < 11; r++) {
            for (int c = 0; c < 11; c++) {
                if (r == 0 && c == 0) {
                    gridP.add(new JLabel("")); // Coin supérieur gauche de la grille (vide)
                } else if (r == 0) {
                    char letter = (char) ('A' + c - 1); // Lettres A-J pour les colonnes
                    gridP.add(new JLabel("" + letter));
                } else if (c == 0) {
                    gridP.add(new JLabel("" + r)); // Numéros 1-10 pour les lignes
                } else {
                    JButton b = new JButton(); // Crée un bouton pour chaque case
                    b.setPreferredSize(new Dimension(40, 40)); // Définit la taille des boutons
                    b.setBackground(Color.WHITE); // Couleur de fond blanche
                    placeG[r - 1][c - 1] = b;
                    gridP.add(b); // Ajoute le bouton à la grille
                }
            }
        }
        placeP.add(gridP, BorderLayout.CENTER); // Ajoute la grille au centre du panel
        orientBtn = new JButton("Changer orientation (actuel: Horizontal)"); // Bouton pour changer l'orientation du bateau
        placeP.add(orientBtn, BorderLayout.SOUTH); // Ajoute le bouton au bas du panel
        mainP.add(placeP, "placement"); // Ajoute l'écran de placement au CardLayout
    }

    // Initialisation de l'écran de jeu
    private void initGame() {
        gameP = new JPanel(new BorderLayout()); // Panel avec BorderLayout pour organiser les éléments
        gameMsg = new JLabel("La partie commence !", SwingConstants.CENTER);
        gameMsg.setFont(new Font("Arial", Font.BOLD, 16));
        gameP.add(gameMsg, BorderLayout.NORTH); // Ajoute le message en haut du panel
        JPanel gridsP = new JPanel(new GridLayout(1, 2)); // Panel contenant les deux grilles de jeu

        // Initialisation de la grille du joueur 1 (gauche)
        JPanel leftPan = new JPanel(new GridLayout(11, 11)); // Grille de 10x10
        leftG = new JButton[10][10]; // Grille de boutons pour le joueur 1
        for (int r = 0; r < 11; r++) {
            for (int c = 0; c < 11; c++) {
                if (r == 0 && c == 0) {
                    leftPan.add(new JLabel("")); // Coin supérieur gauche vide
                } else if (r == 0) {
                    char letter = (char) ('A' + c - 1); // Lettres A-J pour les colonnes
                    leftPan.add(new JLabel("" + letter));
                } else if (c == 0) {
                    leftPan.add(new JLabel("" + r)); // Numéros 1-10 pour les lignes
                } else {
                    JButton b = new JButton(); // Crée un bouton pour chaque case
                    b.setPreferredSize(new Dimension(40, 40)); // Définit la taille des boutons
                    b.setBackground(Color.WHITE); // Couleur de fond blanche
                    leftG[r - 1][c - 1] = b;
                    leftPan.add(b); // Ajoute le bouton à la grille
                }
            }
        }
        leftPan.setBorder(BorderFactory.createTitledBorder("Grille1")); // Ajoute une bordure avec le titre "Grille1"

        // Initialisation de la grille du joueur 2 (droite)
        JPanel rightPan = new JPanel(new GridLayout(11, 11)); // Grille de 10x10
        rightG = new JButton[10][10]; // Grille de boutons pour le joueur 2
        for (int r = 0; r < 11; r++) {
            for (int c = 0; c < 11; c++) {
                if (r == 0 && c == 0) {
                    rightPan.add(new JLabel("")); // Coin supérieur gauche vide
                } else if (r == 0) {
                    char letter = (char) ('A' + c - 1); // Lettres A-J pour les colonnes
                    rightPan.add(new JLabel("" + letter));
                } else if (c == 0) {
                    rightPan.add(new JLabel("" + r)); // Numéros 1-10 pour les lignes
                } else {
                    JButton b = new JButton(); // Crée un bouton pour chaque case
                    b.setPreferredSize(new Dimension(40, 40)); // Définit la taille des boutons
                    b.setBackground(Color.WHITE); // Couleur de fond blanche
                    rightG[r - 1][c - 1] = b;
                    rightPan.add(b); // Ajoute le bouton à la grille
                }
            }
        }
        rightPan.setBorder(BorderFactory.createTitledBorder("Grille2")); // Ajoute une bordure avec le titre "Grille2"

        // Ajoute les deux grilles dans le panel de jeu
        gridsP.add(leftPan);
        gridsP.add(rightPan);
        gameP.add(gridsP, BorderLayout.CENTER); // Ajoute les grilles au centre du panel
        mainP.add(gameP, "game"); // Ajoute l'écran de jeu au CardLayout
    }

    // Méthodes pour naviguer entre les écrans (start, placement, game)
    public void showStartScreen() {
        cLay.show(mainP, "start");
    }

    public void showPlacementScreen() {
        cLay.show(mainP, "placement");
    }

    public void showGameScreen() {
        cLay.show(mainP, "game");
    }

    // Méthodes pour accéder aux différents éléments de la vue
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

    // Méthodes pour ajouter des listeners aux boutons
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

    // Méthodes pour changer la couleur des boutons dans les grilles
    public void setPlaceColor(int x, int y, Color col) {
        placeG[x][y].setBackground(col);
    }

    public void setLeftColor(int x, int y, Color col) {
        leftG[x][y].setBackground(col);
    }

    public void setRightColor(int x, int y, Color col) {
        rightG[x][y].setBackground(col);
    }

    // Méthode appelée lorsqu'il y a une mise à jour du modèle
    @Override
    public void modeleMisAJour(Object source) {
        if (source instanceof BatailleNavale) {
            repaint(); // Redessine la vue
        }
    }
}


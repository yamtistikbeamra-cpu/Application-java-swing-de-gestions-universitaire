package com.mycompany.tp;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.WindowConstants;

/** Fenêtre d'accueil et tableau de bord de l'application. */
public class FenetrePrincipale extends JFrame {

    private final JLabel lblNbEtudiants = new JLabel("0", JLabel.CENTER);
    private final JLabel lblNbEnseignants = new JLabel("0", JLabel.CENTER);
    private final JLabel lblNbCours = new JLabel("0", JLabel.CENTER);
    private final JLabel lblDate = new JLabel();
    private final JLabel lblHeure = new JLabel();
    private final JLabel lblStatut = new JLabel("Application prête");

    private final DateTimeFormatter formatDate = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private final DateTimeFormatter formatHeure = DateTimeFormatter.ofPattern("HH:mm:ss");

    public FenetrePrincipale() {
        setTitle("Gestion universitaire");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        setResizable(false);
        getContentPane().setBackground(UI.FOND);
        setLayout(new BorderLayout(10, 10));

        construireMenu();
        construireInterface();
        actualiserStatistiques();
        actualiserDateHeure();

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                quitterApplication();
            }

            @Override
            public void windowActivated(java.awt.event.WindowEvent e) {
                // Les statistiques sont recalculées au retour depuis une fenêtre CRUD.
                actualiserStatistiques();
            }
        });

        Timer horloge = new Timer(1000, e -> actualiserDateHeure());
        horloge.start();
        Son.jouer();
    }

    private void construireMenu() {
        JMenuBar barre = new JMenuBar();

        JMenu menuFichier = new JMenu("Fichier");
        JMenuItem accueil = new JMenuItem("Accueil");
        JMenuItem quitter = new JMenuItem("Quitter");
        accueil.addActionListener(e -> afficherAccueil());
        quitter.addActionListener(e -> quitterApplication());
        menuFichier.add(accueil);
        menuFichier.addSeparator();
        menuFichier.add(quitter);

        JMenu menuGestion = new JMenu("Gestion");
        JMenuItem etudiants = new JMenuItem("Étudiants");
        JMenuItem enseignants = new JMenuItem("Enseignants");
        JMenuItem cours = new JMenuItem("Cours");
        etudiants.addActionListener(e -> ouvrirEtudiants());
        enseignants.addActionListener(e -> ouvrirEnseignants());
        cours.addActionListener(e -> ouvrirCours());
        menuGestion.add(etudiants);
        menuGestion.add(enseignants);
        menuGestion.add(cours);

        JMenu menuAffichage = new JMenu("Affichage");
        JMenuItem actualiser = new JMenuItem("Actualiser les statistiques");
        actualiser.addActionListener(e -> actualiserStatistiques());
        menuAffichage.add(actualiser);

        JMenu menuAide = new JMenu("Aide");
        JMenuItem aPropos = new JMenuItem("À propos");
        aPropos.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Application de gestion universitaire\nRéalisée avec Java Swing.",
                "À propos", JOptionPane.INFORMATION_MESSAGE));
        menuAide.add(aPropos);

        barre.add(menuFichier);
        barre.add(menuGestion);
        barre.add(menuAffichage);
        barre.add(menuAide);
        setJMenuBar(barre);
    }

    private void construireInterface() {
        // En-tête : nom de l'application, titre du tableau de bord et utilisateur.
        JPanel panelEntete = new JPanel(new BorderLayout());
        panelEntete.setBackground(Color.WHITE);
        panelEntete.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));

        JPanel panelLogo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelLogo.setOpaque(false);
        JLabel lblLogo = new JLabel("GESTION UNIVERSITAIRE");
        lblLogo.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblLogo.setForeground(UI.BLEU);
        panelLogo.add(lblLogo);

        JPanel panelTitre = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelTitre.setOpaque(false);
        JLabel lblTitre = new JLabel("TABLEAU DE BORD");
        lblTitre.setFont(new Font("SansSerif", Font.BOLD, 21));
        lblTitre.setForeground(UI.TEXTE);
        panelTitre.add(lblTitre);

        JPanel panelUtilisateur = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelUtilisateur.setOpaque(false);
        panelUtilisateur.add(new JLabel("Utilisateur : Administrateur"));

        panelEntete.add(panelLogo, BorderLayout.WEST);
        panelEntete.add(panelTitre, BorderLayout.CENTER);
        panelEntete.add(panelUtilisateur, BorderLayout.EAST);
        add(panelEntete, BorderLayout.NORTH);

        // Partie centrale : statistiques au centre et raccourcis à droite.
        JPanel panelCentre = new JPanel(new BorderLayout(15, 15));
        panelCentre.setOpaque(false);
        panelCentre.setBorder(BorderFactory.createEmptyBorder(25, 25, 20, 25));

        JPanel panelStatistiques = new JPanel(new GridLayout(1, 3, 15, 15));
        panelStatistiques.setOpaque(false);
        panelStatistiques.add(creerCarte("Étudiants", lblNbEtudiants));
        panelStatistiques.add(creerCarte("Enseignants", lblNbEnseignants));
        panelStatistiques.add(creerCarte("Cours", lblNbCours));

        JPanel panelActions = new JPanel(new GridLayout(4, 1, 10, 10));
        panelActions.setBorder(BorderFactory.createTitledBorder("Actions rapides"));
        panelActions.setBackground(UI.FOND);
        panelActions.setPreferredSize(new java.awt.Dimension(230, 0));

        javax.swing.JButton btnEtudiants = UI.bouton("Gérer les étudiants");
        javax.swing.JButton btnEnseignants = UI.bouton("Gérer les enseignants");
        javax.swing.JButton btnCours = UI.bouton("Gérer les cours");
        javax.swing.JButton btnQuitter = UI.bouton("Quitter");
        btnEtudiants.addActionListener(e -> ouvrirEtudiants());
        btnEnseignants.addActionListener(e -> ouvrirEnseignants());
        btnCours.addActionListener(e -> ouvrirCours());
        btnQuitter.addActionListener(e -> quitterApplication());
        panelActions.add(btnEtudiants);
        panelActions.add(btnEnseignants);
        panelActions.add(btnCours);
        panelActions.add(btnQuitter);

        panelCentre.add(panelStatistiques, BorderLayout.CENTER);
        panelCentre.add(panelActions, BorderLayout.EAST);
        add(panelCentre, BorderLayout.CENTER);

        // Barre d'informations en bas de la fenêtre.
        JPanel panelInformations = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 10));
        panelInformations.setBackground(Color.WHITE);
        panelInformations.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(215, 220, 228)));
        panelInformations.add(new JLabel("Utilisateur : Administrateur"));
        panelInformations.add(lblDate);
        panelInformations.add(lblHeure);
        lblStatut.setForeground(new Color(35, 125, 75));
        panelInformations.add(lblStatut);
        add(panelInformations, BorderLayout.SOUTH);
    }

    private JPanel creerCarte(String titre, JLabel nombre) {
        JPanel carte = new JPanel(new GridLayout(2, 1, 5, 5));
        carte.setBackground(Color.WHITE);
        carte.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 233)),
                BorderFactory.createEmptyBorder(25, 10, 25, 10)));
        nombre.setFont(new Font("SansSerif", Font.BOLD, 38));
        nombre.setForeground(UI.BLEU);
        JLabel lblTitre = new JLabel(titre, JLabel.CENTER);
        lblTitre.setFont(new Font("SansSerif", Font.PLAIN, 17));
        lblTitre.setForeground(UI.TEXTE);
        carte.add(nombre);
        carte.add(lblTitre);
        return carte;
    }

    public void actualiserStatistiques() {
        lblNbEtudiants.setText(String.valueOf(Donnees.etudiants.size()));
        lblNbEnseignants.setText(String.valueOf(Donnees.enseignants.size()));
        lblNbCours.setText(String.valueOf(Donnees.cours.size()));
    }

    private void actualiserDateHeure() {
        LocalDateTime maintenant = LocalDateTime.now();
        lblDate.setText("Date : " + maintenant.format(formatDate));
        lblHeure.setText("Heure : " + maintenant.format(formatHeure));
    }

    private void ouvrirEtudiants() {
        new FenetreEtudiants().setVisible(true);
    }

    private void ouvrirEnseignants() {
        new FenetreEnseignants().setVisible(true);
    }

    private void ouvrirCours() {
        new FenetreCours().setVisible(true);
    }

    private void afficherAccueil() {
        actualiserStatistiques();
        setState(JFrame.NORMAL);
        setVisible(true);
        toFront();
    }

    private void quitterApplication() {
        int choix = JOptionPane.showConfirmDialog(this,
                "Voulez-vous vraiment quitter l'application ?",
                "Confirmation", JOptionPane.YES_NO_OPTION);
        if (choix == JOptionPane.YES_OPTION) {
            dispose();
            System.exit(0);
        }
    }
}

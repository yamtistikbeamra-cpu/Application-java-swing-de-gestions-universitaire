package com.mycompany.tp;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;

/** Fenêtre de gestion des cours. */
public class FenetreCours extends JFrame {

    private final JTextField txtCodeCours = new JTextField();
    private final JTextField txtIntitule = new JTextField();
    private final JTextField txtVolumeHoraire = new JTextField();
    private final JTextField txtCredit = new JTextField();
    private final JComboBox<String> cbNiveau = new JComboBox<>(new String[]{
        "Licence 1", "Licence 2", "Licence 3", "Master 1", "Master 2"});
    private final JComboBox<Donnees.Enseignant> cbEnseignant = new JComboBox<>();

    private final DefaultTableModel modele = new DefaultTableModel(
            new Object[]{"Code", "Intitulé", "Volume horaire", "Crédit", "Niveau", "Enseignant"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable tableau = new JTable(modele);
    private int ligneSelectionnee = -1;

    public FenetreCours() {
        setTitle("Gestion des cours");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(UI.FOND);

        construireInterface();
        actualiserListeEnseignants();
        chargerTableau();
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowActivated(java.awt.event.WindowEvent e) {
                actualiserListeEnseignants();
                chargerTableau();
            }
        });
        Son.jouer();
    }

    private void construireInterface() {
        JPanel panelTitre = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelTitre.setBackground(UI.FOND);
        panelTitre.add(UI.titre("GESTION DES COURS"));
        add(panelTitre, BorderLayout.NORTH);

        JPanel panelFormulaire = new JPanel(new GridLayout(6, 2, 8, 8));
        panelFormulaire.setBackground(UI.FOND);
        panelFormulaire.setBorder(BorderFactory.createEmptyBorder(12, 12, 8, 12));
        panelFormulaire.add(new JLabel("Code cours :"));
        panelFormulaire.add(txtCodeCours);
        panelFormulaire.add(new JLabel("Intitulé :"));
        panelFormulaire.add(txtIntitule);
        panelFormulaire.add(new JLabel("Volume horaire :"));
        panelFormulaire.add(txtVolumeHoraire);
        panelFormulaire.add(new JLabel("Crédit :"));
        panelFormulaire.add(txtCredit);
        panelFormulaire.add(new JLabel("Niveau :"));
        panelFormulaire.add(cbNiveau);
        panelFormulaire.add(new JLabel("Enseignant responsable :"));
        panelFormulaire.add(cbEnseignant);

        JPanel panelBoutons = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 8));
        panelBoutons.setBackground(UI.FOND);
        javax.swing.JButton btnAjouter = UI.bouton("Ajouter");
        javax.swing.JButton btnModifier = UI.bouton("Modifier");
        javax.swing.JButton btnSupprimer = UI.bouton("Supprimer");
        javax.swing.JButton btnVider = UI.bouton("Vider");
        javax.swing.JButton btnFermer = UI.bouton("Fermer");
        btnAjouter.addActionListener(e -> ajouterCours());
        btnModifier.addActionListener(e -> modifierCours());
        btnSupprimer.addActionListener(e -> supprimerCours());
        btnVider.addActionListener(e -> viderChamps());
        btnFermer.addActionListener(e -> dispose());
        panelBoutons.add(btnAjouter);
        panelBoutons.add(btnModifier);
        panelBoutons.add(btnSupprimer);
        panelBoutons.add(btnVider);
        panelBoutons.add(btnFermer);

        JPanel panelGauche = new JPanel(new BorderLayout());
        panelGauche.setBackground(UI.FOND);
        panelGauche.add(panelFormulaire, BorderLayout.CENTER);
        panelGauche.add(panelBoutons, BorderLayout.SOUTH);
        panelGauche.setBorder(BorderFactory.createEmptyBorder(0, 5, 10, 5));
        panelGauche.setPreferredSize(new java.awt.Dimension(430, 0));
        add(panelGauche, BorderLayout.WEST);

        JPanel panelTableau = new JPanel(new BorderLayout(5, 5));
        panelTableau.setBackground(UI.FOND);
        panelTableau.setBorder(BorderFactory.createEmptyBorder(5, 5, 15, 15));
        JLabel lblListe = new JLabel("Liste des cours");
        lblListe.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 16));
        panelTableau.add(lblListe, BorderLayout.NORTH);
        UI.preparerTableau(tableau);
        tableau.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tableau.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tableau.getSelectedRow() >= 0) {
                afficherLigneSelectionnee();
            }
        });
        panelTableau.add(new JScrollPane(tableau), BorderLayout.CENTER);
        add(panelTableau, BorderLayout.CENTER);
    }

    /** Recharge le choix des enseignants à partir de la fenêtre Enseignants. */
    private void actualiserListeEnseignants() {
        Donnees.Enseignant selectionActuelle = (Donnees.Enseignant) cbEnseignant.getSelectedItem();
        String matriculeAConserver = selectionActuelle == null ? "" : selectionActuelle.matricule;

        DefaultComboBoxModel<Donnees.Enseignant> nouveauModele = new DefaultComboBoxModel<>();
        for (Donnees.Enseignant enseignant : Donnees.enseignants) {
            nouveauModele.addElement(enseignant);
        }
        cbEnseignant.setModel(nouveauModele);

        if (!matriculeAConserver.isEmpty()) {
            for (int i = 0; i < cbEnseignant.getItemCount(); i++) {
                if (cbEnseignant.getItemAt(i).matricule.equalsIgnoreCase(matriculeAConserver)) {
                    cbEnseignant.setSelectedIndex(i);
                    break;
                }
            }
        }
    }

    private void chargerTableau() {
        modele.setRowCount(0);
        for (Donnees.Cours cours : Donnees.cours) {
            ajouterLigne(cours);
        }
    }

    private void ajouterLigne(Donnees.Cours c) {
        modele.addRow(new Object[]{c.code, c.intitule, c.volumeHoraire, c.credit,
            c.niveau, c.matriculeEnseignant});
    }

    private void afficherLigneSelectionnee() {
        int ligneVue = tableau.getSelectedRow();
        if (ligneVue < 0) {
            return;
        }
        ligneSelectionnee = tableau.convertRowIndexToModel(ligneVue);
        txtCodeCours.setText(valeur(ligneSelectionnee, 0));
        txtIntitule.setText(valeur(ligneSelectionnee, 1));
        txtVolumeHoraire.setText(valeur(ligneSelectionnee, 2));
        txtCredit.setText(valeur(ligneSelectionnee, 3));
        cbNiveau.setSelectedItem(valeur(ligneSelectionnee, 4));
        selectionnerEnseignant(valeur(ligneSelectionnee, 5));
    }

    private void selectionnerEnseignant(String matricule) {
        for (int i = 0; i < cbEnseignant.getItemCount(); i++) {
            if (cbEnseignant.getItemAt(i).matricule.equalsIgnoreCase(matricule)) {
                cbEnseignant.setSelectedIndex(i);
                return;
            }
        }
    }

    private String valeur(int ligne, int colonne) {
        Object valeur = modele.getValueAt(ligne, colonne);
        return valeur == null ? "" : valeur.toString();
    }

    private Donnees.Cours lireFormulaire() throws NumberFormatException {
        int volume = Integer.parseInt(txtVolumeHoraire.getText().trim());
        int credit = Integer.parseInt(txtCredit.getText().trim());
        Donnees.Enseignant enseignant = (Donnees.Enseignant) cbEnseignant.getSelectedItem();
        if (enseignant == null) {
            throw new IllegalStateException("Veuillez d'abord enregistrer un enseignant.");
        }
        if (volume <= 0 || credit <= 0) {
            throw new NumberFormatException();
        }
        return new Donnees.Cours(txtCodeCours.getText().trim().toUpperCase(),
                txtIntitule.getText().trim(), volume, credit,
                cbNiveau.getSelectedItem().toString(), enseignant.matricule);
    }

    private boolean champsValides() {
        if (txtCodeCours.getText().trim().isEmpty() || txtIntitule.getText().trim().isEmpty()
                || txtVolumeHoraire.getText().trim().isEmpty() || txtCredit.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Le code, l'intitulé, le volume horaire et le crédit sont obligatoires.",
                    "Champs obligatoires", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (cbEnseignant.getItemCount() == 0) {
            JOptionPane.showMessageDialog(this,
                    "Aucun enseignant n'est enregistré. Ajoutez un enseignant avant de créer un cours.",
                    "Enseignant manquant", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        try {
            int volume = Integer.parseInt(txtVolumeHoraire.getText().trim());
            int credit = Integer.parseInt(txtCredit.getText().trim());
            if (volume <= 0 || credit <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Le volume horaire et le crédit doivent être des nombres entiers positifs.",
                    "Valeurs incorrectes", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private void ajouterCours() {
        if (!champsValides()) {
            return;
        }
        String code = txtCodeCours.getText().trim().toUpperCase();
        for (Donnees.Cours c : Donnees.cours) {
            if (c.code.equalsIgnoreCase(code)) {
                JOptionPane.showMessageDialog(this, "Ce code de cours existe déjà.",
                        "Doublon", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }
        Donnees.Cours cours = lireFormulaire();
        Donnees.cours.add(cours);
        ajouterLigne(cours);
        viderChamps();
        JOptionPane.showMessageDialog(this, "Cours ajouté avec succès.");
    }

    private void modifierCours() {
        if (ligneSelectionnee < 0 || ligneSelectionnee >= Donnees.cours.size()) {
            JOptionPane.showMessageDialog(this, "Sélectionnez d'abord un cours dans le tableau.",
                    "Aucune sélection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!champsValides()) {
            return;
        }
        String nouveauCode = txtCodeCours.getText().trim().toUpperCase();
        for (int i = 0; i < Donnees.cours.size(); i++) {
            if (i != ligneSelectionnee && Donnees.cours.get(i).code.equalsIgnoreCase(nouveauCode)) {
                JOptionPane.showMessageDialog(this, "Ce code est déjà utilisé par un autre cours.",
                        "Doublon", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }
        Donnees.Cours cours = lireFormulaire();
        Donnees.cours.set(ligneSelectionnee, cours);
        mettreAJourLigne(ligneSelectionnee, cours);
        viderChamps();
        JOptionPane.showMessageDialog(this, "Cours modifié avec succès.");
    }

    private void mettreAJourLigne(int ligne, Donnees.Cours c) {
        Object[] valeurs = {c.code, c.intitule, c.volumeHoraire, c.credit,
            c.niveau, c.matriculeEnseignant};
        for (int i = 0; i < valeurs.length; i++) {
            modele.setValueAt(valeurs[i], ligne, i);
        }
    }

    private void supprimerCours() {
        if (ligneSelectionnee < 0 || ligneSelectionnee >= Donnees.cours.size()) {
            JOptionPane.showMessageDialog(this, "Sélectionnez d'abord un cours dans le tableau.",
                    "Aucune sélection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int choix = JOptionPane.showConfirmDialog(this,
                "Voulez-vous vraiment supprimer ce cours ?", "Confirmation",
                JOptionPane.YES_NO_OPTION);
        if (choix == JOptionPane.YES_OPTION) {
            Donnees.cours.remove(ligneSelectionnee);
            modele.removeRow(ligneSelectionnee);
            viderChamps();
            JOptionPane.showMessageDialog(this, "Cours supprimé avec succès.");
        }
    }

    private void viderChamps() {
        txtCodeCours.setText("");
        txtIntitule.setText("");
        txtVolumeHoraire.setText("");
        txtCredit.setText("");
        cbNiveau.setSelectedIndex(0);
        if (cbEnseignant.getItemCount() > 0) {
            cbEnseignant.setSelectedIndex(0);
        }
        tableau.clearSelection();
        ligneSelectionnee = -1;
        txtCodeCours.requestFocusInWindow();
    }
}

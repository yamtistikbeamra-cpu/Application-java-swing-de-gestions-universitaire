package com.mycompany.tp;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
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

/** Fenêtre de gestion des enseignants. */
public class FenetreEnseignants extends JFrame {

    private final JTextField txtMatricule = new JTextField();
    private final JTextField txtNom = new JTextField();
    private final JTextField txtPrenom = new JTextField();
    private final JComboBox<String> cbSexe = new JComboBox<>(new String[]{"Masculin", "Féminin"});
    private final JTextField txtSpecialite = new JTextField();
    private final JComboBox<String> cbGrade = new JComboBox<>(new String[]{
        "Assistant", "Maître-assistant", "Maître de conférences", "Professeur"});
    private final JTextField txtTelephone = new JTextField();

    private final DefaultTableModel modele = new DefaultTableModel(
            new Object[]{"Matricule", "Nom", "Prénom", "Sexe", "Spécialité", "Grade", "Téléphone"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable tableau = new JTable(modele);
    private int ligneSelectionnee = -1;

    public FenetreEnseignants() {
        setTitle("Gestion des enseignants");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(UI.FOND);

        construireInterface();
        chargerTableau();
        Son.jouer();
    }

    private void construireInterface() {
        JPanel panelTitre = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelTitre.setBackground(UI.FOND);
        panelTitre.add(UI.titre("GESTION DES ENSEIGNANTS"));
        add(panelTitre, BorderLayout.NORTH);

        JPanel panelFormulaire = new JPanel(new GridLayout(7, 2, 8, 8));
        panelFormulaire.setBackground(UI.FOND);
        panelFormulaire.setBorder(BorderFactory.createEmptyBorder(12, 12, 8, 12));
        panelFormulaire.add(new JLabel("Matricule :"));
        panelFormulaire.add(txtMatricule);
        panelFormulaire.add(new JLabel("Nom :"));
        panelFormulaire.add(txtNom);
        panelFormulaire.add(new JLabel("Prénom :"));
        panelFormulaire.add(txtPrenom);
        panelFormulaire.add(new JLabel("Sexe :"));
        panelFormulaire.add(cbSexe);
        panelFormulaire.add(new JLabel("Spécialité :"));
        panelFormulaire.add(txtSpecialite);
        panelFormulaire.add(new JLabel("Grade :"));
        panelFormulaire.add(cbGrade);
        panelFormulaire.add(new JLabel("Téléphone :"));
        panelFormulaire.add(txtTelephone);

        JPanel panelBoutons = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 8));
        panelBoutons.setBackground(UI.FOND);
        javax.swing.JButton btnAjouter = UI.bouton("Ajouter");
        javax.swing.JButton btnModifier = UI.bouton("Modifier");
        javax.swing.JButton btnSupprimer = UI.bouton("Supprimer");
        javax.swing.JButton btnVider = UI.bouton("Vider");
        javax.swing.JButton btnFermer = UI.bouton("Fermer");
        btnAjouter.addActionListener(e -> ajouterEnseignant());
        btnModifier.addActionListener(e -> modifierEnseignant());
        btnSupprimer.addActionListener(e -> supprimerEnseignant());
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
        JLabel lblListe = new JLabel("Liste des enseignants");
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

    private void chargerTableau() {
        modele.setRowCount(0);
        for (Donnees.Enseignant enseignant : Donnees.enseignants) {
            ajouterLigne(enseignant);
        }
    }

    private void ajouterLigne(Donnees.Enseignant e) {
        modele.addRow(new Object[]{e.matricule, e.nom, e.prenom, e.sexe,
            e.specialite, e.grade, e.telephone});
    }

    private void afficherLigneSelectionnee() {
        int ligneVue = tableau.getSelectedRow();
        if (ligneVue < 0) {
            return;
        }
        ligneSelectionnee = tableau.convertRowIndexToModel(ligneVue);
        txtMatricule.setText(valeur(ligneSelectionnee, 0));
        txtNom.setText(valeur(ligneSelectionnee, 1));
        txtPrenom.setText(valeur(ligneSelectionnee, 2));
        cbSexe.setSelectedItem(valeur(ligneSelectionnee, 3));
        txtSpecialite.setText(valeur(ligneSelectionnee, 4));
        cbGrade.setSelectedItem(valeur(ligneSelectionnee, 5));
        txtTelephone.setText(valeur(ligneSelectionnee, 6));
    }

    private String valeur(int ligne, int colonne) {
        Object valeur = modele.getValueAt(ligne, colonne);
        return valeur == null ? "" : valeur.toString();
    }

    private boolean champsObligatoiresValides() {
        if (txtMatricule.getText().trim().isEmpty()
                || txtNom.getText().trim().isEmpty()
                || txtPrenom.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Le matricule, le nom et le prénom sont obligatoires.",
                    "Champs obligatoires", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private void ajouterEnseignant() {
        if (!champsObligatoiresValides()) {
            return;
        }
        String matricule = txtMatricule.getText().trim().toUpperCase();
        for (Donnees.Enseignant e : Donnees.enseignants) {
            if (e.matricule.equalsIgnoreCase(matricule)) {
                JOptionPane.showMessageDialog(this, "Ce matricule existe déjà.",
                        "Doublon", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        Donnees.Enseignant enseignant = lireFormulaire();
        enseignant.matricule = matricule;
        Donnees.enseignants.add(enseignant);
        ajouterLigne(enseignant);
        viderChamps();
        JOptionPane.showMessageDialog(this, "Enseignant ajouté avec succès.");
    }

    private void modifierEnseignant() {
        if (ligneSelectionnee < 0 || ligneSelectionnee >= Donnees.enseignants.size()) {
            JOptionPane.showMessageDialog(this, "Sélectionnez d'abord un enseignant dans le tableau.",
                    "Aucune sélection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!champsObligatoiresValides()) {
            return;
        }

        String nouveauMatricule = txtMatricule.getText().trim().toUpperCase();
        for (int i = 0; i < Donnees.enseignants.size(); i++) {
            if (i != ligneSelectionnee
                    && Donnees.enseignants.get(i).matricule.equalsIgnoreCase(nouveauMatricule)) {
                JOptionPane.showMessageDialog(this, "Ce matricule est déjà utilisé par un autre enseignant.",
                        "Doublon", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        // Si le matricule change, on met aussi à jour les cours liés à cet enseignant.
        String ancienMatricule = Donnees.enseignants.get(ligneSelectionnee).matricule;
        Donnees.Enseignant enseignant = lireFormulaire();
        enseignant.matricule = nouveauMatricule;

        for (Donnees.Cours cours : Donnees.cours) {
            if (cours.matriculeEnseignant.equalsIgnoreCase(ancienMatricule)) {
                cours.matriculeEnseignant = nouveauMatricule;
            }
        }

        Donnees.enseignants.set(ligneSelectionnee, enseignant);
        mettreAJourLigne(ligneSelectionnee, enseignant);
        viderChamps();
        JOptionPane.showMessageDialog(this, "Enseignant modifié avec succès.");
    }

    private void mettreAJourLigne(int ligne, Donnees.Enseignant e) {
        Object[] valeurs = {e.matricule, e.nom, e.prenom, e.sexe,
            e.specialite, e.grade, e.telephone};
        for (int i = 0; i < valeurs.length; i++) {
            modele.setValueAt(valeurs[i], ligne, i);
        }
    }

    private void supprimerEnseignant() {
        if (ligneSelectionnee < 0 || ligneSelectionnee >= Donnees.enseignants.size()) {
            JOptionPane.showMessageDialog(this, "Sélectionnez d'abord un enseignant dans le tableau.",
                    "Aucune sélection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String matricule = Donnees.enseignants.get(ligneSelectionnee).matricule;
        for (Donnees.Cours cours : Donnees.cours) {
            if (cours.matriculeEnseignant.equalsIgnoreCase(matricule)) {
                JOptionPane.showMessageDialog(this,
                        "Cet enseignant est déjà responsable d'un ou plusieurs cours.\n"
                        + "Modifiez d'abord ces cours avant de le supprimer.",
                        "Suppression impossible", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        int choix = JOptionPane.showConfirmDialog(this,
                "Voulez-vous vraiment supprimer cet enseignant ?", "Confirmation",
                JOptionPane.YES_NO_OPTION);
        if (choix == JOptionPane.YES_OPTION) {
            Donnees.enseignants.remove(ligneSelectionnee);
            modele.removeRow(ligneSelectionnee);
            viderChamps();
            JOptionPane.showMessageDialog(this, "Enseignant supprimé avec succès.");
        }
    }

    private Donnees.Enseignant lireFormulaire() {
        return new Donnees.Enseignant(
                txtMatricule.getText().trim(),
                txtNom.getText().trim(),
                txtPrenom.getText().trim(),
                cbSexe.getSelectedItem().toString(),
                txtSpecialite.getText().trim(),
                cbGrade.getSelectedItem().toString(),
                txtTelephone.getText().trim());
    }

    private void viderChamps() {
        txtMatricule.setText("");
        txtNom.setText("");
        txtPrenom.setText("");
        cbSexe.setSelectedIndex(0);
        txtSpecialite.setText("");
        cbGrade.setSelectedIndex(0);
        txtTelephone.setText("");
        tableau.clearSelection();
        ligneSelectionnee = -1;
        txtMatricule.requestFocusInWindow();
    }
}

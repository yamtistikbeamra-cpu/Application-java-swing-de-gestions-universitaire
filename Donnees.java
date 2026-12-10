package com.mycompany.tp;

import java.util.ArrayList;
import java.util.List;

/**
 * Données partagées entre les différentes fenêtres.
 * Les données de démonstration sont chargées au démarrage de l'application.
 */
final class Donnees {

    static final List<Etudiant> etudiants = new ArrayList<>();
    static final List<Enseignant> enseignants = new ArrayList<>();
    static final List<Cours> cours = new ArrayList<>();

    static {
        initialiserEtudiants();
        initialiserEnseignants();
        initialiserCours();
    }

    private Donnees() {
        // Cette classe ne doit pas être instanciée.
    }

    /** Charge exactement 120 étudiants pour les données de démonstration. */
    private static void initialiserEtudiants() {
        // Deux exemples repris du sujet.
        etudiants.add(new Etudiant("ET001", "Ali", "Moussa", "Masculin",
                "12/05/2002", "60000001", "Sarh"));
        etudiants.add(new Etudiant("ET002", "Amina", "Hassan", "Féminin",
                "20/08/2001", "60000002", "Moundou"));

        String[] prenomsMasculins = {
            "Mahamat", "Abakar", "Youssouf", "Moussa", "Brahim", "Oumar",
            "Haroun", "Saleh", "Adam", "Ismael", "Djim", "Hassan",
            "Ngaro", "Abdel", "Tahir", "Zakaria", "Hamid", "Modou",
            "Abdelkerim", "Moustapha"
        };
        String[] nomsMasculins = {
            "Djerassem", "Ousman", "Ngaro", "Khatab", "Djouma", "Dillah",
            "Abakar", "Saleh", "Hissein", "Adoum", "Goni", "Bichara",
            "Malloum", "Hamit", "Tchoua", "Kodo", "Dinar", "Mbaïro",
            "Ngarambé", "Djimet", "Kemdong", "Tandjilé", "Mbang", "Koulbou",
            "Ndolon", "Békoutou", "Djasnabaye", "Mouandilmadji", "Ngaro-Bata", "Djibrine"
        };
        String[] prenomsFeminins = {
            "Fatima", "Mariam", "Khadidja", "Hawa", "Zara", "Maimouna",
            "Achta", "Hadja", "Aïcha", "Ramatou", "Djamila", "Fadimatou",
            "Moussou", "Bintou", "Halima", "Noura", "Kadidja", "Déné",
            "Abir", "Amina"
        };
        String[] nomsFeminins = {
            "Mahamat", "Djerassem", "Ousman", "Ngaro", "Youssouf", "Khatab",
            "Djouma", "Dillah", "Abakar", "Saleh", "Hissein", "Adoum",
            "Goni", "Bichara", "Brahim", "Malloum", "Hamit", "Tchoua",
            "Kodo", "Dinar", "Mbaïro", "Ngarambé", "Djimet", "Kemdong",
            "Tandjilé", "Mbang", "Koulbou", "Ndolon", "Békoutou", "Djasnabaye"
        };
        String[] villes = {
            "N'Djamena", "Sarh", "Moundou", "Abéché", "Kélo", "Pala",
            "Mongo", "Doba", "Bongor", "Ati", "Am-Timan", "Massakory"
        };

        // On ajoute 59 étudiants masculins et 59 étudiantes : avec les deux
        // premiers exemples, le tableau contient exactement 120 étudiants.
        for (int i = 0; i < 59; i++) {
            int numero = i + 3;
            String prenom = prenomsMasculins[i % prenomsMasculins.length];
            String nom = nomsMasculins[(i * 7) % nomsMasculins.length];
            etudiants.add(new Etudiant(
                    String.format("ET%03d", numero), nom, prenom, "Masculin",
                    dateNaissance(i), String.format("%08d", 60000000 + numero),
                    villes[i % villes.length]));
        }

        for (int i = 0; i < 59; i++) {
            int numero = i + 62;
            String prenom = prenomsFeminins[i % prenomsFeminins.length];
            String nom = nomsFeminins[(i * 7) % nomsFeminins.length];
            etudiants.add(new Etudiant(
                    String.format("ET%03d", numero), nom, prenom, "Féminin",
                    dateNaissance(i + 59), String.format("%08d", 60000000 + numero),
                    villes[(i + 3) % villes.length]));
        }
    }

    private static String dateNaissance(int index) {
        int jour = (index % 27) + 1;
        int mois = (index % 12) + 1;
        int annee = 2001 + (index % 6);
        return String.format("%02d/%02d/%04d", jour, mois, annee);
    }

    /** Charge exactement 15 enseignants. */
    private static void initialiserEnseignants() {
        enseignants.add(new Enseignant("ENS001", "Adam", "Mahamat", "Masculin",
                "Informatique", "Assistant", "61000001"));
        enseignants.add(new Enseignant("ENS002", "Fatima", "Ali", "Féminin",
                "Mathématiques", "Professeur", "61000002"));

        String[][] autresEnseignants = {
            {"ENS003", "Abakar", "Djim", "Masculin", "Réseaux informatiques", "Assistant", "61000003"},
            {"ENS004", "Aïcha", "Mahamat", "Féminin", "Développement logiciel", "Maître-assistant", "61000004"},
            {"ENS005", "Youssouf", "Saleh", "Masculin", "Cybersécurité", "Maître de conférences", "61000005"},
            {"ENS006", "Mariam", "Hassan", "Féminin", "Comptabilité", "Assistant", "61000006"},
            {"ENS007", "Brahim", "Ousman", "Masculin", "Économie", "Maître-assistant", "61000007"},
            {"ENS008", "Hawa", "Djerassem", "Féminin", "Droit", "Professeur", "61000008"},
            {"ENS009", "Oumar", "Khatab", "Masculin", "Physique", "Assistant", "61000009"},
            {"ENS010", "Zara", "Adoum", "Féminin", "Chimie", "Maître-assistant", "61000010"},
            {"ENS011", "Haroun", "Ngaro", "Masculin", "Mathématiques appliquées", "Maître de conférences", "61000011"},
            {"ENS012", "Ramatou", "Malloum", "Féminin", "Gestion", "Assistant", "61000012"},
            {"ENS013", "Ismael", "Goni", "Masculin", "Anglais", "Assistant", "61000013"},
            {"ENS014", "Khadidja", "Bichara", "Féminin", "Biologie", "Maître-assistant", "61000014"},
            {"ENS015", "Adam", "Dillah", "Masculin", "Statistiques", "Professeur", "61000015"}
        };

        for (String[] e : autresEnseignants) {
            enseignants.add(new Enseignant(e[0], e[1], e[2], e[3], e[4], e[5], e[6]));
        }
    }

    /** Charge exactement 25 cours et associe chacun à un enseignant existant. */
    private static void initialiserCours() {
        cours.add(new Cours("INF101", "Algorithmique", 40, 4,
                "Licence 1", "ENS001"));
        cours.add(new Cours("INF202", "Base de données", 30, 3,
                "Licence 2", "ENS002"));

        String[][] autresCours = {
            {"INF103", "Architecture des ordinateurs", "36", "4", "Licence 1", "ENS003"},
            {"INF104", "Programmation Java", "45", "5", "Licence 2", "ENS004"},
            {"INF105", "Systèmes d'exploitation", "40", "4", "Licence 2", "ENS003"},
            {"INF106", "Réseaux informatiques", "36", "4", "Licence 2", "ENS003"},
            {"INF107", "Développement web", "45", "5", "Licence 3", "ENS004"},
            {"INF108", "Génie logiciel", "30", "3", "Licence 3", "ENS005"},
            {"INF109", "Cybersécurité", "30", "3", "Master 1", "ENS005"},
            {"INF110", "Algorithmique avancée", "40", "4", "Licence 3", "ENS001"},
            {"INF111", "Analyse et conception", "30", "3", "Licence 3", "ENS004"},
            {"MAT101", "Analyse mathématique", "45", "5", "Licence 1", "ENS002"},
            {"MAT201", "Probabilités", "30", "3", "Licence 2", "ENS011"},
            {"MAT301", "Statistiques", "30", "3", "Licence 3", "ENS015"},
            {"ECO101", "Introduction à l'économie", "30", "3", "Licence 1", "ENS007"},
            {"GES101", "Comptabilité générale", "40", "4", "Licence 1", "ENS006"},
            {"GES201", "Management", "30", "3", "Licence 2", "ENS012"},
            {"DRO101", "Introduction au droit", "30", "3", "Licence 1", "ENS008"},
            {"PHY101", "Physique générale", "36", "4", "Licence 1", "ENS009"},
            {"CHI101", "Chimie générale", "36", "4", "Licence 1", "ENS010"},
            {"BIO101", "Biologie générale", "36", "4", "Licence 1", "ENS014"},
            {"ANG101", "Anglais technique", "24", "2", "Licence 2", "ENS013"},
            {"INF301", "Intelligence artificielle", "40", "4", "Master 1", "ENS005"},
            {"INF302", "Bases de données avancées", "30", "3", "Master 1", "ENS001"},
            {"INF303", "Projet tutoré", "50", "5", "Master 2", "ENS004"}
        };

        for (String[] c : autresCours) {
            cours.add(new Cours(c[0], c[1], Integer.parseInt(c[2]),
                    Integer.parseInt(c[3]), c[4], c[5]));
        }
    }

    static Enseignant trouverEnseignant(String matricule) {
        for (Enseignant enseignant : enseignants) {
            if (enseignant.matricule.equalsIgnoreCase(matricule)) {
                return enseignant;
            }
        }
        return null;
    }

    static class Etudiant {
        String matricule;
        String nom;
        String prenom;
        String sexe;
        String dateNaissance;
        String telephone;
        String adresse;

        Etudiant(String matricule, String nom, String prenom, String sexe,
                 String dateNaissance, String telephone, String adresse) {
            this.matricule = matricule;
            this.nom = nom;
            this.prenom = prenom;
            this.sexe = sexe;
            this.dateNaissance = dateNaissance;
            this.telephone = telephone;
            this.adresse = adresse;
        }
    }

    static class Enseignant {
        String matricule;
        String nom;
        String prenom;
        String sexe;
        String specialite;
        String grade;
        String telephone;

        Enseignant(String matricule, String nom, String prenom, String sexe,
                   String specialite, String grade, String telephone) {
            this.matricule = matricule;
            this.nom = nom;
            this.prenom = prenom;
            this.sexe = sexe;
            this.specialite = specialite;
            this.grade = grade;
            this.telephone = telephone;
        }

        @Override
        public String toString() {
            return matricule + " - " + nom + " " + prenom;
        }
    }

    static class Cours {
        String code;
        String intitule;
        int volumeHoraire;
        int credit;
        String niveau;
        String matriculeEnseignant;

        Cours(String code, String intitule, int volumeHoraire, int credit,
              String niveau, String matriculeEnseignant) {
            this.code = code;
            this.intitule = intitule;
            this.volumeHoraire = volumeHoraire;
            this.credit = credit;
            this.niveau = niveau;
            this.matriculeEnseignant = matriculeEnseignant;
        }
    }
}

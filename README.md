# TP – Gestion universitaire (Java Swing)

## Données de démonstration ajoutées

Au démarrage, l'application charge automatiquement :

- **120 étudiants** (matricules ET001 à ET120) ;
- **15 enseignants** (matricules ENS001 à ENS015) ;
- **25 cours** (avec un enseignant responsable déjà enregistré pour chacun).

Les tableaux des trois fenêtres affichent ces enregistrements et les statistiques du tableau de bord affichent les mêmes totaux. Les boutons Ajouter, Modifier et Supprimer restent utilisables : les opérations peuvent donc faire varier ces nombres pendant l'exécution.

**À savoir :** les données sont conservées en mémoire uniquement. Les modifications et les nouveaux enregistrements disparaissent lorsque l'application est fermée, puis les données de démonstration sont rechargées au prochain lancement.

## Ouvrir dans NetBeans

1. Décompresser `TP_Corrige_120_15_25.zip`.
2. Dans NetBeans, faire **File > Open Project**.
3. Sélectionner le dossier `TP_Corrige` (celui qui contient `pom.xml`).
4. Attendre la fin du chargement Maven.
5. Ouvrir `Source Packages > com.mycompany.tp > TP.java`.
6. Cliquer sur **Run Project** ou appuyer sur **F6**.

Le projet utilise Java Swing et les classes standard de Java. Le niveau de compilation est réglé sur Java 8.

## Organisation des fichiers

Les fichiers sources se trouvent dans `src/main/java/com/mycompany/tp/` :

- `TP.java` : point d'entrée de l'application.
- `FenetrePrincipale.java` : tableau de bord et menus.
- `FenetreEtudiants.java` : gestion CRUD des étudiants.
- `FenetreEnseignants.java` : gestion CRUD des enseignants.
- `FenetreCours.java` : gestion CRUD des cours.
- `Donnees.java` : données de démonstration partagées.
- `UI.java` : éléments graphiques communs.
- `Son.java` : bip à l'ouverture des fenêtres.

**Important :** ne collez pas tout le contenu des huit fichiers dans `TP.java`. Conservez les fichiers séparés comme dans l'arborescence du projet.

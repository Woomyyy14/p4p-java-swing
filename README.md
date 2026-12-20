# P4P — Jeu de Puissance 4 en Java (Swing)

Application graphique développée en Java avec interface Swing (conçue sous NetBeans).

## Fonctionnalités
* Interface de jeu interactive avec plateau de jeu (`P4p`, `Plateau`, `Case`)
* Création et gestion des joueurs avec avatars personnalisés (`SaisieJoueurDlg`, `SelectionJoueursDlg`, `VisuJoueurDlg`, `Joueur`, `LesJoueurs`)
* Suivi des parties et affichage du classement (`Jeu`, `Partie`, `LesParties`, `ClassementDlg`)
* Ressources graphiques incluses dans `src/Img/`

## Architecture (`src/`)
* **Interface principale** : `P4p.java` (+ `P4p.form`)
* **Boîtes de dialogue** : `SaisieJoueurDlg`, `SelectionJoueursDlg`, `VisuJoueurDlg`, `ClassementDlg`
* **Modèle de données** : `Jeu.java`, `Plateau.java`, `Case.java`, `Joueur.java`, `LesJoueurs.java`, `Partie.java`, `LesParties.java`

## Compilation et exécution
Ouvrir le projet dans NetBeans (ou compiler depuis `src/`) :
```bash
javac src/*.java
java -cp src P4p

public class Jeu {
    private Plateau platJeu;
    private Joueur joueur1;
    private Joueur joueur2;

    public Jeu() {
        this.platJeu = new Plateau();
        this.platJeu.initPlateauJeu();
        this.platJeu.afficheValPlateau();
    }

    public Plateau getPlateau() {
        return this.platJeu;
    }

    public boolean gagne(int valj) {
        // Vérification des lignes
        for (int i = 0; i < 4; i++) {
            int compt = 0;
            for (int j = 0; j < 4; j++) {
                Case c = this.platJeu.getCase(i, j);
                if (!c.estVide() && c.getSommetCase() == valj) {
                    compt++;
                }
            }
            if (compt == 4)
                return true;
        }

        // Vérification des colonnes
        for (int j = 0; j < 4; j++) {
            int compt = 0;
            for (int i = 0; i < 4; i++) {
                Case c = this.platJeu.getCase(i, j);
                if (!c.estVide() && c.getSommetCase() == valj) {
                    compt++;
                }
            }
            if (compt == 4)
                return true;
        }

        // Vérification diagonale principale (haut gauche -> bas droite)
        int comptDiag1 = 0;
        for (int i = 0; i < 4; i++) {
            Case c = this.platJeu.getCase(i, i);
            if (!c.estVide() && c.getSommetCase() == valj) {
                comptDiag1++;
            }
        }
        if (comptDiag1 == 4)
            return true;

        // Vérification diagonale secondaire (haut droite -> bas gauche)
        int comptDiag2 = 0;
        for (int i = 0; i < 4; i++) {
            Case c = this.platJeu.getCase(i, 3 - i);
            if (!c.estVide() && c.getSommetCase() == valj) {
                comptDiag2++;
            }
        }
        // Aucun alignement trouvé
        return comptDiag2 == 4;
    }

    public boolean adjacent(int xd, int yd, int xa, int ya) {
        return Math.abs(xa - xd) + Math.abs(ya - yd) == 1;
    }

    public int jouePion(int pxd, int pyd, int xd,int yd, int xa, int ya, int valp){
    if(pxd==xa&&pyd==ya){
            System.out.println("Mouvement interdit : pas de retour en arrière");
            return 1;
        }
        else if(adjacent(xd,yd,xa,ya)==false){
           System.out.println("Mouvement interdit : positions non adjacentes");
           return 2;
        }
        else{
            this.platJeu.deposePionCase(valp,xa,ya);
            return 0;
        }
    }
}

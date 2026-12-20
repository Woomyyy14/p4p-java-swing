public class Plateau {
    private Case tab[][];

    public Plateau() {
        this.tab = new Case[4][4];
        initPlateau();
        initPlateauJeu();
    }

    private void initPlateau() {
        for (int i = 0; i < 4; i++)
            for (int j = 0; j < 4; j++)
                this.tab[i][j] = new Case();
    }

    public boolean caseValide(int x, int y) {
        return x >= 0 && x <= 3 && y >= 0 && y <= 3;
    }

    public Case getCase(int x, int y) {
        if (caseValide(x, y)) {
            return tab[x][y];

        } else
            return null;
    }

    public int getSommetCase(int x, int y) {
        if (caseValide(x, y))
            return getCase(x, y).getSommetCase();
        else
            return -1;
    }

    public void deposePionCase(int val, int x, int y) {
        if (caseValide(x, y))
            tab[x][y].empilePion(val);
    }

    public void initPlateauJeu() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                tab[i][j].empilePion(-1);
            }
        }
        tab[0][0].videCase();
        tab[0][3].videCase();
        tab[3][0].videCase();
        tab[3][3].videCase();

        tab[0][0].empilePion(0);
        tab[0][0].empilePion(0);
        tab[0][3].empilePion(0);
        tab[0][3].empilePion(0);
        tab[3][0].empilePion(0);
        tab[3][0].empilePion(0);
        tab[3][3].empilePion(0);
        tab[3][3].empilePion(0);

    }

    public void afficheValPlateau() {
        for (int i = 0; i < tab.length; i++) {
            for (int j = 0; j < tab.length; j++) {
                for (int k = 0; k < tab[i][j].getNbPions(); k++) {
                    if (tab[i][j].getValCase(k) == -1) {
                        System.out.print("Vide");
                    } else
                        System.out.print(tab[i][j].getValCase(k));

                }
                System.out.print(" ");
            }
            System.out.println();
        }
    }

}

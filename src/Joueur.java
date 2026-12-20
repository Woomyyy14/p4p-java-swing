import java.util.ArrayList;
import javax.swing.ImageIcon;

public class Joueur {
    private ArrayList<LesParties> lesParties;
    private String pseudo;
    private ImageIcon photo;
    private int niveau;
    private ArrayList<Joueur> adversaires;
    private ArrayList<Integer> resultats; //-1 partie perdue, 0 partie nulle, 1 partie gagnée

    public Joueur() {
        this.pseudo = "pseudo";
        this.niveau = 1;
        this.adversaires = new ArrayList<>();
        this.resultats = new ArrayList<>();
        this.photo = new ImageIcon(getClass().getResource("/Img/joueurDefaut.png"));
    }

    public Joueur(String pseudo) {
        this.pseudo = pseudo;
        this.niveau = 1;
        this.adversaires = new ArrayList<>();
        this.resultats = new ArrayList<>();
        this.photo = new ImageIcon(getClass().getResource("/Img/joueurDefaut.png"));
    }

    public String getPseudo() {
        return pseudo;
    }

    public void setPseudo(String pseudo) {
        this.pseudo = pseudo;
    }

    public ImageIcon getPhoto() {
        return this.photo;
    }

    public void setPhoto(ImageIcon photo) {
        this.photo = photo;
    }

    public int getNiveau() {
        return this.niveau;
    }

    public void setNiveau(int niveau) {
        this.niveau = niveau;
    }

    public int getNba() {
        return this.adversaires.size();
    }

    public Joueur getAdversaire(int i) {
        if (i >= 0 && i < this.adversaires.size())
            return this.adversaires.get(i);
        else
            return null;
    }

    public ArrayList<Integer> pgetResultatsAdv(String adv) {
        ArrayList<Integer> lst = new ArrayList<>();
        for (int i = 0; i < this.adversaires.size(); i++)
            if (this.adversaires.get(i).pseudo.equals(adv))
                lst.add(this.resultats.get(i));
        return lst;
    }

    public LesJoueurs getAdversaires() {
        LesJoueurs lj = new LesJoueurs();
        for (int i = 0; i < this.adversaires.size(); i++) {
            Joueur jo = this.adversaires.get(i);
            boolean trouve = false;
            for (int j = 0; j < lj.getNbJoueurs(); j++)
                if (lj.getJoueur(j).pseudo.equals(jo.pseudo))
                    trouve = true;
            if (!trouve)
                lj.ajouteJoueur(jo);
        }
        return lj;
    }

    public int getNbpartiesGagnees() {
        int compt = 0;
        for (int i = 0; i < this.resultats.size(); i++)
            if (this.resultats.get(i) == 1)
                compt++;
        return compt;
    }

    public int getNbpartiesPerdues() {
        int compt = 0;
        for (int i = 0; i < this.resultats.size(); i++) {
            if (this.resultats.get(i) == -1)
                compt++;
        }
        return compt;
    }

    public int getNbpartiesNul() {
        int compt = 0;
        for (int i = 0; i < this.resultats.size(); i++) {
            if (this.resultats.get(i) == 0)
                compt++;
        }
        return compt;
    }

   @Override
public String toString() {
    String texte = "Joueur\n";
    texte += "Pseudo : " + this.pseudo + "\n";
    texte += "Niveau : " + this.niveau + "\n";

    for (int i = 0; i < this.adversaires.size(); i++) {
        Joueur adv = this.adversaires.get(i);
        int res = this.resultats.get(i);
        String resultat;

        resultat = switch (res) {
            case 1 -> "gagné";
            case -1 -> "perdu";
            case 0 -> "nul";
            default -> "oui.";
        };

        texte += "Partie jouée contre " + adv.getPseudo() + " " + resultat + "\n";
    }

    return texte;
}



    public void ajoutPartieJoue(Joueur j, int res) { // res vaut -1,0 ou 1
        this.adversaires.add(j);
        this.resultats.add(res);
        if (res == 1)
            if (this.niveau != 10)
                this.niveau += 1; // Le niveau du joueur augmente de 1 s'il gagne une partie et s'il n'a pas déjà le niveau 10 (expert)
    }

}

import java.util.ArrayList;
import javax.swing.ImageIcon;

public class LesJoueurs {

    private ArrayList<Joueur> lstj;

    public LesJoueurs() {
        this.lstj = new ArrayList<Joueur>();
    }

    public Joueur getJoueur(int i) {
        return lstj.get(i);
    }

    public int getIndiceJoueur(Joueur j) {
        return this.lstj.indexOf(j);
    }

    public int getNbJoueurs() {
        return this.lstj.size();
    }

    public void ajouteJoueur(Joueur j) {
        lstj.add(j);
    }

    public Joueur rechJoueur(String p) {
        for (int i = 0; i < lstj.size(); i++) {
            if (lstj.get(i).getPseudo().equals(p)) {
                return lstj.get(i);
            }
        }
        return null;
    }

    public void supprimeJoueur(Joueur j) {
        lstj.remove(j);
    }

    public LesJoueurs getJoueursNiveau(int niv) {
        LesJoueurs lstlj = new LesJoueurs();
        for (int i = 0; i < lstj.size(); i++) {
            if (lstj.get(i).getNiveau() == niv) {
                lstlj.ajouteJoueur(lstj.get(i));
            }
        }
        return lstlj;
    }

    @Override
    public String toString() {
        for (int i = 0; i < lstj.size(); i++) {
            return lstj.get(i).toString();
        }
        return null;
    }

    public void creationJoueursTest(){
        Joueur j ;
        Joueur jm= new Joueur("Mario"); // expert
        jm.setPhoto(new ImageIcon(getClass().getResource("/Img/mario.png")));

        Joueur jma= new Joueur("Marcus"); // débutant
        jma.setPhoto(new ImageIcon(getClass().getResource("/Img/marcus.jpg")));

        Joueur jp= new Joueur("Pikatchu"); //intermédiaire
        jp.setPhoto(new ImageIcon(getClass().getResource("/Img/pikatchu.png")));

        Joueur jh= new Joueur("Halo");//intermediaire
        jh.setPhoto(new ImageIcon(getClass().getResource("/Img/halo.jpg")));

        Joueur js= new Joueur("Sonic");
        js.setPhoto(new ImageIcon(getClass().getResource("/Img/sonic.png")));

        jm.ajoutPartieJoue(jma, 1);jm.ajoutPartieJoue(jma, 1);
        jm.ajoutPartieJoue(jma, 1);jm.ajoutPartieJoue(jma, 1);
        jma.ajoutPartieJoue(jm, 0);jma.ajoutPartieJoue(jm, 0);
        jma.ajoutPartieJoue(jm, 0);jma.ajoutPartieJoue(jm, 0);

        jm.ajoutPartieJoue(jp, 1);jm.ajoutPartieJoue(jp, 1);jm.ajoutPartieJoue(jp, 1);jp.ajoutPartieJoue(jma, 1);
        jp.ajoutPartieJoue(jm, 0);jp.ajoutPartieJoue(jm, 0);jp.ajoutPartieJoue(jm, 0);jp.ajoutPartieJoue(jm, 0);

        jm.ajoutPartieJoue(jh, 1);jm.ajoutPartieJoue(js, 1);
        jh.ajoutPartieJoue(jm, 0);js.ajoutPartieJoue(jm, 0);

        jma.ajoutPartieJoue(jp, 1);jp.ajoutPartieJoue(jm,0);

        jp.ajoutPartieJoue(jh, 1);jh.ajoutPartieJoue(jp,0);
        jp.ajoutPartieJoue(jh, 1);jh.ajoutPartieJoue(jp,0);
        jp.ajoutPartieJoue(jh, 1);jh.ajoutPartieJoue(jp,0);

        this.ajouteJoueur(jm);
        this.ajouteJoueur(jma);
        this.ajouteJoueur(jp);
        this.ajouteJoueur(jh);
        this.ajouteJoueur(js);

    }
}

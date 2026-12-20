
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;

class PanCamembert extends JPanel {
    private Joueur joueur;
    private LesParties lesPa;
    
    public PanCamembert(LesParties lesPa){
        this.lesPa = lesPa;
    }


    public void setJoueur(Joueur joueur) {
        this.joueur = joueur;
        repaint(); // Redessine le camembert
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (joueur == null || lesPa.getNbPartie() == 0) {
            g.drawString("Aucune donnée à afficher", 10, 20);
            return;
        }

        // Calculs des stats
        int nbVictoires = 0, nbDefaites = 0, nbNulles = 0;
        for (int k = 0; k < lesPa.getNbPartie(); k++) {
            Partie p = lesPa.getPartie(k);
            if (p.getJ1().equals(joueur)) {
                switch (p.getRes()) {
                    case 1 -> nbVictoires++;
                    case 2 -> nbDefaites++;
                    default -> nbNulles++;
                }
            } else if (p.getJ2().equals(joueur)) {
                switch (p.getRes()) {
                    case 2 -> nbVictoires++;
                    case 1 -> nbDefaites++;
                    default -> nbNulles++;
                }
            }
        }

        int total = nbVictoires + nbDefaites + nbNulles;
        if (total == 0) {
            g.drawString("Aucune partie jouée", 10, 20);
            return;
        }

        // Dessin du camembert
        int angleV = (int)(nbVictoires * 360.0 / total);
        int angleD = (int)(nbDefaites * 360.0 / total);
        int angleN = 360 - angleV - angleD;

        int x = 20, y = 20, w = 200, h = 200, start = 0;

        g.setColor(Color.GREEN); g.fillArc(x, y, w, h, start, angleV);
        start += angleV;
        g.setColor(Color.RED); g.fillArc(x, y, w, h, start, angleD);
        start += angleD;
        g.setColor(Color.GRAY); g.fillArc(x, y, w, h, start, angleN);

        // Texte
        g.setColor(Color.BLACK);
        g.drawString("Stats de " + joueur.getPseudo(), x + w + 20, y + 20);
        g.drawString(String.format("Victoires: %.1f%%", nbVictoires * 100.0 / total), x + w + 20, y + 40);
        g.drawString(String.format("Défaites: %.1f%%", nbDefaites * 100.0 / total), x + w + 20, y + 60);
        g.drawString(String.format("Nulles: %.1f%%", nbNulles * 100.0 / total), x + w + 20, y + 80);
    }
}


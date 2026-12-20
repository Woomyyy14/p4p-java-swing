import java.awt.Graphics;
import javax.swing.DefaultListModel;
import java.awt.Color;
public class ClassementDlg extends javax.swing.JDialog {

    private LesJoueurs lesJo;
    private LesParties lesPa;
    private int tabC[]; // utilisé pour le classement des joueurs

    public ClassementDlg(java.awt.Frame parent, boolean modal, LesJoueurs lesj, LesParties lp) {
        super(parent, modal);
        initComponents();
        this.lesJo = lesj;
        this.lesPa = lp;
        Edition.setText(this.lesJo.toString());
        this.tabC = new int[this.lesJo.getNbJoueurs()];
        initClassement();
        initListeJoueursClasses();
        afficherStatistiquesClassement();
    }

    private void initClassement() {
        int max;
        for (int i = 0; i < this.lesJo.getNbJoueurs(); i++)
            tabC[i] = i;
        for (int i = 0; i < this.lesJo.getNbJoueurs() - 1; i++) {
            max = this.lesJo.getJoueur(i).getNbpartiesGagnees();
            for (int j = i + 1; j < this.lesJo.getNbJoueurs(); j++)
                if (this.lesJo.getJoueur(j).getNbpartiesGagnees() > max) {
                    int temp = tabC[i];
                    tabC[i] = tabC[j];
                    tabC[j] = temp;
                }
        }
    }

    @Override
    public void paint(Graphics g) {
        // redessine la fenêtre lors d'un rafraichissement
        super.paint(g);// appele la méthode de de la boite Jdialog
        dessineHisto();// pour dessiner l'histogramme
    }

    private void initListeJoueursClasses() {
        DefaultListModel mod = new DefaultListModel();
        this.ListeClassement.setModel(mod);
        for (int i = 0; i < this.lesJo.getNbJoueurs(); i++) {
            mod.addElement("" + (i + 1) + ". " + this.lesJo.getJoueur(tabC[i]).getPseudo());
        }

    }
    
    private void afficherStatistiquesClassement() {
    String texte = "";

    for (int i = 0; i < this.lesJo.getNbJoueurs(); i++) {
        Joueur j = this.lesJo.getJoueur(tabC[i]); // joueur classé en position i
        texte += "Joueur " + (i + 1) + "\n";
        texte += j.toString(); // utilise le toString du joueur, qui affiche pseudo, niveau et historique
        texte += "\n"; // ligne vide entre chaque joueur
    }

    this.Edition.setText(texte);
}

    
    private void dessineHisto() {
        Graphics g = PanHisto.getGraphics();

        if (g == null) {
            System.out.println("null");
            return;
        }

        int nbJo = this.lesJo.getNbJoueurs();
        int nbPa = this.lesPa.getNbPartie();

        System.out.println("Nombre total de parties : " + nbPa);

        int largeurMax = this.getWidth() / 2;
        int decalageLarg = 50;
        int decalageHaut = 50;
        int largRect = largeurMax / nbJo;
        int hautMax = PanHisto.getHeight()/2 ;

        for (int i = 0; i < nbJo; i++) {
            Joueur j = this.lesJo.getJoueur(i);
            int nbPartG = j.getNbpartiesGagnees();

            System.out.println("Joueur " + j.getPseudo() + " a gagné " + nbPartG + " parties.");

            int hautRectJ;
            if (nbPartG == 0 || nbPa == 0) {
                hautRectJ = 10;
            } else {
                hautRectJ = Math.max(10,hautMax*nbPartG/10);
            }

            int r = (int) (Math.random() * 255);
            int v = (int) (Math.random() * 255);
            int b = (int) (Math.random() * 255);
            g.setColor(new Color(r, v, b));
            g.drawString(j.getPseudo(), decalageLarg + i * largRect, hautMax + decalageHaut + 20);
            g.drawString("" + nbPartG, decalageLarg + i * largRect, hautMax + decalageHaut + 30);
            g.fillRect(decalageLarg + i * largRect, hautMax + decalageHaut - hautRectJ, largRect, hautRectJ);
        }
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        North = new javax.swing.JPanel();
        LTitre = new javax.swing.JLabel();
        PanHisto = new javax.swing.JPanel();
        East = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        LClassement = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        ListeClassement = new javax.swing.JList<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        Edition = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
    
        setMinimumSize(new java.awt.Dimension(600, 400));
    
        LTitre.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        LTitre.setText("Statistiques joueurs");
        North.add(LTitre);
    
        getContentPane().add(North, java.awt.BorderLayout.NORTH);
    
        javax.swing.GroupLayout PanHistoLayout = new javax.swing.GroupLayout(PanHisto);
        PanHisto.setLayout(PanHistoLayout);
        PanHistoLayout.setHorizontalGroup(
        PanHistoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        PanHistoLayout.setVerticalGroup(
        PanHistoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
             .addGap(0, 274, Short.MAX_VALUE)
        );
    
        getContentPane().add(PanHisto, java.awt.BorderLayout.CENTER);
    
        East.setLayout(new java.awt.BorderLayout());
    
        LTitre.setLayout(new java.awt.BorderLayout());
    
        LClassement.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        LClassement.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LClassement.setText("Classement des joueurs");
        jPanel2.add(LClassement, java.awt.BorderLayout.WEST);
    
        East.add(jPanel2, java.awt.BorderLayout.NORTH);
    
        jPanel1.setLayout(new java.awt.GridLayout(2, 1, 0, 1));
    
        jScrollPane1.setViewportView(ListeClassement);
    
        jPanel1.add(jScrollPane1);
    
        Edition.setColumns(20);
        Edition.setRows(5);
        jScrollPane2.setViewportView(Edition);
    
        
       jPanel1.add(jScrollPane2);
    
       East.add(jPanel1, java.awt.BorderLayout.CENTER);
    
       getContentPane().add(East, java.awt.BorderLayout.EAST);
    
       pack(); }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel East;
    private javax.swing.JTextArea Edition;
    private javax.swing.JLabel LClassement;
    private javax.swing.JLabel LTitre;
    private javax.swing.JList<String> ListeClassement;
    private javax.swing.JPanel North;
    private javax.swing.JPanel PanHisto;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    // End of variables declaration//GEN-END:variables
}

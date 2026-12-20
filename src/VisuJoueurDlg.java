import java.awt.Frame;
import java.awt.event.ActionEvent;
import javax.swing.JDialog;

public class VisuJoueurDlg extends JDialog {

    private LesJoueurs lj; // Tous les joueurs
    private Joueur joueurCourant; // Celui dont les infos sont affichées

    
    public VisuJoueurDlg(Frame parent, boolean modal, LesJoueurs llj) {
        super(parent, modal);
        initComponents();
        this.lj = llj;
        this.joueurCourant = this.lj.getJoueur(0);
        afficheJoueurCourant(); // Pour afficher ses infos
        initListeJoueur(); // Pour remplir la liste déroulante avec les pseudos
    }

    private void initListeJoueur() {
        for (int i = 0; i < this.lj.getNbJoueurs(); i++) {
            ListeJoueur.addItem(this.lj.getJoueur(i).getPseudo());
        }
    }

    public void afficheJoueurCourant() {
        Pseudo.setText(this.joueurCourant.getPseudo());
        Niveau.setText(" " + this.joueurCourant.getNiveau());
        BPhoto.setIcon(this.joueurCourant.getPhoto());
        Edition.setText(this.joueurCourant.toString());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        ListeJoueur = new javax.swing.JComboBox<>();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        Pseudo = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        Niveau = new javax.swing.JLabel();
        BPhoto = new javax.swing.JButton();
        J = new javax.swing.JScrollPane();
        Edition = new javax.swing.JTextArea();

        setMinimumSize(new java.awt.Dimension(500, 400));

        jLabel1.setText("Joueur à visualiser :");
        jPanel1.add(jLabel1);

        ListeJoueur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ListeJoueurActionPerformed(evt);
            }
        });
        jPanel1.add(ListeJoueur);

        getContentPane().add(jPanel1, java.awt.BorderLayout.NORTH);

        jPanel2.setLayout(new java.awt.GridLayout(1, 2));

        jPanel3.setLayout(new java.awt.GridLayout(2, 1));

        jPanel4.setLayout(new java.awt.GridLayout(2, 2));

        jPanel5.setLayout(new java.awt.BorderLayout());

        jLabel2.setText("Pseudo :");
        jPanel5.add(jLabel2, java.awt.BorderLayout.WEST);

        jPanel4.add(jPanel5);

        jPanel6.setLayout(new java.awt.BorderLayout());
        jPanel6.add(Pseudo, java.awt.BorderLayout.WEST);

        jPanel4.add(jPanel6);

        jPanel7.setLayout(new java.awt.BorderLayout());

        jLabel3.setText("Niveau :");
        jPanel7.add(jLabel3, java.awt.BorderLayout.WEST);

        jPanel4.add(jPanel7);

        jPanel8.setLayout(new java.awt.BorderLayout());
        jPanel8.add(Niveau, java.awt.BorderLayout.WEST);

        jPanel4.add(jPanel8);

        jPanel3.add(jPanel4);
        jPanel3.add(BPhoto);

        jPanel2.add(jPanel3);

        Edition.setColumns(20);
        Edition.setRows(5);
        J.setViewportView(Edition);

        jPanel2.add(J);

        getContentPane().add(jPanel2, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ListeJoueurActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
        int ind = ListeJoueur.getSelectedIndex();
        this.joueurCourant = this.lj.getJoueur(ind);
        afficheJoueurCourant();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BPhoto;
    private javax.swing.JTextArea Edition;
    private javax.swing.JScrollPane J;
    private javax.swing.JComboBox<String> ListeJoueur;
    private javax.swing.JLabel Niveau;
    private javax.swing.JLabel Pseudo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    // End of variables declaration//GEN-END:variables
}

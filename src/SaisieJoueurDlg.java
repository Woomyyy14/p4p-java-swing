import java.awt.Frame;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JFileChooser;

public class SaisieJoueurDlg extends JDialog {
    private Joueur nj; // Nouveau Joueur
    private boolean ok;
    private ImageIcon photo;

    public SaisieJoueurDlg(Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.nj = new Joueur();
        BPhoto.setIcon(this.nj.getPhoto()); // BPhoto de type JButton
        this.ok = false;
    }

    public Joueur getJoueur() {
        return this.nj;
    }

    public boolean getOk() {
        return this.ok;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated
    // Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        Pseudo = new javax.swing.JTextField();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        BParcourir = new javax.swing.JButton();
        BPhoto = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        BValider = new javax.swing.JButton();
        BAnnuler = new javax.swing.JButton();

        getContentPane().setLayout(new java.awt.BorderLayout());

        jLabel1.setFont(new java.awt.Font("Noto Sans", 1, 13)); // NOI18N
        jLabel1.setText("Ajout d'un nouveau joueur");
        jPanel1.add(jLabel1);

        getContentPane().add(jPanel1, java.awt.BorderLayout.NORTH);

        jPanel2.setLayout(new java.awt.GridLayout(2, 2, 2, 2));

        jPanel4.setLayout(new java.awt.BorderLayout());

        jLabel3.setText("Pseudo ?");
        jPanel4.add(jLabel3, java.awt.BorderLayout.WEST);

        jPanel2.add(jPanel4);
        jPanel2.add(Pseudo);

        jPanel5.setLayout(new java.awt.GridLayout(1, 2));

        jPanel6.setLayout(new java.awt.BorderLayout());

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel2.setText("Photo ?");
        jLabel2.setToolTipText("");
        jLabel2.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        jPanel6.add(jLabel2, java.awt.BorderLayout.WEST);

        jPanel5.add(jPanel6);

        BParcourir.setText("Parcourir...");
        BParcourir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BParcourirActionPerformed(evt);
            }
        });
        jPanel5.add(BParcourir);

        jPanel2.add(jPanel5);

        BPhoto.setIcon(new javax.swing.ImageIcon(
                getClass().getResource("/Img/joueurDefaut.png"))); // NOI18N
        jPanel2.add(BPhoto);

        getContentPane().add(jPanel2, java.awt.BorderLayout.CENTER);

        BValider.setText("Valider");
        BValider.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BValiderActionPerformed(evt);
            }
        });
        jPanel3.add(BValider);

        BAnnuler.setText("Annuler");
        BAnnuler.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BAnnulerActionPerformed(evt);
            }
        });
        jPanel3.add(BAnnuler);

        getContentPane().add(jPanel3, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BParcourirActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
        JFileChooser jf = new JFileChooser();
        if (jf.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            String path = jf.getSelectedFile().getPath();
            Image img = Toolkit.getDefaultToolkit().getImage(path);
            img = img.getScaledInstance(BPhoto.getWidth() - 10, BPhoto.getHeight() - 10, Image.SCALE_DEFAULT);
            this.photo = new ImageIcon(img); // Attribut de la classe de type ImageIcon
            BPhoto.setIcon(photo); // BPhoto de type JButton

        }

    }

    private void BValiderActionPerformed(java.awt.event.ActionEvent evt) {
        // T.ODO add your handling code here:

        if (nj.getPseudo() == null) {
            Pseudo.setText("Erreur pseudo nul");
        } else {
            this.nj.setPseudo(Pseudo.getText());
            this.nj.setPhoto(this.photo); // Attribut de la classe de type ImageIcon
            this.ok = true; // Fermeture pour Valider
            this.setVisible(false); // Fermeture de la boîte
            this.dispose(); // Pour optimiser la mémoire
        }

    }

    private void BAnnulerActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
        this.ok = false;
        this.setVisible(false);
        this.dispose();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BAnnuler;
    private javax.swing.JButton BParcourir;
    private javax.swing.JButton BPhoto;
    private javax.swing.JButton BValider;
    private javax.swing.JTextField Pseudo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    // End of variables declaration//GEN-END:variables

}
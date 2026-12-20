import javax.swing.DefaultListModel;

public class SelectionJoueursDlg extends javax.swing.JDialog {
    private Joueur joueur1, joueur2;
    private LesJoueurs lj;
    private boolean ok;

    public SelectionJoueursDlg(java.awt.Frame Parent, boolean modal, LesJoueurs lj) {
        super(Parent, modal);
        initComponents();
        this.joueur1 = null;
        this.joueur2 = null;
        this.lj = lj;
        initListeJoueurs();
        this.ok = false;
    }

    public Joueur getJoueur1() {
        return this.joueur1;
    }

    public Joueur getJoueur2() {
        return this.joueur2;
    }

    public boolean getOk() {
        return this.ok;
    }

    private void initListeJoueurs() {
        DefaultListModel<String> modelDispo = new DefaultListModel<>();
        for (int i = 0; i < lj.getNbJoueurs(); i++) {
            modelDispo.addElement(lj.getJoueur(i).getPseudo());
        }
        LJoueursDispo.setModel(modelDispo);
        DefaultListModel<String> modelSelect = new DefaultListModel<>();
        LJoueurs.setModel(modelSelect);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated
    // Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        North = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        Center = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        LJoueursDispo = new javax.swing.JList<>();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        BAjouter = new javax.swing.JButton();
        BRetrait = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        LJoueurs = new javax.swing.JList<>();
        South = new javax.swing.JPanel();
        BValider = new javax.swing.JButton();
        BAnnuler = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setText("Sélection des deux joueurs");
        North.add(jLabel1);

        getContentPane().add(North, java.awt.BorderLayout.NORTH);

        Center.setLayout(new java.awt.GridLayout(1, 3, 2, 2));

        jScrollPane1.setViewportView(LJoueursDispo);

        Center.add(jScrollPane1);

        jPanel1.setLayout(new java.awt.GridLayout(4, 1, 0, 2));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
                jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 132, Short.MAX_VALUE));
        jPanel2Layout.setVerticalGroup(
                jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 58, Short.MAX_VALUE));

        jPanel1.add(jPanel2);

        BAjouter.setText("==>>");
        BAjouter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BAjouterActionPerformed(evt);
            }
        });
        jPanel1.add(BAjouter);

        BRetrait.setText("<<==");
        BRetrait.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BRetraitActionPerformed(evt);
            }
        });
        jPanel1.add(BRetrait);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
                jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 132, Short.MAX_VALUE));
        jPanel3Layout.setVerticalGroup(
                jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 58, Short.MAX_VALUE));

        jPanel1.add(jPanel3);

        Center.add(jPanel1);

        jScrollPane2.setViewportView(LJoueurs);

        Center.add(jScrollPane2);

        getContentPane().add(Center, java.awt.BorderLayout.CENTER);

        BValider.setText("Valider");
        BValider.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BValiderActionPerformed(evt);
            }
        });
        South.add(BValider);

        BAnnuler.setText("Annuler");
        BAnnuler.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BAnnulerActionPerformed(evt);
            }
        });
        South.add(BAnnuler);

        getContentPane().add(South, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BValiderActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_BValiderActionPerformed
        // TODO add your handling code here:
        DefaultListModel<String> modelSelect = (DefaultListModel<String>) LJoueurs.getModel();
        if (modelSelect.size() == 2) {
            String pseudo1 = modelSelect.getElementAt(0);
            String pseudo2 = modelSelect.getElementAt(1);
            joueur1 = lj.rechJoueur(pseudo1);
            joueur2 = lj.rechJoueur(pseudo2);
            ok = true;
            this.setVisible(false);
            this.dispose();
        }
    }// GEN-LAST:event_BValiderActionPerformed

    private void BAjouterActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_BAjouterActionPerformed
        // TODO add your handling code here:
        int indJD = LJoueursDispo.getSelectedIndex();
        if (indJD != -1) {
            String j = LJoueursDispo.getSelectedValue();
            DefaultListModel<String> modelDispo = (DefaultListModel<String>) LJoueursDispo.getModel();
            DefaultListModel<String> modelSelect = (DefaultListModel<String>) LJoueurs.getModel();
            modelDispo.remove(indJD);
            modelSelect.addElement(j);
        }
    }// GEN-LAST:event_BAjouterActionPerformed

    private void BRetraitActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_BRetraitActionPerformed
        // TODO add your handling code here:
        int indJ = LJoueurs.getSelectedIndex();
        if (indJ != -1) {
            String j = LJoueurs.getSelectedValue();
            DefaultListModel<String> modelDispo = (DefaultListModel<String>) LJoueursDispo.getModel();
            DefaultListModel<String> modelSelect = (DefaultListModel<String>) LJoueurs.getModel();
            modelSelect.remove(indJ);
            modelDispo.addElement(j);
        }
    }// GEN-LAST:event_BRetraitActionPerformed

    private void BAnnulerActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_BAnnulerActionPerformed
        // TODO add your handling code here:
        ok = false;
        this.setVisible(false);
        this.dispose();
    }// GEN-LAST:event_BAnnulerActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BAjouter;
    private javax.swing.JButton BAnnuler;
    private javax.swing.JButton BRetrait;
    private javax.swing.JButton BValider;
    private javax.swing.JPanel Center;
    private javax.swing.JList<String> LJoueurs;
    private javax.swing.JList<String> LJoueursDispo;
    private javax.swing.JPanel North;
    private javax.swing.JPanel South;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    // End of variables declaration//GEN-END:variables
}

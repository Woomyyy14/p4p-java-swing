
import java.awt.Graphics;
import java.awt.Image;
import java.util.Arrays;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;


public class ScoresDlg extends javax.swing.JDialog {
    private PanneauImage panImage;
    private LesJoueurs lesJo;
    private LesParties lesPa;
    private int tabC[];
    private Joueur joueurSelectionne;
    private PanCamembert panCamembert;


    public ScoresDlg(java.awt.Frame parent, boolean modal, LesJoueurs lesJo, LesParties lesPa) {
        super(parent, modal);
        initComponents();
        this.panCamembert = new PanCamembert(lesPa);
        PanGraphics.setLayout(new java.awt.BorderLayout());
        PanGraphics.add(panCamembert, java.awt.BorderLayout.CENTER);
        this.panImage = new PanneauImage();
        this.lesJo = lesJo;
        this.lesPa = lesPa;
        this.tabC = new int[this.lesJo.getNbJoueurs()];
        initListeJoueursClasses();
        // Changement du layout de PanImages :
        PanImages.setLayout(new java.awt.BorderLayout());
        // Ajout du panneau image dans le centre :
        PanImages.add(panImage, java.awt.BorderLayout.CENTER);
        PanImages.add(panImage);
        PanImages.revalidate();
        PanImages.repaint();

    }
    
    private void initListeJoueursClasses() {
    DefaultListModel<String> mod = new DefaultListModel<>();
    this.ListeJoueurs.setModel(mod);

    // Construire un tableau temporaire avec les index des joueurs triés par victoires
    Integer[] indices = new Integer[lesJo.getNbJoueurs()];
    for (int i = 0; i < indices.length; i++) {
        indices[i] = i;
    }

    // Trier les indices par nombre de victoires (ordre décroissant)
    Arrays.sort(indices, (i1, i2) -> {
        int v1 = lesJo.getJoueur(i1).getNbpartiesGagnees();
        int v2 = lesJo.getJoueur(i2).getNbpartiesGagnees();
        return Integer.compare(v2, v1);  // décroissant
    });

    // Stocker l’ordre trié dans tabC pour une utilisation ultérieure
    for (int i = 0; i < indices.length; i++) {
        tabC[i] = indices[i];
        Joueur j = lesJo.getJoueur(tabC[i]);
        mod.addElement((i + 1) + ". " + j.getPseudo());
    }

    // Ajouter un listener à la liste
    ListeJoueurs.addListSelectionListener(e -> {
        if (!e.getValueIsAdjusting()) {
            String selection = ListeJoueurs.getSelectedValue();
            if (selection != null) {
                // Extraire le pseudo (après "N. ")
                String pseudo = selection.substring(selection.indexOf(".") + 2);

                // Rechercher le joueur correspondant
                for (int i = 0; i < lesJo.getNbJoueurs(); i++) {
                    Joueur j = lesJo.getJoueur(tabC[i]);
                    if (j.getPseudo().equals(pseudo)) {
                        joueurSelectionne = j; // mise à jour de la variable d'instance
                        panCamembert.setJoueur(j); // déclenchement du repaint
                        break;
                    }
                }
            }
        }
    });
}



    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PanGraphics = new javax.swing.JPanel();
        North = new javax.swing.JPanel();
        LTitre = new javax.swing.JLabel();
        East = new javax.swing.JPanel();
        PanInfos = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        ListeJoueurs = new javax.swing.JList<>();
        PanImages = new javax.swing.JPanel();
        PLabel = new javax.swing.JPanel();
        LScores = new javax.swing.JLabel();
        South = new javax.swing.JPanel();
        LImages = new javax.swing.JLabel();
        BParcourir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        javax.swing.GroupLayout PanGraphicsLayout = new javax.swing.GroupLayout(PanGraphics);
        PanGraphics.setLayout(PanGraphicsLayout);
        PanGraphicsLayout.setHorizontalGroup(
            PanGraphicsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        PanGraphicsLayout.setVerticalGroup(
            PanGraphicsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 241, Short.MAX_VALUE)
        );

        getContentPane().add(PanGraphics, java.awt.BorderLayout.CENTER);

        LTitre.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        LTitre.setText("Scores des joueurs");
        North.add(LTitre);

        getContentPane().add(North, java.awt.BorderLayout.NORTH);

        East.setLayout(new java.awt.BorderLayout());

        PanInfos.setLayout(new java.awt.GridLayout(2, 1, 0, 2));

        jScrollPane1.setViewportView(ListeJoueurs);

        PanInfos.add(jScrollPane1);

        javax.swing.GroupLayout PanImagesLayout = new javax.swing.GroupLayout(PanImages);
        PanImages.setLayout(PanImagesLayout);
        PanImagesLayout.setHorizontalGroup(
            PanImagesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 900, Short.MAX_VALUE)
        );
        PanImagesLayout.setVerticalGroup(
            PanImagesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 60, Short.MAX_VALUE)
        );

        PanInfos.add(PanImages);

        East.add(PanInfos, java.awt.BorderLayout.CENTER);

        PLabel.setLayout(new java.awt.BorderLayout());

        LScores.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        LScores.setText("Classement");
        LScores.setPreferredSize(new java.awt.Dimension(468, 118));
        PLabel.add(LScores, java.awt.BorderLayout.WEST);

        East.add(PLabel, java.awt.BorderLayout.NORTH);

        getContentPane().add(East, java.awt.BorderLayout.EAST);

        LImages.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        LImages.setText("Sélectionnez une image :");
        South.add(LImages);

        BParcourir.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BParcourir.setText("Parcourir...");
        BParcourir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BParcourirActionPerformed(evt);
            }
        });
        South.add(BParcourir);

        getContentPane().add(South, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BParcourirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BParcourirActionPerformed
        // TODO add your handling code here:
        JFileChooser jf = new JFileChooser();
        if (jf.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            String path = jf.getSelectedFile().getPath();
            ImageIcon icon = new ImageIcon(path);
            Image img = icon.getImage();
            panImage.setImage(img);
            panImage.revalidate();
            panImage.repaint();
            PanImages.revalidate();
            PanImages.repaint();
        }
    }//GEN-LAST:event_BParcourirActionPerformed







    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BParcourir;
    private javax.swing.JPanel East;
    private javax.swing.JLabel LImages;
    private javax.swing.JLabel LScores;
    private javax.swing.JLabel LTitre;
    private javax.swing.JList<String> ListeJoueurs;
    private javax.swing.JPanel North;
    private javax.swing.JPanel PLabel;
    private javax.swing.JPanel PanGraphics;
    private javax.swing.JPanel PanImages;
    private javax.swing.JPanel PanInfos;
    private javax.swing.JPanel South;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}

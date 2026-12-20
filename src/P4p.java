import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JPanel;

public class P4p extends javax.swing.JFrame {
    LesJoueurs listeJ;
    private Joueur joueur1;
    private Joueur joueur2;
    private int joueurCourant; // Numéro du joueur courant
    private Jeu lejeu;
    private Plateau PJeu;
    private LesParties lp;
    private int xsel, ysel; // Indices xsel, ysel de la case sélectionnée par un joueur lors de son tour de
                            // jeu, case où il dépose son pion
    private Case caseCourante; // caseCourante - copie de la case sélectionnée pour le tour du joueur
    private int nbPionsDepot; // Nombre de pions de cette caseCourante, i.e. nombre de pions à égrainer
    private int xd, yd; // Position (xd, yd) où le joueur a effectué son dernier dépôt
    private int xa, ya;
    private int pxd, pyd; // Position (pxd, pyd) : position précédente du dernier dépôt effectué pour
                          // éviter les retours en arrière
    private int compt; // Compteur pour compter le nombre de coups d'une partie
    private boolean selection; // Indicateur pour savoir si c'est le début du tour d'un joueur ou s'il est en
                               // cours d'égrainage
    private boolean finPartie; // Indicateur pour savoir si la partie est terminée
    private int nbgj1; // Nombre de galets du joueur1
    private int nbgj2; // Nombre de galets du joueur2

    public P4p() {
        initComponents();
        this.listeJ = new LesJoueurs();
        this.listeJ.creationJoueursTest();
        this.lp = new LesParties();
        this.joueur1 = this.listeJ.getJoueur(0);
        this.joueur2 = this.listeJ.getJoueur(1);

        this.lejeu = new Jeu();
        this.PJeu = lejeu.getPlateau();

        initPanneau();
        affichePanneau();
        this.PJeu.afficheValPlateau(); // Affichage sur la console pour contrôle des valeurs
        this.joueurCourant = 1;
        this.nbgj1 = 8;
        this.nbgj2 = 8;
        this.compt = 0;
        this.caseCourante = null;
        this.selection = false;
        this.finPartie = false;
        Message.setText("C'est au joueur 1 de jouer"); // Message du composant de type JTextField en bas de l'interface

    }

    public void afficheJoueur() {
        JLabelPseudo1.setText(joueur1.getPseudo());
        JLabelPseudo2.setText(joueur2.getPseudo());
        Img1.setIcon(joueur1.getPhoto());
        Img2.setIcon(joueur2.getPhoto());
    }

    private void initPanneau() {
        PCentre.setLayout(new GridLayout(4, 4));
        for (int i = 0; i < 16; i++) {
            JPanel pan = new JPanel();
            pan.setLayout(new GridLayout(2, 1));
            JButton BH = new JButton();
            BH.setName(String.valueOf(i));
            BH.addActionListener(new java.awt.event.ActionListener() {
                @Override
                public void actionPerformed(java.awt.event.ActionEvent evt) {
                    BHActionPerformed(evt);
                }
            });
            pan.add(BH);
            JPanel PB = new JPanel();
            pan.add(PB);
            PCentre.add(pan);
        }
    }

    private void affichePanneau() {
        this.PCentre.validate();
        this.PCentre.repaint();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                int num = i * 4 + j;
                JPanel pan = (JPanel) PCentre.getComponent(num);
                JButton BH = (JButton) pan.getComponent(0);
                int val = PJeu.getSommetCase(i, j);
                switch (val) {
                    default: {
                        break;
                    }
                    case -1: {
                        BH.setBackground(Color.yellow);
                        break;
                    }
                    case 0: {
                        BH.setBackground(Color.orange);
                        break;
                    }
                    case 1: {
                        BH.setBackground(Color.red);
                        break;
                    }
                    case 2: {
                        BH.setBackground(new Color(101, 52, 0));
                        break;
                    }
                }
                JPanel PB = (JPanel) pan.getComponent(1);
                PB.setBackground(Color.yellow);
                PB.removeAll();

                Case c = PJeu.getCase(i, j);
                int nbPions = c.getNbPions();
                PB.setLayout(new GridLayout(1, nbPions));

                for (int k = 0; k < nbPions - 1; k++) {
                    JButton btPion = new JButton();
                    int pionVal = c.getValCase(k);
                    switch (pionVal) {
                        case 0: {
                            btPion.setBackground(Color.ORANGE);
                            break;
                        }
                        case 1: {
                            btPion.setBackground(Color.RED);
                            break;
                        }
                        case 2: {
                            btPion.setBackground(new Color(101, 52, 0));
                            break;
                        }
                        default: {
                            break;
                        }
                    }
                    PB.add(btPion);
                }
                this.pack();
                this.setSize(800, 600);
            }
        }
    }

    private void traiteFinTour() {
        this.selection = false;
        this.PJeu.afficheValPlateau(); // Affichage console pour vérifier les valeurs du plateau (de type Plateau)
        if (this.lejeu.gagne(joueurCourant)) {
            Message.setText("Joueur " + joueurCourant + " a gagné");
            Partie part = new Partie(this.joueur1, this.joueur2, this.compt, this.joueurCourant);
            this.lp.ajoutePartie(part);
            this.compt = 0;
            this.finPartie = true;
            if(this.joueurCourant == 1){
                this.joueur1.ajoutPartieJoue(this.joueur2, 1);
                this.joueur2.ajoutPartieJoue(this.joueur1, -1);
            }
            else{
               this.joueur2.ajoutPartieJoue(this.joueur1, 1);
               this.joueur1.ajoutPartieJoue(this.joueur2, -1);
            }
        } else if (this.joueurCourant == 1) {
            this.joueurCourant = 2;
            if (this.nbgj2 == 0) {
                Message.setText("Match nul");
                this.finPartie = true;
                this.joueur2.ajoutPartieJoue(this.joueur1, 0);
                this.joueur1.ajoutPartieJoue(this.joueur2, 0);
            } else
                Message.setText("C'est au joueur 2 de jouer");
        } else {
            this.joueurCourant = 1;
            if (this.nbgj1 == 0) {
                Message.setText("Match nul");
                this.finPartie = true;
            } else
                Message.setText("C'est au joueur 1 de jouer");
        }
        affichePanneau();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuItem1 = new javax.swing.JMenuItem();
        jMenuItem4 = new javax.swing.JMenuItem();
        PlayerPanel = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        JLabelPseudo1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        Img1 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        JLabelPseudo2 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        Img2 = new javax.swing.JButton();
        GaletPanel = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        GaletLabel = new javax.swing.JLabel();
        PPions = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        MessagePanel = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        Message = new javax.swing.JTextField();
        PCentre = new javax.swing.JPanel();
        MenuBar = new javax.swing.JMenuBar();
        GameMenu = new javax.swing.JMenu();
        ReplayItem = new javax.swing.JMenuItem();
        ExitItem = new javax.swing.JMenuItem();
        PlayerMenu = new javax.swing.JMenu();
        SelectItem = new javax.swing.JMenuItem();
        VisuItem = new javax.swing.JMenuItem();
        AddItem = new javax.swing.JMenuItem();
        StatsMenu = new javax.swing.JMenu();
        ClassementItem = new javax.swing.JMenuItem();
        ScoreItem = new javax.swing.JMenuItem();

        jMenuItem1.setText("jMenuItem1");

        jMenuItem4.setText("jMenuItem4");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(204, 204, 204));

        PlayerPanel.setLayout(new java.awt.GridLayout(4, 1));

        jPanel1.setLayout(new java.awt.GridLayout(3, 1));

        jLabel1.setFont(new java.awt.Font("Noto Sans", 1, 13)); // NOI18N
        jLabel1.setText("Joueur 1:");
        jPanel1.add(jLabel1);

        JLabelPseudo1.setFont(new java.awt.Font("Noto Sans", 2, 13)); // NOI18N
        JLabelPseudo1.setText("Pseudo joueur 1");
        jPanel1.add(JLabelPseudo1);

        jButton1.setBackground(new java.awt.Color(255, 51, 51));
        jPanel1.add(jButton1);

        PlayerPanel.add(jPanel1);

        jPanel2.setLayout(new java.awt.GridLayout(1, 0));

        Img1.setPreferredSize(new java.awt.Dimension(25, 25));
        jPanel2.add(Img1);

        PlayerPanel.add(jPanel2);

        jPanel5.setLayout(new java.awt.GridLayout(3, 1));

        jLabel3.setBackground(new java.awt.Color(204, 204, 204));
        jLabel3.setFont(new java.awt.Font("Noto Sans", 1, 13)); // NOI18N
        jLabel3.setText("Joueur 2:");
        jPanel5.add(jLabel3);

        JLabelPseudo2.setFont(new java.awt.Font("Noto Sans", 2, 13)); // NOI18N
        JLabelPseudo2.setText("Pseudo joueur 2");
        jPanel5.add(JLabelPseudo2);

        jButton2.setBackground(new java.awt.Color(102, 51, 0));
        jPanel5.add(jButton2);

        PlayerPanel.add(jPanel5);

        jPanel4.setLayout(new java.awt.GridLayout(1, 0));
        jPanel4.add(Img2);

        PlayerPanel.add(jPanel4);

        getContentPane().add(PlayerPanel, java.awt.BorderLayout.WEST);

        GaletPanel.setLayout(new java.awt.GridLayout(2, 1));

        jPanel3.setLayout(new java.awt.GridLayout(2, 1));

        jPanel7.setLayout(new java.awt.GridLayout(1, 0));

        GaletLabel.setFont(new java.awt.Font("Noto Sans", 1, 13)); // NOI18N
        GaletLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        GaletLabel.setText("Galets à déposer");
        jPanel7.add(GaletLabel);

        jPanel3.add(jPanel7);

        PPions.setBackground(new java.awt.Color(255, 255, 204));
        PPions.setLayout(new java.awt.GridLayout(1, 0));
        jPanel3.add(PPions);

        GaletPanel.add(jPanel3);

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 114, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 250, Short.MAX_VALUE)
        );

        GaletPanel.add(jPanel6);

        getContentPane().add(GaletPanel, java.awt.BorderLayout.EAST);

        jLabel5.setFont(new java.awt.Font("Noto Sans", 1, 13)); // NOI18N
        jLabel5.setText("Message :");
        MessagePanel.add(jLabel5);

        Message.setPreferredSize(new java.awt.Dimension(150, 25));
        MessagePanel.add(Message);

        getContentPane().add(MessagePanel, java.awt.BorderLayout.SOUTH);

        javax.swing.GroupLayout PCentreLayout = new javax.swing.GroupLayout(PCentre);
        PCentre.setLayout(PCentreLayout);
        PCentreLayout.setHorizontalGroup(
            PCentreLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 422, Short.MAX_VALUE)
        );
        PCentreLayout.setVerticalGroup(
            PCentreLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 503, Short.MAX_VALUE)
        );

        getContentPane().add(PCentre, java.awt.BorderLayout.CENTER);

        GameMenu.setText("Jeu");

        ReplayItem.setText("Rejouer");
        ReplayItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ReplayItemActionPerformed(evt);
            }
        });
        GameMenu.add(ReplayItem);

        ExitItem.setText("Quitter");
        ExitItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ExitItemActionPerformed(evt);
            }
        });
        GameMenu.add(ExitItem);

        MenuBar.add(GameMenu);

        PlayerMenu.setText("Joueurs");

        SelectItem.setText("Sélectionner");
        SelectItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SelectItemActionPerformed(evt);
            }
        });
        PlayerMenu.add(SelectItem);

        VisuItem.setText("Visualiser");
        VisuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VisuItemActionPerformed(evt);
            }
        });
        PlayerMenu.add(VisuItem);

        AddItem.setText("Ajouter");
        AddItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddItemActionPerformed(evt);
            }
        });
        PlayerMenu.add(AddItem);

        MenuBar.add(PlayerMenu);

        StatsMenu.setText("Statistiques");

        ClassementItem.setText("Classement");
        ClassementItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ClassementItemActionPerformed(evt);
            }
        });
        StatsMenu.add(ClassementItem);

        ScoreItem.setText("Scores");
        ScoreItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ScoreItemActionPerformed(evt);
            }
        });
        StatsMenu.add(ScoreItem);

        MenuBar.add(StatsMenu);

        setJMenuBar(MenuBar);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ReplayItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ReplayItemActionPerformed
        // TODO add your handling code here:
        Rejouer();
    }//GEN-LAST:event_ReplayItemActionPerformed

    private void ScoreItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ScoreItemActionPerformed
        // TODO add your handling code here:
        ScoresDlg scores = new ScoresDlg(this, true, listeJ, lp);
        scores.setVisible(true);
    }//GEN-LAST:event_ScoreItemActionPerformed

    private void traitementActionPerformed(java.awt.event.ActionEvent evt) {
        if (!finPartie) {
            JButton jb = (JButton) evt.getSource();
            int num = Integer.parseInt(jb.getName());
            int x = num / 4;
            int y = num - x * 4;
            Message.setText("");
            if (this.selection == false) // C'est le début d'un tour de jeu
            {
                if (PJeu.getCase(x, y).estVide())
                    this.Message.setText("Case vide !");
                // Il est interdit de déposer un pion sur une case vide
                else {
                    this.compt++;
                    selection = true; // indicateur pour indiquer qu'on est au cours d'un tour de jeu (phase
                                      // d'égrainage)
                    this.xsel = x;
                    this.ysel = y; // position initiale cliquée (xsel,ysel) pour le dépôt du pion du joueur
                    this.xd = x;
                    this.yd = y; // position de dépôt du galet (ici position initiale)
                    this.pxd = -1;
                    this.pyd = -1; // position précédente du dernier dépôt (ici pas de précédent)

                    this.PJeu.deposePionCase(joueurCourant, xsel, ysel); // A COMMENTER

                    // on duplique la case sélectionnée dans la case courante
                    this.caseCourante = new Case();
                    for (int i = 0; i < this.PJeu.getCase(xsel, ysel).getNbPions(); i++)
                        this.caseCourante.empilePion(this.PJeu.getCase(xsel, ysel).getValCase(i));

                    this.nbPionsDepot = this.caseCourante.getNbPions();
                    // nombre de pions sur cette case sélectionnée (y compris le pion que l'on vient
                    // de déposer)
                    affichePanneau(); // affichage du panneau avec ce pion
                    afficheCaseCourante();
                    // affichage en partie droite de la pile des galets qui seront à déposer (pour
                    // plus de facilité pour jouer)
                    this.PJeu.getCase(xsel, ysel).videCase(); // A COMMENTER
                }
            } else {
                if (this.nbPionsDepot != 0) // s'il reste des pions à poser
                {
                    this.xa = x;
                    this.ya = y; // (xa, ya) est la position choisie pour déposer (clic sur cette case par le
                                 // joueur)
                    int val = this.caseCourante.getValCase(0); // récupération de la valeur du pion à déposer
                    int code;
                    code = this.lejeu.jouePion(pxd, pyd, xd, yd, xa, ya, val); // A COMMENTER
                    if (code == 0) // le pion a été déposé sur une case correcte (adjacente sans retour arrière)
                    {
                        this.nbPionsDepot--; // on décrémente le nombre de pions à déposer
                        this.caseCourante.defilePion(); // on supprime ce pion de la case initiale
                        pxd = xd;
                        pyd = yd;
                        xd = xa;
                        yd = ya; // on remet à jour les positions
                        affichePanneau();
                        afficheCaseCourante(); // on réaffiche le jeu plateau et les galets à déposer
                        if (this.nbPionsDepot == 0) // s'il n'y a plus de pions
                            traiteFinTour(); // on traite la fin du tour (changement de joueur ou fin de partie)
                    } else
                        this.Message.setText("Mouvement Impossible");
                }
            }
        }
    }
    
    private void Rejouer(){
        PCentre.removeAll();
        initPanneau();
        this.lejeu = new Jeu();
        this.PJeu = lejeu.getPlateau();
        affichePanneau();
        this.PJeu.afficheValPlateau();
        this.joueurCourant = 1;
        this.nbgj1 = 8;
        this.nbgj2 = 8;
        this.compt = 0;
        this.caseCourante = null;
        this.selection = false;
        this.finPartie = false;
        Message.setText("C'est au joueur 1 de jouer");
    }

    private void ExitItemActionPerformed(java.awt.event.ActionEvent evt) {
        System.exit(0);
    }

    private void AddItemActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
        SaisieJoueurDlg dialog = new SaisieJoueurDlg(this, true);
        dialog.setVisible(true);
        if (dialog.getOk()) {
            listeJ.ajouteJoueur(dialog.getJoueur());
        }
    }

    private void VisuItemActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
        VisuJoueurDlg visu = new VisuJoueurDlg(this, true, listeJ);
        visu.setVisible(true);
    }

    private void SelectItemActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
        SelectionJoueursDlg selec = new SelectionJoueursDlg(this, true, listeJ);
        selec.setVisible(true);
        this.joueur1 = listeJ.rechJoueur(selec.getJoueur1().getPseudo());
        this.joueur2 = listeJ.rechJoueur(selec.getJoueur2().getPseudo());
        afficheJoueur();
    }

    private void ClassementItemActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
        ClassementDlg cl = new ClassementDlg(this, true, listeJ, lp);
        cl.setVisible(true);
    }

    private void afficheCaseCourante() {
        if (this.caseCourante != null) {
            PPions.removeAll();
            int nbPions = this.nbPionsDepot;
            PPions.setLayout(new GridLayout(nbPions, 1));
            for (int k = 0; k < nbPions; k++) {
                JButton panPion = new JButton();
                int v = this.caseCourante.getValCase(k);

                switch (v) {
                    case 0 -> panPion.setBackground(Color.orange);
                    case 1 -> panPion.setBackground(Color.red);
                    case 2 -> panPion.setBackground(new Color(101, 51, 0));
                }

                PPions.add(panPion);
            }
        } else
            PPions.removeAll();
        this.PPions.validate();
        this.PPions.repaint();
        PPions.validate();
        this.PPions.repaint();

    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new P4p().setVisible(true);
            }
        });
    }

    private void BHActionPerformed(java.awt.event.ActionEvent evt) {
        traitementActionPerformed(evt);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem AddItem;
    private javax.swing.JMenuItem ClassementItem;
    private javax.swing.JMenuItem ExitItem;
    private javax.swing.JLabel GaletLabel;
    private javax.swing.JPanel GaletPanel;
    private javax.swing.JMenu GameMenu;
    private javax.swing.JButton Img1;
    private javax.swing.JButton Img2;
    private javax.swing.JLabel JLabelPseudo1;
    private javax.swing.JLabel JLabelPseudo2;
    private javax.swing.JMenuBar MenuBar;
    private javax.swing.JTextField Message;
    private javax.swing.JPanel MessagePanel;
    private javax.swing.JPanel PCentre;
    private javax.swing.JPanel PPions;
    private javax.swing.JMenu PlayerMenu;
    private javax.swing.JPanel PlayerPanel;
    private javax.swing.JMenuItem ReplayItem;
    private javax.swing.JMenuItem ScoreItem;
    private javax.swing.JMenuItem SelectItem;
    private javax.swing.JMenu StatsMenu;
    private javax.swing.JMenuItem VisuItem;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    // End of variables declaration//GEN-END:variables
}

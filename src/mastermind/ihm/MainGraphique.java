/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.ihm;
import javax.swing.SwingUtilities;
import javax.swing.JOptionPane;
import javax.swing.*;
import java.awt.GridLayout;
import mastermind.modele.Combinaison;
import mastermind.modele.Partie;
public class MainGraphique {
    public static void main(String[] args) {
        /*javax.swing.SwingUtilities.invokeLater(() -> new FenetreJeu().setVisible(true));*/
        
        
    /*PionGraphique pion = new PionGraphique();

    pion.afficher("J");
    JOptionPane.showMessageDialog(null, pion);

    pion.afficher("");
    JOptionPane.showMessageDialog(null, pion);
*/
    /*Combinaison secret = new Combinaison("RBRV");
    Partie partie = new Partie(secret);

    partie.proposer("JJOO");

    LigneGraphique ligne1 = new LigneGraphique(1);
    ligne1.afficher(partie.getEssai(0));

    LigneGraphique ligne2 = new LigneGraphique(2);
    ligne2.afficher(null);

    JPanel panneau = new JPanel(new GridLayout(2, 1, 0, 5));
    panneau.add(ligne1);
    panneau.add(ligne2);

    JOptionPane.showMessageDialog(null, panneau);*/
    
    boolean demo = args.length > 0 && "-demo".equals(args[0]);

    SwingUtilities.invokeLater(
        () -> new FenetreJeu(demo).setVisible(true));
}
 
   
}

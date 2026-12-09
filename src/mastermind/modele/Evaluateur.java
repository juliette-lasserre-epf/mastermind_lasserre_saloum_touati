/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;
import mastermind.modele.Resultat;
import mastermind.modele.Combinaison;
import java.util.Arrays;

/**
 *
 * @author jujul_e4rg6ww
 */
public class Evaluateur {
     public static Resultat evaluer(Combinaison secret, Combinaison proposition){
         String s = secret.getCode();
         String p = proposition.getCode();
         int bienPlaces = 0;
         int malPlaces = 0;
         int[] resteSecret = new int[6];
         int[] resteProposition = new int[6];
         
         // Premier passage : compter les BP
         for (int i = 0; i < 4; i++) {
             if (s.charAt(i) == p.charAt(i)) {
                 bienPlaces++;
             }else{
                 int indiceS = Combinaison.COULEURS.indexOf(s.charAt(i));
                 int indiceP = Combinaison.COULEURS.indexOf(p.charAt(i));
                 resteSecret[indiceS]++;
                 resteProposition[indiceP]++;
             }
         }
         //temporaire pour le premier passage
         System.out.println("BP = " + bienPlaces);
         System.out.println("Secret restant : " + Arrays.toString(resteSecret));
         System.out.println("Proposition restante : " + Arrays.toString(resteProposition));
         
         //Deuxième passage 
         for (int i = 0; i < 6; i++) {
             malPlaces += Math.min(resteSecret[i], resteProposition[i]);
         }

         return new Resultat(bienPlaces, malPlaces);
     }
}

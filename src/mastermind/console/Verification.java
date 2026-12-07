/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.console;

import java.util.Random;
public class Verification {
    public static void main(String[] args){
        //Test 1 : verificztion des couleurs
        System.out.println(Combinaison.COULEURS.charAt(0));
        System.out.println(Combinaison.COULEURS.charAt(5));
        
        System.out.println(Combinaison.COULEURS.indexOf("B"));
        System.out.println(Combinaison.COULEURS.indexOf("M"));
        System.out.println(Combinaison.COULEURS.indexOf("X"));
        
        // TEST 2 : Vérifier les saisies
        System.out.println(Combinaison.estValide("r b r v"));
        System.out.println(Combinaison.estValide("RRRR"));
        System.out.println(Combinaison.estValide("RBR"));
        System.out.println(Combinaison.estValide("RBRVX"));
        System.out.println(Combinaison.estValide("R ?RV"));
        System.out.println(Combinaison.estValide(""));
        
        // TEST 3 : Lire les positions
        String code = Combinaison.normaliser("r b r v");
        Combinaison c = new Combinaison(code);
        for (int i = 0; i < 4; i++) {
            System.out.println(c.couleurA(i));
        }
        
         // TEST 4 : Tirer une combinaison aléatoire
         Random hasard1 = new Random(12);
         Random hasard2 = new Random(12);
         Combinaison c1 = Combinaison.tirer(hasard1);
         Combinaison c2 = Combinaison.tirer(hasard2);
         System.out.println(c1.getCode().equals(c2.getCode()));
         System.out.println(Combinaison.estValide(c1.getCode()));
    }
    
}

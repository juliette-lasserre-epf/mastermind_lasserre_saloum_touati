/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.console;
import mastermind.modele.Essai;
import java.util.ArrayList;
import mastermind.modele.*;

public class MainConsole {
    public static void main(String[] args) {
        
        //Créer le secret
        Combinaison secret = new Combinaison("RBRV");

        //Créer la liste historique
        ArrayList<Essai> historique = new ArrayList<>();

        //Préparer les trois propositions
        String[] propositions = {"JJOO", "RRRR", "BRRR"};

        //Évaluer et ajouter les trois essais
        for (int i = 0; i < propositions.length; i++) {

            Combinaison proposition =new Combinaison(propositions[i]);
            Resultat resultat =Evaluateur.evaluer(secret, proposition);
            Essai essai = new Essai(proposition, resultat);
            historique.add(essai);
        }
        //Teste avancée
        Essai deuxiemeEssai = historique.get(1);
        System.out.println("=== DEUXIEME ESSAI ===");
        System.out.println("Proposition : " +deuxiemeEssai.getProposition().getCode());
        System.out.println("Résultat : " +deuxiemeEssai.getResultat().getBienPlaces() + " BP / " +deuxiemeEssai.getResultat().getMalPlaces() + " MP");
        //Afficher les 10 lignes
        System.out.println("Essai Proposition BP MP");
        for (int i = 0; i < 10; i++) {
            if (i < historique.size()) {
                afficherLigne(i + 1, historique.get(i));
            }else{
                afficherLigne(i + 1, null);
            }
        }
    }
    public static void afficherLigne(int numero,Essai essai){
        System.out.print(numero + " ");

        if (essai != null) {

            String code = essai.getProposition().getCode();

            for (int i = 0; i < 4; i++) {
                System.out.print(code.charAt(i) + " ");
            }

            System.out.print(essai.getResultat().getBienPlaces() + " ");
            System.out.println(essai.getResultat().getMalPlaces());

        } else {

            System.out.println(". . . . – –");
        }
    }    
}  


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

import mastermind.modele.Evaluateur;
import mastermind.modele.Resultat;
import mastermind.modele.Combinaison;
import java.util.Random;
import java.util.ArrayList;
public class Verification {
    public static void main(String[] args){
        /*//Test 1 : verificztion des couleurs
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
         
         //TEST EVALUATEUR
         Combinaison secret = new Combinaison("RBRV");
         Combinaison proposition = new Combinaison("BRRR");
         Evaluateur.evaluer(secret, proposition);
         
         //Test evaluateur 2
         Resultat r1 = Evaluateur.evaluer(new Combinaison("RBVJ"), new Combinaison("BBOO"));
         System.out.println(r1);
         
         Resultat r2 = Evaluateur.evaluer(new Combinaison("RBVJ"),new Combinaison("OBOO"));
         System.out.println(r2);
         
         Resultat r3 = Evaluateur.evaluer(new Combinaison("RBRV"),new Combinaison("BRVR"));
         System.out.println(r3);

        //Mettre l'évaluateur à l'épreuve 
        
        String[] secrets = {"RBRV","RBRV","RBRV","RBRV","RBRV","RBVJ","RRBB","RRRR","RBVJ"};
        String[] propositions = {"RBRV","JJOO","RRRR","BRRR","BRVR","BBOO","BBRR","RBBB","RBVM"};
        
        for (int i = 0; i < secrets.length; i++) {
            Combinaison secret = new Combinaison(secrets[i]);
            Combinaison proposition = new Combinaison(propositions[i]);
            Resultat resultat = Evaluateur.evaluer(secret, proposition);
            System.out.println(secrets[i] + " / " + propositions[i]+ " -> "+ resultat.getBienPlaces() + " BP / "+ resultat.getMalPlaces() + " MP");
        }
        //Teste 2
        Combinaison secret = new Combinaison("RBRV");
        String[] essais = {"BRRR", "JJOO", "BRRR"};
        for(int i = 0; i < essais.length; i++) {
           Combinaison proposition = new Combinaison(essais[i]);
           Resultat resultat = Evaluateur.evaluer(secret, proposition);
           System.out.println("(" +resultat.getBienPlaces() + ","+ resultat.getMalPlaces() + ")");
        }
        //Résultat impossible pour 3BP et 1 MP, après avoir trouvé 3 bien placé, il ne reste plus qu'une seul position à tester
        */
        // Secret fixe
Combinaison secret = new Combinaison("RBRV");

// Liste qui va contenir les essais
ArrayList<Essai> historique = new ArrayList<>();

// Les trois propositions
String[] propositions = {"JJOO", "RRRR", "BRRR"};

// Évaluer chaque proposition
for (int i = 0; i < propositions.length; i++) {

    Combinaison proposition = new Combinaison(propositions[i]);

    Resultat resultat = Evaluateur.evaluer(secret, proposition);

    Essai essai = new Essai(proposition, resultat);

    historique.add(essai);
}

// Relire l'historique
for (int i = 0; i < historique.size(); i++) {

    Essai essai = historique.get(i);

    System.out.println("Proposition : " + essai.getProposition().getCode());

    System.out.println(
        "Résultat : "
        + essai.getResultat().getBienPlaces() + " BP / "
        + essai.getResultat().getMalPlaces() + " MP"
    );
}
    } 
}

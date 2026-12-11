/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.console;
import mastermind.modele.Essai;
import java.util.ArrayList;
import mastermind.modele.*;
import java.util.Scanner;
import java.util.Random;


public class MainConsole {
    public static void main(String[] args) {
        /*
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
        //Proteger le compteur 
        Partie partie = new Partie(new Combinaison("RBRV"));
        System.out.println("Secret public : " + partie.getSecretPublic());
        boolean retour1 = partie.proposer("XYZ");
        System.out.println("Première saisie : " + retour1+ " / " + partie.getNombreEssais());
        
        boolean retour2 = partie.proposer("b r r r");
        System.out.println("Deuxième saisie : " + retour2+ " / " + partie.getNombreEssais());
        
        Essai premier = partie.getEssai(0);
        System.out.println(premier.getProposition().getCode() + " / "+ premier.getResultat().getBienPlaces() + " / " + premier.getResultat().getMalPlaces());
        
        //Gagner au dixième essai
        Partie partie2 = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 9; i++) {
            partie2.proposer("JJOO");
        }
        partie2.proposer("RBRV");
        System.out.println("Etat : " + partie2.getEtat());
        System.out.println("Nombre d'essais : " + partie2.getNombreEssais());
        System.out.println("Secret révélé : " + partie2.getSecretPublic());

        boolean retour3 = partie2.proposer("JJOO");
        System.out.println("Nouvelle proposition acceptée : " + retour3);
        System.out.println("Nombre d'essais : " + partie2.getNombreEssais());
        
        Essai dernier = partie2.getEssai(9);
        System.out.println(dernier.getProposition().getCode() + " / "+ dernier.getResultat().getBienPlaces() + " / " + dernier.getResultat().getMalPlaces());
        
        //Plus d'essai
        Partie partie3 = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 10; i++) {
            partie3.proposer("JJOO");
        }
        System.out.println("Etat : " + partie3.getEtat());
        System.out.println("Nombre d'essais : " + partie3.getNombreEssais());
        System.out.println("Secret révélé : " + partie3.getSecretPublic());
        
        Essai premierEssai = partie3.getEssai(0);
        System.out.println("Premier essai : "+ premierEssai.getProposition().getCode() + " / "+ premierEssai.getResultat().getBienPlaces() + " / "+ premierEssai.getResultat().getMalPlaces());
        Essai dernierEssai = partie3.getEssai(9);
        
        System.out.println("Dernier essai : "+ dernierEssai.getProposition().getCode() + " / "+ dernierEssai.getResultat().getBienPlaces() + " / "+ dernierEssai.getResultat().getMalPlaces());
*/
        // Choisir le secret
        Combinaison secret;

        if (args.length > 0 && args[0].equals("-demo")) {
            secret = new Combinaison("RBRV");
        } else {
            secret = Combinaison.tirer(new Random());
        }

        // Créer une seule partie et un seul Scanner
        Partie partie = new Partie(secret);
        Scanner clavier = new Scanner(System.in);

        // Boucle principale du jeu
        while (true) {

            // Afficher le plateau
            afficherPlateau(partie);

            System.out.println("Essais utilisés : " + partie.getNombreEssais() + "/10");

            // Vérifier si la partie est terminée
            if (!partie.getEtat().equals("en cours")) {

                if (partie.getEtat().equals("gagnee")) {
                    System.out.println("Bravo ! Vous avez gagné !");
                } else {
                    System.out.println("Partie perdue !");
                }

            System.out.println("Le secret était : " + partie.getSecretPublic());
            break;
            }
            // Demander une proposition
            System.out.println("Couleurs possibles : R B V J O M");
            System.out.print("Entrez quatre couleurs : ");

           // Vérifier si l'entrée existe encore
           if (!clavier.hasNextLine()) {
            System.out.println("\nFin de la saisie. Au revoir !");
            break;
            }

            String saisie = clavier.nextLine();

           // Envoyer la proposition à Partie
            boolean acceptee = partie.proposer(saisie);

           // Gérer une saisie invalide
            if (!acceptee) {
               System.out.println("Entrez quatre couleurs parmi R, B, V, J, O, M");
            }
        }

        clavier.close();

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
    public static void afficherPlateau(Partie partie) {
        System.out.println();
        System.out.println("Essai   Proposition   BP   MP");
        for (int i = 0; i < 10; i++) {
            if (i < partie.getNombreEssais()) {
                afficherLigne(i + 1, partie.getEssai(i));
            }else{
                afficherLigne(i + 1, null); 
            }
        }
        System.out.println();
    }
 

    
    
}  


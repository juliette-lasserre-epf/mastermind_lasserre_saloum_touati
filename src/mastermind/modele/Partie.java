/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;
import java.util.ArrayList;

public class Partie {
    
    private final Combinaison secret;
    private final ArrayList<Essai> historique;
    private String etat;

    public static final int MAX_ESSAIS = 10;

    public Partie(Combinaison secret) {
        this.secret = secret;
        this.historique = new ArrayList<>();
        this.etat = "en cours";
    }
    
    //on reprend l'historique
    public int getNombreEssais() {
        return historique.size();
    }

    public Essai getEssai(int i) {
        return historique.get(i);
    }

    public String getEtat() {
        return etat;
    }
    // Afficher le secret uniquement lorsque la partie est terminée
    public String getSecretPublic() {
        if (etat.equals("en cours")) {
            return "????";
        }

        return secret.getCode();
    }
    
    public boolean proposer(String saisie) {
        
        //Partie terminé
        if (!etat.equals("en cours")) {
            return false;
        }
        // Saisie valide
        if (!Combinaison.estValide(saisie)) {
            return false;
        }
        // Normaliser saisie
        String code = Combinaison.normaliser(saisie);
        Combinaison proposition = new Combinaison(code);

        // Évaluer la proposition
        Resultat resultat = Evaluateur.evaluer(secret, proposition);

        // Enregistrer l'essai
        Essai essai = new Essai(proposition, resultat);
        historique.add(essai);

        // Vérifier la victoire
        if (resultat.getBienPlaces() == 4) {
            etat = "gagnee";
        }
        // Vérifier la défaite
        else if (historique.size() == MAX_ESSAIS) {
            etat = "perdue";
        }

        return true;
    }
    /*public boolean estTerminee() {
        return !etat.equals("en cours");
    }

    public String getSecretRevele() {

        if (estTerminee()) {
            return secret.getCode();
        }

        return "? ? ? ?";
    }
    */
}

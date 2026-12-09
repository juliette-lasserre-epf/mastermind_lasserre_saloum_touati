/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;
import java.util.ArrayList;

public class Partie {
    
    private final Combinaison secret;
    private final ArrayList<Essai> essais;
    private String etat;

    public static final int MAX_ESSAIS = 10;

    public Partie(Combinaison secret) {
        this.secret = secret;
        this.essais = new ArrayList<>();
        this.etat = "en cours";
    }

    public boolean proposer(String saisie) {

        // Refuser si la partie est terminée
        if (estTerminee()) {
            return false;
        }

        // Vérifier la proposition
        if (!Combinaison.estValide(saisie)) {
            return false;
        }

        // Normaliser et construire la combinaison
        String code = Combinaison.normaliser(saisie);
        Combinaison proposition = new Combinaison(code);

        // Évaluer la proposition
        Resultat resultat =
            Evaluateur.evaluer(secret, proposition);

        // Enregistrer l'essai
        Essai essai = new Essai(proposition, resultat);
        essais.add(essai);

        // Vérifier la victoire
        if (resultat.getBienPlaces() == 4) {
            etat = "gagnee";
        }
        // Vérifier la défaite
        else if (essais.size() == MAX_ESSAIS) {
            etat = "perdue";
        }

        return true;
    }

    public int getNombreEssais() {
        return essais.size();
    }

    public Essai getEssai(int i) {
        return essais.get(i);
    }

    public String getEtat() {
        return etat;
    }

    public boolean estTerminee() {
        return !etat.equals("en cours");
    }

    public String getSecretRevele() {

        if (estTerminee()) {
            return secret.getCode();
        }

        return "? ? ? ?";
    }
    
}

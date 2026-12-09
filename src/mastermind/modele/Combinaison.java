/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;
import java.util.Random;

public class Combinaison {
    
    private final String code;
    public static final String COULEURS = "RBVJOM";
    public Combinaison(String code){
        this.code = code;
    }
    public String getCode(){
        return code;
    }
    public String couleurA(int position){
        return String.valueOf(code.charAt(position));
    }
    public static String normaliser(String saisie){
        if (saisie == null){
            return "";
        }
        return saisie.replace(" ","").toUpperCase();
    }
    public static boolean estValide(String saisie){
        String code = normaliser(saisie);
        if (code.length()!=4){
            return false;
        }
        for (int i=0; i<4; i++){
            if (COULEURS.indexOf(code.charAt(i)) ==-1){
                return false;
            }
        }
        return true;
    }
    public static Combinaison tirer(Random hasard){
        String code = "";
        for(int i=0; i<4; i++){
            int position = hasard.nextInt(COULEURS.length());
            code += COULEURS.charAt(position);
        }
        return new Combinaison(code);
    }
}
    
    

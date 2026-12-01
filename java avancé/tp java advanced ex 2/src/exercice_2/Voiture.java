package exercice_2;

import java.util.Date;

public class Voiture extends Vehicule{
    public String modele;
    public String annee;

    Voiture(String nom,Double prix,String modele,String annee){
        super(nom,prix);
        this.modele = modele;
        this.annee = annee;
    }

    public void emettreSon(){
        System.out.println("La voiture vrombit");
    }

    public void afficherInformations(){
        System.out.println("Voiture // Nom : "+nom+" Prix : "+prix+" modele : "+modele+" annee : "+annee);
    }

}

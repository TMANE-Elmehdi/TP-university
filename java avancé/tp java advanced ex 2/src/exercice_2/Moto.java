package exercice_2;

public class Moto extends Vehicule{

    public String marque;
    public String puissance;


    Moto(String nom,Double prix,String marque,String puissance){
        super(nom,prix);
        this.marque = marque;
        this.puissance = puissance;
    }

    public void emettreSon(){
        System.out.println("La moto rugit");
    }

    public void afficherInformations(){
        System.out.println("Moto // Nom : "+nom+" Prix : "+prix+" modele : "+marque+" annee : "+puissance);
    }


}

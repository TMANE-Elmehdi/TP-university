package exercice_2;

public class Avion extends Vehicule{
    public String compagnie;
    public String vitesseMax;


    Avion(String nom,Double prix,String compagnie,String vitesseMax){
        super(nom,prix);
        this.compagnie = compagnie;
        this.vitesseMax = vitesseMax;
    }

    public void emettreSon(){
        System.out.println("L'avion fait un bruit de moteur puissant");
    }

    public void afficherInformations(){
        System.out.println("Avion // Nom : "+nom+" Prix : "+prix+" compagnie : "+compagnie+" vitesseMax : "+vitesseMax);
    }

}

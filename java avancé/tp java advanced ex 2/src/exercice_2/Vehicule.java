package exercice_2;

public class Vehicule {
    protected String nom;
    protected Double prix;

            Vehicule(String nom,Double prix){
        this.nom = nom;
        this.prix = prix;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrix(Double prix) {
        this.prix = prix;
    }

    public String getNom() {
        return nom;
    }

    public Double getPrix() {
        return prix;
    }

    public void emettreSon(){
        System.out.println("Le véhicule émet un son inconnu.");
    }

    public void afficherInformations(){
        System.out.println("Nom : "+nom+" Prix : "+prix);
    }
}

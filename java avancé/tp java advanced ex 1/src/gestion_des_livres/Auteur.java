package gestion_des_livres;

import java.util.Enumeration;

public class Auteur extends Personne {
    private String nuAuteur;
    Auteur(String nom,String prenom,String email,String tel, int age,String nuAuteur){
        super(nom,prenom,email,tel,age);
        this.nuAuteur= nuAuteur;
    }

    public  String toString(){
        return nom+" "+prenom+" "+email+" "+tel+" "+age+" "+nuAuteur;
    }

    public String getNuAuteur() {
        return nuAuteur;
    }

    public void setNuAuteur(String nuAuteur) {
        this.nuAuteur = nuAuteur;
    }
}

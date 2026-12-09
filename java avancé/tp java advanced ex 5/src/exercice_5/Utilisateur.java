package exercice_5;

public class Utilisateur {
    private String nom;

    Utilisateur(String nom){
        this.nom = nom;
    }

    public void emprunterObjet(Empruntable objet){
        objet.emprunter();
    }

    public void retournerObjet(Empruntable objet){
        objet.retourner();
    }
}

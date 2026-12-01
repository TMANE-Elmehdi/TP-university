package gestion_des_livres;

public class Livre {
    private int ISBN;
    private String titre;
    private String auteur;


    Livre(int ISBN,String titre, String auteur){
        this.ISBN = ISBN;
        this.titre = titre;
        this.auteur = auteur;
    }

    public void setISBN(int ISBN) {
        this.ISBN = ISBN;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public int getISBN() {
        return ISBN;
    }

    public String getAuteur() {
        return auteur;
    }

    public String getTitre() {
        return titre;
    }

    public String toString(){
        return ISBN+" "+auteur+" "+titre;
    }
}

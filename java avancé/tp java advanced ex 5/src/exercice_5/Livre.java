package exercice_5;

public class Livre implements Empruntable{
    private String titre;
    private String auteur;
    private Boolean emp;

    Livre(){}

    Livre(String titre,String auteur,Boolean emp){
        this.titre = titre;
        this.auteur = auteur;
        this.emp = emp;
    }

    @Override
    public void emprunter(){
        this.emp = Boolean.TRUE;
        System.out.println(titre+" "+auteur+" "+emp);
    }

    @Override
    public void retourner(){
        this.emp = Boolean.FALSE;
        System.out.println(titre+" "+auteur+" "+emp);
    }
    @Override
    public void afficherData(){
        System.out.println(titre+" "+auteur+" "+emp);
    }
}

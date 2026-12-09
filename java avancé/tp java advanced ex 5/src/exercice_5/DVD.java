package exercice_5;

public class DVD implements Empruntable{
    private String titre;
    private String realisateur;
    private Boolean emp;


    DVD(){}

    DVD(String titre,String realisateur, Boolean emp){
        this.titre = titre;
        this.realisateur = realisateur;
        this.emp = emp;
    }

    @Override
    public void emprunter(){
        this.emp = Boolean.TRUE;
        System.out.println(titre+" "+realisateur+" "+emp);
    }

    @Override
    public void retourner(){
        this.emp = Boolean.FALSE;
        System.out.println(titre+" "+realisateur+" "+emp);
    }

    @Override
    public void afficherData(){
        System.out.println(titre+" "+realisateur+" "+emp);
    }
}

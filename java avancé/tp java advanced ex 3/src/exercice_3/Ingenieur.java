package exercice_3;

public class Ingenieur extends Employee {
    private String specialite;
    Ingenieur(String nom,String prenom,String email,String telephone,Double salaire,String specialite){
        super(nom,prenom,email,telephone,salaire);
        this.specialite=specialite;

    }

    public Double calculerSalaire(){
        return salaire*0.15;
    }


    public String afficherDonnees(){
        return nom+' '+prenom+' '+email+' '+telephone+' '+specialite+" salaire sans augmentation: "+ salaire+ "salaire avec augmentation: "+this.calculerSalaire();
    }
}

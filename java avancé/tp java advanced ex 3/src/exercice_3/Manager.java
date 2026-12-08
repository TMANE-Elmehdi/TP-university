package exercice_3;

public class Manager extends Employee {
    private String service;

    public Manager(String nom, String prenom, String email, String telephone, Double salaire, String service) {
        super(nom, prenom, email, telephone, salaire);
        this.service = service;
    }

    public Double calculerSalaire(){
        return salaire*.2;
    }

    public String afficherDonnees(){
        return nom+' '+prenom+' '+email+' '+telephone+' '+service+" salaire sans augmentation: "+ salaire+ "salaire avec augmentation: "+this.calculerSalaire();
    }
}

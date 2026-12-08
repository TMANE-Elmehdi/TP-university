package exercice_3;

public abstract class Employee {
    protected String nom;
    protected String prenom;
    protected String email;
    protected String telephone;
    protected Double salaire;


    Employee(){}

    Employee(String nom,String prenom,String email,String telephone,Double salaire){
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.salaire = salaire;
    }



    public abstract Double calculerSalaire();
    public abstract String afficherDonnees();
}

package exercice_4;

public abstract class Figure {
    protected String nom;

    Figure(){}

    Figure(String nom){
        this.nom = nom;
    }

    public abstract Double calculerAire();
    public abstract Double calculerPerimetre();
    public abstract String afficherDetails();
}

package exercice_4;

public class Rectangle extends Figure{
    private Double langueur;
    private Double largeur;

    Rectangle(String nom, Double langueur, Double largeur){
        super(nom);
        this.langueur = langueur;
        this.largeur = largeur;
    }


    public Double calculerAire(){
        return langueur*largeur;
    }

    public Double calculerPerimetre(){
        return 2*(langueur+largeur);
    }

    public String afficherDetails(){
        return "nom : "+nom+" aire : "+this.calculerAire()+" perimetre : "+this.calculerPerimetre();
    }
}

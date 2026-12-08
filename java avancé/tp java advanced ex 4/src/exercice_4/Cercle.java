package exercice_4;

public class Cercle extends Figure{
    private Double rayon;
    private static final Double pi=Math.PI;

    Cercle(String nom, Double rayon){
        super(nom);
        this.rayon = rayon;
    }

    public Double calculerAire(){
        return pi*Math.pow(rayon,2);
    }

    public Double calculerPerimetre(){
        return 2*pi*rayon;
    }

    public String afficherDetails(){
       return "nom : "+nom+" aire : "+this.calculerAire()+" perimetre : "+this.calculerPerimetre();
    }
}

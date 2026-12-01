package exercice_2;

public class Mindex {
    public static void main(String[] args) {
        Avion av = new Avion("Boeing 787 Dreamliner", 248000000.0, "Royal Air Maroc", "954 km/h");
        Moto mt = new Moto("MT-07", 85000.0, "Yamaha", "73 ch");
        Voiture vt = new Voiture("Tesla", 450000.0, "Model 3", "2025");

        av.emettreSon();
        mt.emettreSon();
        vt.emettreSon();

        av.afficherInformations();
        mt.afficherInformations();
        vt.afficherInformations();
    }
}

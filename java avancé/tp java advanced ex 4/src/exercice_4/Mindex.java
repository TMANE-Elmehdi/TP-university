package exercice_4;

public class Mindex {
    public static void main(String[] args) {
        Cercle c1 = new Cercle("C1",5.00);
        Rectangle r1 = new Rectangle("R1",4.00,5.00);

        System.out.println(c1.afficherDetails());
        System.out.println(r1.afficherDetails());
    }
}

package exercice_3;

public class Mindex {
    public static void main(String[] args) {
        Ingenieur in = new Ingenieur("tmane","mehdi","test@gmail.comm","0000000008",30000.00, "big data");
        Manager man = new Manager("test","test","test2@gmail.comm","0000000004",20000.00, "service");


        System.out.println(in.afficherDonnees());
        System.out.println(man.afficherDonnees());
    }
}

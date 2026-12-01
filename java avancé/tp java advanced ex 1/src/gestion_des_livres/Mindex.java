package gestion_des_livres;

public class Mindex {
    public static void main(String[] args) {
        Adherent ad1 = new Adherent("tmane","elmehdi","test@gmail.com", "0811111111",22, "1");
        Auteur aut1 = new Auteur("test","test","test2@gmail.com", "0822222222",44, "1");
        Livre lv1 = new Livre(12,"JAVA","someone");

        System.out.println(ad1);
        System.out.println(aut1);
        System.out.println(lv1);
    }
}

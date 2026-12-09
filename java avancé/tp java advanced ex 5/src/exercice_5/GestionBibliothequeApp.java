package exercice_5;

public class GestionBibliothequeApp {
    public static void main(String[] args) {
        Empruntable livre1 = new Livre("html","someone1",Boolean.FALSE);
        Empruntable livre2 = new Livre("css","someone2",Boolean.FALSE);

        Empruntable dvd1 = new DVD("DVD1","someone1",Boolean.FALSE);
        Empruntable dvd2 = new DVD("DVD2","someone2",Boolean.FALSE);

        Utilisateur user1 = new Utilisateur("Houssam");
        Utilisateur user2 = new Utilisateur("Anas");


        System.out.println("results after getting livre1 and dvd1");
        user1.emprunterObjet(livre1);
        livre2.afficherData();
        user2.emprunterObjet(dvd1);
        dvd2.afficherData();

        System.out.println("results after returning livre1 and dvd1");
        user1.retournerObjet(livre1);
        livre2.afficherData();
        user2.retournerObjet(dvd1);
        dvd2.afficherData();

    }
}

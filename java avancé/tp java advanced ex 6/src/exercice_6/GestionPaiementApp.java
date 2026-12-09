package exercice_6;

public class GestionPaiementApp {
    public static void main(String[] args) {
        CarteCredit carte = new CarteCredit(0.00, 0,"1");
        PayPal paypal = new PayPal(0.00, 0,"test@gmail.com");

        Commande c1 = new Commande(1000.00,carte);
        Commande c2 = new Commande(2000.00,paypal);

        c1.processPayment();
        c2.processPayment();

        carte.affihcerDataPaiement();
        paypal.affihcerDataPaiement();




    }
}

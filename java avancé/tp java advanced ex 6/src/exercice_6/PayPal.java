package exercice_6;

public class PayPal extends Paiement{

    private String email;

    PayPal(Double mantant, int numero_de_transaction,String email){
        super(mantant,numero_de_transaction);
        this.email = email;
    }

    public void effectuerPaiement(Double mantant_cmd){
        this.mantant = mantant_cmd;
        numero_de_transaction = numero_de_transaction+1;
        System.out.println("Paypal : a payment has been made");
    }

    public void affihcerDataPaiement(){
        System.out.println("mantant du paiement : "+mantant+" numero de transacton : "+numero_de_transaction+" email : "+email);
    }
}

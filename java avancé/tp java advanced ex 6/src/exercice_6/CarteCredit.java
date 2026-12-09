package exercice_6;

public class CarteCredit extends Paiement{

    private String numero_de_carte;

    CarteCredit(Double mantant, int numero_de_transaction, String numero_de_carte ){
        super(mantant,numero_de_transaction);
        this.numero_de_carte = numero_de_carte;
    }

    public void effectuerPaiement(Double mantant_cmd){
        mantant = mantant_cmd;
        numero_de_transaction = numero_de_transaction+1;
        System.out.println("Credit card : a payment has been made");
    }
    public void affihcerDataPaiement(){
        System.out.println("mantant du paiement : "+mantant+" numero de transacton : "+numero_de_transaction+" numero de carte : "+numero_de_carte);
    }
}

package exercice_6;

public abstract class Paiement {
    protected Double mantant;
    protected int numero_de_transaction;


    Paiement(Double mantant,int numero_de_transaction){
        this.mantant = mantant;
        this.numero_de_transaction = numero_de_transaction;
    }


    public abstract void effectuerPaiement(Double mantant);
    public abstract void affihcerDataPaiement();
}

package exercice_6;

public class Commande {
    private Double mantant_commande;
    private Paiement moyen_paiement;

    Commande(Double mantant_commande,Paiement moyen_paiement){
        this.mantant_commande = mantant_commande;
        this.moyen_paiement = moyen_paiement;
    }

    public void processPayment(){
        moyen_paiement.effectuerPaiement(mantant_commande);
    }
}

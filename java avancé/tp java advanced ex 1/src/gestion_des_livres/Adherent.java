package gestion_des_livres;

public class Adherent extends Personne{
    private  String numAdherent;

    Adherent(String nom,String prenom,String email,String tel,int age,String numAdherent){
        super(nom,prenom,email,tel,age);
        this.numAdherent = numAdherent;
    }

    public String toString(){
        return nom+" "+prenom+" "+email+" "+tel+" "+age+" "+numAdherent;
    }

    public void setNumAdherent(String numAdherent) {
        this.numAdherent = numAdherent;
    }

    public String getNumAdherent() {
        return numAdherent;
    }
}

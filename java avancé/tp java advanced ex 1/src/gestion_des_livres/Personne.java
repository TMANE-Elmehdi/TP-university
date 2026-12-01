package gestion_des_livres;

public class Personne {
    protected String nom;
    protected String prenom;
    protected String email;
    protected String tel;
    protected int age;



    Personne(String nom,String prenom,String email,String tel,int age){
        this.nom=nom;
        this.prenom=prenom;
        this.email=email;
        this.tel=tel;
        this.age=age;
    }


    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getNom() {
        return nom;
    }

    public int getAge() {
        return age;
    }

    public String getTel() {
        return tel;
    }

    public String getEmail() {
        return email;
    }

    public String getPrenom() {
        return prenom;
    }
}

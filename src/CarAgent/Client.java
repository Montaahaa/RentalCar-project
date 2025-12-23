package CarAgent;

public class Client {
    private int cin;
    private String noun;
    private String prenom;
    private String email;
    private int numTel;
    private String adress;

    public Client(int cin, String name, String prenom, String email, int numTel, String adress ) {
        this.cin = cin;
        this.noun = name;
        this.prenom = prenom;
        this.email = email;
        this.numTel = numTel;
        this.adress = adress;

    }

    Client() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public int getcin() {
        return cin;
    }
    public void setcin(int cin) {
        this.cin = cin;
    }
    public String getNom() {
        return noun;
    }
    public void setName(String nom) {
        this.noun = nom;
    }
    public String getPrenom() {
        return prenom;
    }
    public void setPrenom(String prenom) {
            this.prenom = prenom;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public int getnumTel() {
        return numTel;
    }
    public void setnumTel(int numTel) {
        this.numTel = numTel;
    }
    public String getAdresse() {
        return adress;
    }
    public void setAdresse(String adresse) {
        this.adress = adresse;
    }
    /*public String toString() {

            String str="--------------------------";
            str+= "cin: "+ +cin +"\n";
            str+= "Nome : "+nom + "\n";
            str+= "Prenom: "+prenom+ "\n";
            str+= "E-mail "+email + "\n";
            str+= "Numero de numTel: "+numTel+"\n";
            str+="Adresse: "+adresse+"/n";
            return str;

        }
    }*/

    void setCin(String cin) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    void setNoun(String noun) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    void setPrenoun(String prenoun) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    void setTel(String tel) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    void setAdress(String adress) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

}

import java.util.Date;

public class Produit {
    int id;
    String libelle;
    String marque;
    double prix;
    Date dateExpiration;

    public Produit(){

    }

    public Produit(int id, String libelle, String marque){
        this.id=id;
        this.libelle = libelle;
        this.marque=marque;
    }

    public Produit(int id, String libelle, String marque, double prix){
        this.id=id;
        this.libelle = libelle;
        this.marque=marque;
        this.prix = prix;
    }

    public void afficher(){
        System.out.println("{Id:"+this.id+",Libelle: "+this.libelle+",Marque: "+this.marque+", Prix: "+this.prix+"}");
    }

    @Override
    public String toString() {
        return "Produit{" +
                "id=" + id +
                ", libelle='" + libelle + '\'' +
                ", marque='" + marque + '\'' +
                ", prix=" + prix +
                ", dateExpiration=" + dateExpiration.toString() +
                '}';
    }
}

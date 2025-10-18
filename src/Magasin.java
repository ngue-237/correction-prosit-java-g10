import javax.swing.*;

public class Magasin
{
    private int id;
    private String adress;
    private int capacite;
    private Produit [] produits;
    private int nombreDeProduits;

    public Magasin( int id, String adress ){
        this.id = id;
        this.adress = adress;
        this.capacite = 5;
        this.produits = new Produit[capacite];
        this.nombreDeProduits = 0;


    }

    public void ajouteProduit(Produit p){
        if (nombreDeProduits <capacite) {
            produits[nombreDeProduits] = p;
            nombreDeProduits++;

            System.out.println(" Produit ajouté ");



    } else
            System.out.println(" impossible d'ajouté le produit ");


    }
    public void affiche (){
        System.out.println(" identifiant " + id );
        System.out.println( " adresse" + adress);
        System.out.println( " nombre du produit" + nombreDeProduits);


for (int i=0; i< nombreDeProduits ;i++){
    System.out.println( "Les  produits :" +produits[i]);


}
    }






}

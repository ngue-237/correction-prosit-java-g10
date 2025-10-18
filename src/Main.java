import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Produit p1 = new Produit();
        p1.id=2194;
        p1.libelle="Pc";
        p1.marque="HP";
        p1.prix=200000;
        p1.dateExpiration = new Date(2025,10,13);
        p1.afficher();
        //Affichage du produit p1 à l'aide de la méthode toString
        System.out.println(p1);
        //On peut remarquer que lorsqu'on utilise la méthode toString pour afficher les informations d'un produit on n'a pas besoin d'accéder à la méthode en passant par l'objet, on affiche directement le produit comme on affiche la valeur d'une simple variable
        Produit p2 = new Produit(1021,"Lait","Delice");
        p2.prix=0.7;
        p2.dateExpiration = new Date(2025,9,19);
        p2.afficher();
        System.out.println(p2);
        Produit p3 = new Produit(3250, "Tomate","Sicam",1.2);
        p3.afficher();
        p3.dateExpiration = new Date(2025,12,01);
        System.out.println(p3);


Magasin magasin = new Magasin(1, "tkc" );

magasin.ajouteProduit(p1);
magasin.ajouteProduit(p2);
magasin.affiche();
    }
 }
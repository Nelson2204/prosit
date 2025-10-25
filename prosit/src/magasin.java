import java.util.Date;
public class magasin {
    //déclaration des attributs
    private int id;
    private String adresse;
    private int capacite;
    private produits[] produits;
    private int nbrproduits;
    // Ajout des produits dans le tableau
    public void ajouterproduit(produits p){
    if(nbrproduits<5){
        produits[nbrproduits]=p;
        nbrproduits++;
        System.out.println("votre produit a été ajouté avec succès"+p);
    }
    }
    // methode pour afficher les infos du magasin
    public void afficherMagasin() {
        System.out.println("===== LES INFORMATIONS DU MAGASIN =====");
        System.out.println("Identifiant : " + id);
        System.out.println("Adresse : " + adresse);
        System.out.println("Capacité : " + capacite + " produits maximum");
        System.out.println("-----------------------------------");
    }


}

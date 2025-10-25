import java.util.Date;
public class produits {
    // declaration des variables
     private int id;
     private String nomProduits;
     private String marque;
     private Double prixProduits;
     private Date dateExpiration;
    // declararion d'un produit vide
    produits(){}
    // constructeurs avec paramètres
    public produits (int id,String nomProduits,String marque, Double prixProduits){
        this.id= id;
        this.nomProduits= nomProduits;
        this.marque= marque;
        this.prixProduits=prixProduits;
    }
    // Afficher les details d'un produit
    public void Afficher(){
        System.out.println("l'identifiant du produit :" + id);
        System.out.print("le nom du produit:"+ nomProduits);
        System.out.print("la marque du produit:"+ marque);
        System.out.print("le pris du produit :" +prixProduits);
        if (dateExpiration!=null){
            System.out.println("la date d'expiration est :" + dateExpiration);
        } else System.out.println(" la date d'expiration n'est pas mentionnée");
        System.out.println("--------------------------------");
    }
    // Methode setters pour modifier la valeur d'un attribut
    public void setId(){
        this.id= id;
    }
    public void setNomProduits(){
        this.nomProduits=nomProduits;
    }
    public void setMarque(){
        this.marque=marque;
    }
    public void setPrixProduits(){
        this.prixProduits=prixProduits;
    }
    public void setDateExpiration(){
        this.dateExpiration=dateExpiration;
    }
    // utilisation de la methode tostring (permet d'afficher un objet sous forme de texte)
    @Override
    public String toString() {
        return "produit{" +
                "id=" + id +
                ",nomProduits='" + nomProduits + '\'' +
                ",marque='" + marque + '\'' +
                ",prixProduits=" + prixProduits +
                ", dateExpiration=" + dateExpiration.toString() +
                '}';
    }
    // Nous avons reduit l'accès aux attributs



}

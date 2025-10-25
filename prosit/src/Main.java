//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Date;
public class Main {
    public static void main(String[] args) {
    // création d'un produit vide
    produits p1 = new produits();
    // creation des produits avec caractéristiques
        produits p2 = new produits(1021,"lait","delice",0.0);
        produits p3 = new produits(2510,"yaourt","vitalait",0.0);
        produits p4 = new produits(3250,"Tomate","sicam",1.2);
    // afficher les différents produits crées
        System.out.println("----LES PRODUITS CREES----");
        p2.Afficher();
        p3.Afficher();
        p4.Afficher();
    // Attribuons 0.700 comme étant le prix du lait et affichons
        p2.prixProduits=0.7;
        p2.dateExpiration = new Date(2025,12,01);
        p2.Afficher();
    // complement du prix sur p3, on suppose prix=0.8
        p3.prixProduits=0.8;
        p3.dateExpiration = new Date(2025,9,19);
        System.out.println("-----LES PRODUITS MODIFIER-----");
        p2.Afficher();
        p3.Afficher();
    // affichage avec la methode string, en appliquant l'instruction en dessous, je ne vois pas de différence
        System.out.println(p2);
        /*
        System.out.println("=== AFFICHAGE AVEC toString() ===");
        System.out.println(p2.toString());
        Nous n'avons aucun resultat
         */

    }
}
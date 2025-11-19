import java.util.ArrayList;
import java.util.List;

public class Commande {
    int id;
    List<Produit> produits;

      public Commande(int id){
          this.id = id;
          this.produits = new ArrayList<>();
      }

        public void ajouterProduit (Produit p){
          produits.add(p);
        }

    }

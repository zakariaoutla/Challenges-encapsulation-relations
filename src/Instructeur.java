import java.util.ArrayList;
import java.util.List;

public class Instructeur {
   private int id ;
   private String nom;
   private String specialisation;
   private List<Cours> coursEnseignes;

    public Instructeur(int id, String nom, String specialisation){
        this.id = id;
        this.nom = nom;
        this.specialisation = specialisation;
        this.coursEnseignes = new ArrayList<>();
    }

    public int getId(){
        return id = id;
    }
    public String getNom(){
        return nom = nom;
    }
    public String getSpecialisation(){
        return specialisation =specialisation;
    }

    public void ajouterCours(Cours c){
        coursEnseignes.add(c);

    }

    public void showCour(){
        System.out.println("Cours enseignés par " + getNom() + " (" + getSpecialisation() + ") :");
        for (Cours c : coursEnseignes) {
            c.afficherCours();
        }
    }

}

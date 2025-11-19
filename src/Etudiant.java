import java.util.ArrayList;
import java.util.List;

public class Etudiant {
   private int id;
   private String nom;
   private List<CourEtudiant> coursSuivis;

    public Etudiant(int id, String nom){
        this.id = id;
        this.nom = nom;
        this.coursSuivis =new ArrayList<>();
    }

    public int getId(){
        return id;
    }
    public String getNom(){
        return nom;
    }

    public void inscrire(CourEtudiant c){
        coursSuivis.add(c);
    }

    public void showCour(){

    }


}

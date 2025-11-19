import java.util.ArrayList;
import java.util.List;

public class CourEtudiant {
   private int id;
   private String titre;
   private List<Etudiant> inscrits;

    public CourEtudiant(int id, String titre){
        this.id = id;
        this.titre = titre;
        this.inscrits = new ArrayList<>();
    }

    public int getId(){
        return id;
    }
    public String getTitre(){
        return titre;
    }

    public void ajouterEtudiant(Etudiant e){
        inscrits.add(e);
    }

    public void showCour(){
        System.out.println("Cours enseignés par ");
        for (Etudiant e : inscrits) {

        }
    }




}

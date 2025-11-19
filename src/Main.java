//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        //Challenge 1: One-to-One : Passeport et Personne
         Personne p =new Personne("Zakaria", 26);
         Passeport pass = new Passeport(744664736, "Marocco", "07/10/2030");
         p.afficherInfos(pass);
         /////////////////////////////////

         //challenge 2 : One-to-Many : Instructeur et Cours
        Instructeur ins = new Instructeur(1, "Zakaria", "Devlopment");
        Cours c1 = new Cours(101, "Java", "Initiation au Java");
        Cours c2 = new Cours(102, "JavaScript", "Programmation JavaScript");
        Cours c3 = new Cours(103, "Web", "HTML, CSS, JS");

        ins.ajouterCours(c1);
        ins.ajouterCours(c2);
        ins.ajouterCours(c3);

        ins.showCour();



    }
    }
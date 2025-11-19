public class Personne {
    private String nom;
    private int age;
    private Passeport passeport;

    public Personne(String nom, int age){
        this.nom = nom;
        this.age = age;
    }


    public String getNom(){
        return nom;
    }
    public void setNom(String nom){
        this.nom =nom;
    }

    public int getAge(){
        return age;
    }

    public void setAge(int age){
        this.age = age;
    }


    public void afficherInfos(Passeport passeport){
        System.out.println("Nom : " + nom);
        System.out.println("Âge : " + age);
        System.out.println("Passeport : " + passeport);
    }
}

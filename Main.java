public class magassin {

    int id;
    String nom;
    String adresse;


    public magassin(int id, String nom, String adresse) {
        this.id = id;
        this.nom = nom;
        this.adresse = adresse;
    }

    public String toString() {
        return "magasin: " + nom + " | id: " + id + " | adresse: " + adresse;
    }

    public static void main(String[] args) {

        // création des magasins
        magassin m1 = new magassin(1, "carrefour", "centre-ville");
        magassin m2 = new magassin(2, "monoprix", "menzah 6");

        System.out.println("=== liste des magasins ===");
        System.out.println(m1);
        System.out.println(m2);
        System.out.println();

        // création des employés
        caisser c1 = new caisser(101, "ali", "ariana", 170, 1);
        caisser c2 = new caisser(102, "salah", "bizert", 180, 3);

        vendeur v1 = new vendeur(11, "med", "sousse", 15, 0.12);
        responsable r1 = new responsable(301, "mouna", "manouba", 170, 200);

        caisser c3 = new caisser(201, "hatem", "manzah 5", 150, 1);
        vendeur v2 = new vendeur(202, "nour", "ariana", 0, 0.25);
        vendeur v3 = new vendeur(203, "omar", "tunis", 0, 0.40);
        vendeur v4 = new vendeur(204, "maya", "tunis", 0, 0.15);
        responsable r2 = new responsable(205, "karim", "ariana", 200, 300);

        System.out.println("=== liste des employés ===");
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);

        System.out.println(v1);
        System.out.println(v2);
        System.out.println(v3);
        System.out.println(v4);

        System.out.println(r1);
        System.out.println(r2);

        System.out.println();
        System.out.println("=== salaires ===");
        System.out.println(c1.nom + " : " + c1.calculerSalaire() + " dt");
        System.out.println(c2.nom + " : " + c2.calculerSalaire() + " dt");
        System.out.println(c3.nom + " : " + c3.calculerSalaire() + " dt");

        System.out.println(v1.nom + " : " + v1.calculerSalaire() + " dt");
        System.out.println(v2.nom + " : " + v2.calculerSalaire() + " dt");
        System.out.println(v3.nom + " : " + v3.calculerSalaire() + " dt");
        System.out.println(v4.nom + " : " + v4.calculerSalaire() + " dt");

        System.out.println(r1.nom + " : " + r1.calculerSalaire() + " dt");
        System.out.println(r2.nom + " : " + r2.calculerSalaire() + " dt");
    }
}

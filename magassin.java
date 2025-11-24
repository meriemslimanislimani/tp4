public class magassin {

    int id;
    String nom;
    String adresse;

    // constructeur
    public magasin(int id, String nom, String adresse) {
        this.id = id;
        this.nom = nom;
        this.adresse = adresse;
    }

    public static void main(String[] args) {

        magassin m1 = new magassin(1, "carrefour", "centre-ville");
        magassin m2 = new magassin(2, "monoprix", "menzah 6");

        caisser c1 = new caisser(101, "ali", "ariana", 170, 1);
        caisser c2 = new caisser(102, "salah", "bizert", 180, 3);

        vendeur v1 = new vendeur(11, "med", "sousse", 15, 0.12);
        responsable r1 = new responsable(301, "mouna", "manouba", 170, 200);

        caisser c3 = new caisser(201, "hatem", "manzah 5", 150, 1);
        vendeur v2 = new vendeur(202, "nour", "ariana", 0, 0.25);
        vendeur v3 = new vendeur(203, "omar", "tunis", 0, 0.40);
        vendeur v4 = new vendeur(204, "maya", "tunis", 0, 0.15);
        responsable r2 = new responsable(205, "karim", "ariana", 200, 300);
    }
}

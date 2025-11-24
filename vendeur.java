public class vendeur extends employe {
    private double tauxDeVente;

    public vendeur(int id, String nom, String adresse, int nbrHeures, double tauxDeVente) {
        super(id, nom, adresse, nbrHeures);
        this.tauxDeVente = tauxDeVente;
    }

    @Override
    public double calculerSalaire() {
        return 450 * tauxDeVente;
    }

    public String toString() {
        return "Vendeur → " + super.toString() + ", Taux de vente: " + tauxDeVente;
    }
}

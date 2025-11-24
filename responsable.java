public class responsable extends employe {
    private double prime;

    public responsable(int id, String nom, String adresse, int nbrHeures, double prime) {
        super(id, nom, adresse, nbrHeures);
        this.prime = prime;
    }

    @Override
    public double calculerSalaire() {
        double salaire = nbrHeures * 10;
        if (nbrHeures > 160) {
            salaire += (nbrHeures - 160) * (10 * 0.20);
        }
        return salaire + prime;
    }

    public String toString() {
        return "Responsable → " + super.toString() + ", Prime: " + prime;
    }
}


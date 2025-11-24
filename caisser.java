public class caisser extends employe {

    private int numeroDeCaisse;

    public caisser(int id, String nom, String adresse, int nbrHeures, int numeroDeCaisse) {
        super(id, nom, adresse, nbrHeures);
        this.numeroDeCaisse = numeroDeCaisse;
    }

    @Override
    public double calculerSalaire() {
        double salaire = nbrHeures * 5;


        if (nbrHeures > 180) {
            int extra = nbrHeures - 180;
            salaire += extra * (5 * 0.15);
        }
        return salaire;
    }

    @Override
    public String toString() {
        return "Caissier → " + super.toString() + ", Caisse: " + numeroDeCaisse;
    }
}


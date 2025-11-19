class Villa extends ProprietePrivee {
    private boolean avecPiscine;

    public Villa(int id, Personne responsable, String adresse, double surface,
            int nbPieces, boolean avecPiscine) {
        super(id, responsable, adresse, surface, nbPieces);
        this.avecPiscine = avecPiscine;
    }

    public boolean isAvecPiscine() {
        return avecPiscine;
    }

    public void setAvecPiscine(boolean avecPiscine) {
        this.avecPiscine = avecPiscine;
    }

    public String toString() {
        return "Villa{" +
                super.toString() +
                ", avecPiscine=" + avecPiscine +
                '}';
    }

    public double calculImpot() {
        double impot = super.calculImpot();
        if (avecPiscine) {
            impot += 200;
        }
        return impot;
    }
}

class Appartement extends ProprietePrivee {
    private int numEtage;

    public Appartement(int id, Personne responsable, String adresse, double surface,
            int nbPieces, int numEtage) {
        super(id, responsable, adresse, surface, nbPieces);
        this.numEtage = numEtage;
    }

    public int getNumEtage() {
        return numEtage;
    }

    public void setNumEtage(int numEtage) {
        this.numEtage = numEtage;
    }

    public String toString() {
        return "Appartement{" +
                super.toString() +
                ", numEtage=" + numEtage +
                '}';
    }
}

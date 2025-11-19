public abstract class Propriete {
    private int id;
    private Personne responsable;
    private String adresse;
    private double surface;

    public Propriete(int id, Personne responsable, String adresse, double surface) {
        this.id = id;
        this.responsable = responsable;
        this.adresse = adresse;
        this.surface = surface;
    }

    public int getId() {
        return id;
    }

    public Personne getResponsable() {
        return responsable;
    }

    public String getAdresse() {
        return adresse;
    }

    public double getSurface() {
        return surface;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setResponsable(Personne responsable) {
        this.responsable = responsable;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public void setSurface(double surface) {
        this.surface = surface;
    }

    public String toString() {
        return "Propriete{" +
                "id=" + id +
                ", responsable=" + responsable +
                ", adresse='" + adresse + '\'' +
                ", surface=" + surface +
                '}';
    }

    public abstract double calculImpot();
}

public class LotissementPrivee extends Lotissement {

    public LotissementPrivee(int capacite) {
        super(capacite);
    }

    public boolean ajouter(Propriete p) {
        if (p instanceof ProprietePrivee) {
            return super.ajouter(p);
        }
        System.out.println("Erreur : Seules les propriétés privées sont acceptées dans ce lotissement.");
        return false;
    }

    public ProprietePrivee getProprieteByIndex(int i) {
        if (i >= 0 && i < nombre) {
            return (ProprietePrivee) tabProp[i];
        }
        return null;
    }

    public int getNbPieces() {
        int totalPieces = 0;
        for (int i = 0; i < nombre; i++) {
            totalPieces += ((ProprietePrivee) tabProp[i]).getNbPieces();
        }
        return totalPieces;
    }
}

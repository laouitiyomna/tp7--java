public class Fiscalite {
    public static void main(String[] args) {
        Personne p1 = new Personne(12345678, "Ben Ali", "Ahmed");
        Personne p2 = new Personne(87654321, "Trabelsi", "Fatma");
        Personne p3 = new Personne(11223344, "Hamdi", "Mohamed");

        Lotissement lotissement = new Lotissement(10);

        lotissement.ajouter(new ProprietePrivee(1, p1, "Corniche", 350, 4));
        lotissement.ajouter(new Villa(2, p2, "Dar Chaabane", 400, 6, true));
        Appartement appart = new Appartement(3, p2, "Hammamet", 1200, 8, 3);
        lotissement.ajouter(appart);
        lotissement.ajouter(new ProprieteProfessionnelle(4, p3, "Korba", 1000, 50, true));
        lotissement.ajouter(new ProprieteProfessionnelle(5, p1, "Bir Bouragba", 2500, 400, false));

        System.out.println("=== Liste des propriétés du lotissement ===");
        for (int i = 0; i < 5; i++) {
            Propriete prop = lotissement.getProprieteByIndex(i);
            System.out.println(prop);
            System.out.println("Impôts à payer : " + prop.calculImpot() + " DT");
            System.out.println("----------------------------------------");
        }

        System.out.println("\n=== Nombre total de pièces ===");
        System.out.println("Nombre total de pièces : " + lotissement.getNbPieces());

        System.out.println("\n=== Propriété privée avec le moins d'impôts ===");
        ProprietePrivee propMinImpot = null;
        double minImpot = Double.MAX_VALUE;

        for (int i = 0; i < 5; i++) {
            Propriete prop = lotissement.getProprieteByIndex(i);
            if (prop instanceof ProprietePrivee) {
                double impot = prop.calculImpot();
                if (impot < minImpot) {
                    minImpot = impot;
                    propMinImpot = (ProprietePrivee) prop;
                }
            }
        }

        if (propMinImpot != null) {
            System.out.println("Propriétaire : " + propMinImpot.getResponsable());
            System.out.println("Montant des impôts : " + minImpot + " DT");
        }

        System.out.println("\n=== Suppression de l'appartement de Hammamet ===");
        if (lotissement.supprimer(appart)) {
            System.out.println("Appartement supprimé avec succès.");
        }

        System.out.println("\n=== Liste des propriétés après suppression ===");
        lotissement.afficherProprietes();

        System.out.println("\n\n========================================");
        System.out.println("=== Test de LotissementPrivee ===");
        System.out.println("========================================");

        Lotissement lt = new LotissementPrivee(10);

        System.out.println("\n--- Ajout de propriétés privées ---");
        lt.ajouter(new ProprietePrivee(6, p1, "Sousse", 250, 3));
        lt.ajouter(new Villa(7, p2, "Nabeul", 500, 7, true));
        lt.ajouter(new Appartement(8, p3, "Tunis", 180, 4, 2));

        System.out.println("\n--- Tentative d'ajout d'une propriété professionnelle ---");
        lt.ajouter(new ProprieteProfessionnelle(9, p1, "Sfax", 800, 30, false));

        System.out.println("\n--- Affichage des propriétés du lotissement privé ---");
        lt.afficherProprietes();

        System.out.println("\n--- Nombre total de pièces ---");
        System.out.println("Nombre total de pièces : " + lt.getNbPieces());

        System.out.println("\n--- Test de getProprieteByIndex ---");
        ProprietePrivee prop = ((LotissementPrivee) lt).getProprieteByIndex(1);
        if (prop != null) {
            System.out.println("Propriété à l'indice 1 : " + prop);
            System.out.println("Impôts : " + prop.calculImpot() + " DT");
        }
    }
}

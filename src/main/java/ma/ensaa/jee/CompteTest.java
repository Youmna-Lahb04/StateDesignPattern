
package ma.ensaa.jee;

public class CompteTest {

    // Création et configuration du manager
    public static EtatTransitionManager creerManager() {

        return new EtatTransitionManager.Builder()

                .addTransition(
                        CompteNormal.class,
                        CompteDecouvert.class,
                        c -> c.getSolde() < 0
                )

                .addTransition(
                        CompteDecouvert.class,
                        CompteBloque.class,
                        c -> c.getSolde() < -500
                )

                .addTransition(
                        CompteDecouvert.class,
                        CompteNormal.class,
                        c -> c.getSolde() >= 0
                )

                .addTransition(
                        CompteBloque.class,
                        CompteNormal.class,
                        c -> c.getSolde() >= 0
                )

                .build();
    }
    public static void verifier(
            String description,
            double valeurObtenue,
            double valeurAttendue,
            String etatObtenu,
            String etatAttendu) {

        if (valeurObtenue == valeurAttendue
                && etatObtenu.equals(etatAttendu)) {

            System.out.println("[OK] " + description);

        } else {

            System.out.println("[ECHEC] " + description);
            System.out.println("Solde attendu : " + valeurAttendue);
            System.out.println("Solde obtenu : " + valeurObtenue);
            System.out.println("Etat attendu : " + etatAttendu);
            System.out.println("Etat obtenu : " + etatObtenu);
        }
    }

    public static void main(String[] args) {

        EtatTransitionManager manager;

        System.out.println("=================================");
        System.out.println(" TESTS DE LA CLASSE COMPTE");
        System.out.println("=================================");

        // TEST 1 : Dépôt simple
        manager = creerManager();

        Compte compte1 = new Compte(manager);
        compte1.deposer(1000);

        verifier(
                "Depot simple",
                compte1.getSolde(), 1000,
                compte1.getEtatName(), "CompteNormal"
        );

        // TEST 2 : Passage Normal vers Decouvert
        manager = creerManager();

        Compte compte2 = new Compte(manager);
        compte2.retirer(100);

        verifier(
                "Passage Normal vers Decouvert",
                compte2.getSolde(), -100,
                compte2.getEtatName(), "CompteDecouvert"
        );

        // TEST 3 : Passage Decouvert vers Bloque
        manager = creerManager();

        Compte compte3 = new Compte(manager);
        compte3.retirer(100);
        compte3.retirer(500);

        verifier(
                "Passage Decouvert vers Bloque",
                compte3.getSolde(), -600,
                compte3.getEtatName(), "CompteBloque"
        );

        // TEST 4 : Retour Decouvert vers Normal
        manager = creerManager();

        Compte compte4 = new Compte(manager);
        compte4.retirer(100);
        compte4.deposer(200);

        verifier(
                "Retour Decouvert vers Normal",
                compte4.getSolde(), 100,
                compte4.getEtatName(), "CompteNormal"
        );

        // TEST 5 : Retour Bloque vers Normal
        manager = creerManager();

        Compte compte5 = new Compte(manager);
        compte5.retirer(100);
        compte5.retirer(500);
        compte5.deposer(700);

        verifier(
                "Retour Bloque vers Normal",
                compte5.getSolde(), 100,
                compte5.getEtatName(), "CompteNormal"
        );

        // TEST 6 : Retrait interdit lorsque le compte est bloque
        manager = creerManager();

        Compte compte6 = new Compte(manager);
        compte6.retirer(100);
        compte6.retirer(500);

        double soldeAvant = compte6.getSolde();

        compte6.retirer(100);

        verifier(
                "Retrait interdit sur un compte bloque",
                compte6.getSolde(), soldeAvant,
                compte6.getEtatName(), "CompteBloque"
        );

        System.out.println("=================================");
        System.out.println(" FIN DES TESTS");
        System.out.println("=================================");
    }
}

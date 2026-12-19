package ma.ensaa.jee;

public class CompteDecouvert extends EtatCompte {

    @Override
    public void deposer(Compte compte, int montant) {
        compte.setSolde(compte.getSolde() + montant);
    }

    @Override
    public void retirer(Compte compte, int montant) {
        compte.setSolde(compte.getSolde() - montant);
    }
}

package ma.ensaa.jee;

public class Compte {
    private int solde;
    private EtatTransitionManager manager;
    private EtatCompte etatName;

    public Compte(int solde, EtatTransitionManager manager, EtatCompte etatName){
        this.solde = 0;
        this.manager = manager;
        this.etatName = new CompteNormal();
    }
    public Compte(EtatTransitionManager manager){
        this.manager = manager;
    }
    public int getSolde() {
        return solde;
    }
    public void setSolde(int solde) {
        this.solde = solde;
    }
    public EtatTransitionManager getManager() {
        return manager;
    }
    public String getEtatName() {
        return etatName.getClass().getName();
    }
    public void setEtatName(EtatCompte etatName) {
        this.etatName = etatName;
    }
    public void deposer(int montant) {
        etatName.deposer(this,montant);
        manager.verifierTransition(this);


    }
    public void retirer(int montant) {
        etatName.retirer(this,montant);
        manager.verifierTransition(this);

    }

}

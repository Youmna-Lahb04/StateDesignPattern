package ma.ensaa.jee;

public abstract class EtatCompte {
     public abstract void deposer(Compte compte,int montant);
     public abstract void retirer(Compte compte,int montant);
}

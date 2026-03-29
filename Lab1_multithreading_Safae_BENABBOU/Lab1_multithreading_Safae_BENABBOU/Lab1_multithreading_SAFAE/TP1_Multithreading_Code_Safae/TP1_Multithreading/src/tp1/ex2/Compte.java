package tp1.ex2;

public class Compte {
    private int solde = 1000;

    public void retirer(int montant) {
        solde = solde - montant;
    }

    public int getSolde() {
        return solde;
    }
}

package tp3;

import java.rmi.Naming;

public class ClientBanque {
    public static void main(String[] args) {
        try {
            IRemoteBanque banque = (IRemoteBanque) Naming.lookup("rmi://localhost:1099/banque");

            System.out.println("Nom du propriétaire du compte 1 : " + banque.getProprietaire(1));
            System.out.println("Solde du compte 1 : " + banque.getSolde(1));

            boolean retrait = banque.retirer(1, 1000);
            System.out.println("Retrait de 1000 du compte 1 : " + retrait);
            System.out.println("Nouveau solde du compte 1 : " + banque.getSolde(1));

            boolean transfert = banque.transferer(1, 2, 500);
            System.out.println("Transfert de 500 du compte 1 vers le compte 2 : " + transfert);

            System.out.println("Solde compte 1 : " + banque.getSolde(1));
            System.out.println("Solde compte 2 : " + banque.getSolde(2));

            Compte c = banque.getCompte(3);
            System.out.println("Compte 3 : " + c);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
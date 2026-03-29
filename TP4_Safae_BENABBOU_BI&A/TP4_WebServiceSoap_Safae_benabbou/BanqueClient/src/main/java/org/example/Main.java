package org.example;

import com.example.banqueclient.BanqueImpService;
import com.example.banqueclient.IBanque;

public class Main {
    public static void main(String[] args) throws Exception {
        BanqueImpService service = new BanqueImpService();
        IBanque port = service.getBanqueImpPort();

        double solde = port.consulterSolde(1);
        System.out.println("Solde initial : " + solde);

        double apresDepot = port.depot(1, 300);
        System.out.println("Après dépôt : " + apresDepot);

        double apresRetrait = port.retrait(1, 200);
        System.out.println("Après retrait : " + apresRetrait);

        System.out.println("Compte : " + port.getCompte(1).getId() + " / " + port.getCompte(1).getSolde());
    }
}

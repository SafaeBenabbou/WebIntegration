package org.example.ws;
import java.util.Date;
import javax.jws.WebService;
@WebService(endpointInterface = "org.example.ws.IBanque")
public class BanqueImp implements IBanque {
    private Compte compte = new Compte(1, 1000.0, new Date());
    @Override
    public double consulterSolde(int idCompte) {
        if (compte.getId() == idCompte) {
            return compte.getSolde();
        }
        return -1;
    }
    @Override
    public double depot(int idCompte, double montant) {
        if (compte.getId() == idCompte) {
            compte.setSolde(compte.getSolde() + montant);
            return compte.getSolde();
        }
        return -1;
    }
    @Override
    public double retrait(int idCompte, double montant) throws Exception {
        if (compte.getId() != idCompte) {
            return -1;
        }

        if (montant > compte.getSolde()) {
            throw new Exception("Solde insuffisant");
        }

        compte.setSolde(compte.getSolde() - montant);
        return compte.getSolde();
    }
    @Override
    public Compte getCompte(int idCompte) {
        if (compte.getId() == idCompte) {
            return compte;
        }
        return null;
    }
}
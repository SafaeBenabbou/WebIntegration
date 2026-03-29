package tp3;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;
import java.util.Map;

public class RemoteBanqueImpl extends UnicastRemoteObject implements IRemoteBanque {
    private static final long serialVersionUID = 1L;

    private Map<Integer, Compte> comptes;

    public RemoteBanqueImpl() throws RemoteException {
        super();
        comptes = new HashMap<>();
    }

    public void ajouterCompte(Compte c) {
        comptes.put(c.getId(), c);
    }

    @Override
    public double getSolde(int id) throws RemoteException {
        Compte c = comptes.get(id);
        if (c == null) {
            throw new RemoteException("Compte introuvable pour id = " + id);
        }
        return c.getSolde();
    }

    @Override
    public String getProprietaire(int id) throws RemoteException {
        Compte c = comptes.get(id);
        if (c == null) {
            throw new RemoteException("Compte introuvable pour id = " + id);
        }
        return c.getNom();
    }
    @Override
    public Compte getCompte(int id) throws RemoteException {
        Compte c = comptes.get(id);
        if (c == null) {
            throw new RemoteException("Compte introuvable pour id = " + id);
        }
        return c;
    }
    @Override
    public boolean retirer(int id, double montant) throws RemoteException {
        Compte c = comptes.get(id);
        if (c == null) {
            throw new RemoteException("Compte introuvable pour id = " + id);
        }
        if (montant <= 0) {
            return false;
        }
        if (c.getSolde() < montant) {
            return false;
        }
        c.setSolde(c.getSolde() - montant);
        return true;
    }
    @Override
    public boolean transferer(int idSource, int idDestination, double montant) throws RemoteException {
        Compte source = comptes.get(idSource);
        Compte destination = comptes.get(idDestination);

        if (source == null || destination == null) {
            throw new RemoteException("Un des comptes est introuvable");
        }
        if (montant <= 0) {
            return false;
        }
        if (source.getSolde() < montant) {
            return false;
        }
        source.setSolde(source.getSolde() - montant);
        destination.setSolde(destination.getSolde() + montant);
        return true;
    }
}
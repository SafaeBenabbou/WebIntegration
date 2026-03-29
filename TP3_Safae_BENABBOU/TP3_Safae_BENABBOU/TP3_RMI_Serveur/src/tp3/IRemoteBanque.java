package tp3;

import java.rmi.Remote;
import java.rmi.RemoteException;

interface IRemoteBanque extends Remote {
    double getSolde(int id) throws RemoteException;

    String getProprietaire(int id) throws RemoteException;

    Compte getCompte(int id) throws RemoteException;

    boolean retirer(int id, double montant) throws RemoteException;

    boolean transferer(int idSource, int idDestination, double montant) throws RemoteException;
}

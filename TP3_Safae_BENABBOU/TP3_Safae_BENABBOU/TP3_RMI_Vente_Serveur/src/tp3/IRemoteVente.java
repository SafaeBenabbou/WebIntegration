package tp3;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import java.util.Map;

interface IRemoteVente extends Remote {
    void ajouterVente(Vente vente) throws RemoteException;

    double calculerChiffreAffairesTotal() throws RemoteException;

    Map<String, Double> calculerChiffreAffairesParRegion() throws RemoteException;

    String getProduitLePlusVendu() throws RemoteException;

    List<Vente> getVentesSuperieuresA(double montant) throws RemoteException;

    List<Vente> getToutesLesVentes() throws RemoteException;
}

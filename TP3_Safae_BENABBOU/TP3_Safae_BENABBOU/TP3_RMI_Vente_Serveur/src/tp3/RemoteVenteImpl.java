package tp3;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class RemoteVenteImpl extends UnicastRemoteObject implements IRemoteVente {
    private static final long serialVersionUID = 1L;
    private List<Vente> ventes;
    public RemoteVenteImpl() throws RemoteException {
        super();
        ventes = new ArrayList<>();
    }
    @Override
    public void ajouterVente(Vente vente) throws RemoteException {
        ventes.add(vente);
    }
    @Override
    public double calculerChiffreAffairesTotal() throws RemoteException {
        double total = 0;
        for (Vente v : ventes) {
            total += v.getAmount();
        }
        return total;
    }
    @Override
    public Map<String, Double> calculerChiffreAffairesParRegion() throws RemoteException {
        Map<String, Double> resultat = new HashMap<>();
        for (Vente v : ventes) {
            String region = v.getRegion();
            double montant = v.getAmount();

            if (resultat.containsKey(region)) {
                resultat.put(region, resultat.get(region) + montant);
            } else {
                resultat.put(region, montant);
            }
        }
        return resultat;
    }
    @Override
    public String getProduitLePlusVendu() throws RemoteException {
        if (ventes.isEmpty()) {
            return "Aucune vente";
        }
        Map<String, Integer> compteur = new HashMap<>();

        for (Vente v : ventes) {
            String produit = v.getProduct();
            compteur.put(produit, compteur.getOrDefault(produit, 0) + 1);
        }
        String meilleurProduit = null;
        int max = 0;

        for (Map.Entry<String, Integer> entry : compteur.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                meilleurProduit = entry.getKey();
            }
        }
        return meilleurProduit;
    }
    @Override
    public List<Vente> getVentesSuperieuresA(double montant) throws RemoteException {
        List<Vente> resultat = new ArrayList<>();
        for (Vente v : ventes) {
            if (v.getAmount() > montant) {
                resultat.add(v);
            }
        }
        return resultat;
    }
    @Override
    public List<Vente> getToutesLesVentes() throws RemoteException {
        return ventes;
    }
}

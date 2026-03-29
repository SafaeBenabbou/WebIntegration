package tp3;

import java.rmi.Naming;
import java.util.List;
import java.util.Map;

public class ClientVente {
    public static void main(String[] args) {
        try {
            IRemoteVente service = (IRemoteVente) Naming.lookup("rmi://localhost:2002/vente");

            System.out.println("Chiffre d'affaires total : " + service.calculerChiffreAffairesTotal());

            System.out.println("Chiffre d'affaires par région :");
            Map<String, Double> caParRegion = service.calculerChiffreAffairesParRegion();
            for (Map.Entry<String, Double> entry : caParRegion.entrySet()) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }

            System.out.println("Produit le plus vendu : " + service.getProduitLePlusVendu());

            System.out.println("Ventes supérieures à 1000 :");
            List<Vente> grandesVentes = service.getVentesSuperieuresA(1000);
            for (Vente v : grandesVentes) {
                System.out.println(v);
            }

            System.out.println("Toutes les ventes :");
            List<Vente> toutes = service.getToutesLesVentes();
            for (Vente v : toutes) {
                System.out.println(v);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
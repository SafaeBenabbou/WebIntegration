package tp3;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class ServeurVente {
    public static void main(String[] args) {
        try {
            RemoteVenteImpl service = new RemoteVenteImpl();

            service.ajouterVente(new Vente(1, "PC", "Nord", 12000, "2025-01-10"));
            service.ajouterVente(new Vente(2, "Imprimante", "Sud", 3000, "2025-01-11"));
            service.ajouterVente(new Vente(3, "PC", "Nord", 13000, "2025-01-12"));
            service.ajouterVente(new Vente(4, "Souris", "Est", 500, "2025-01-13"));
            service.ajouterVente(new Vente(5, "Clavier", "Sud", 800, "2025-01-14"));

            LocateRegistry.createRegistry(2002);
            Naming.rebind("rmi://localhost:2002/vente", service);

            System.out.println("Serveur Vente RMI lancé avec succès...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
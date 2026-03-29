package tp3;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ServeurBanque {
    public static void main(String[] args) {
        try {
            RemoteBanqueImpl banque = new RemoteBanqueImpl();

            banque.ajouterCompte(new Compte(1, "Asmae", 5000));
            banque.ajouterCompte(new Compte(2, "Sara", 3000));
            banque.ajouterCompte(new Compte(3, "Youssef", 7000));

            try {
                Registry registry = LocateRegistry.createRegistry(1099);
                System.out.println("Registry RMI créé sur le port 1099");
            } catch (Exception e) {
                System.out.println("Le registry existe déjà sur le port 1099");
            }

            Naming.rebind("rmi://localhost:1099/banque", banque);

            System.out.println("Serveur Banque RMI lancé avec succès...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
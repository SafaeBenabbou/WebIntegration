package tp1.ex2;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
public class JobAhmedEtFatima implements Runnable {
    private Compte compte;
    private final Lock lock = new ReentrantLock();

    public JobAhmedEtFatima(Compte compte) {
        this.compte = compte;
    }
    public void doRetrait(int montant) {
        lock.lock(); 
        try {
            String nom = Thread.currentThread().getName();
            if (compte.getSolde() >= montant) {

                System.out.println(nom + " veut retirer " + montant
                        + " | solde avant = " + compte.getSolde());
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                compte.retirer(montant);

                System.out.println(nom + " a retiré " + montant
                        + " | solde après = " + compte.getSolde());
            } else {
                System.out.println(nom + " : solde insuffisant ("
                        + compte.getSolde() + ")");
            }
        } finally {
            lock.unlock();  
        }
    }
    @Override
    public void run() {
        for (int i = 0; i < 60; i++) {
            doRetrait(10);
        }
    }
}
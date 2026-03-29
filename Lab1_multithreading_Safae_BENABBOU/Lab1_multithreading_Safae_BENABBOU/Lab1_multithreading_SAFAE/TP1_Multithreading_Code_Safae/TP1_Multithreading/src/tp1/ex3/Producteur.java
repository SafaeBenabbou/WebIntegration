package tp1.ex3;

public class Producteur implements Runnable {

    private final File<Integer> file;
    private int compteur = 0;

    public Producteur(File<Integer> file) {
        this.file = file;
    }

    @Override
    public void run() {
        while (true) {
            int produit = ++compteur;
            file.deposer(produit);

            try {
                Thread.sleep(150); 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
package tp1.ex3;
import java.util.LinkedList;
public class File<T> {
    private final LinkedList<T> buffer = new LinkedList<>();
    private final int capacite;

    public File(int capacite) {
        this.capacite = capacite;
    }
    public synchronized void deposer(T item) {
        while (buffer.size() == capacite) {
            try {
                wait(); 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        buffer.addLast(item);
        System.out.println(Thread.currentThread().getName()
                + " a produit -> " + item + " | taille=" + buffer.size());

        notifyAll(); 
    }
    public synchronized T retirer() {
        while (buffer.isEmpty()) {
            try {
                wait(); 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return null;
            }
        }
        T item = buffer.removeFirst();
        System.out.println(Thread.currentThread().getName()
                + " a consommé <- " + item + " | taille=" + buffer.size());
        notifyAll(); 
        return item;
    }
}
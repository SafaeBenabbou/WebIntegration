package tp1.ex6;

public class SqrtTask implements Runnable {

    private final int debut;
    private final int fin;

    public SqrtTask(int debut, int fin) {
        this.debut = debut;
        this.fin = fin;
    }

    @Override
    public void run() {
        for (int i = debut; i <= fin; i++) {
            double r = Math.sqrt(i);
            System.out.println(Thread.currentThread().getName() + " -> sqrt(" + i + ") = " + r);
        }
    }
}

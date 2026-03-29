package tp1.ex3;

public class Consommateur implements Runnable {

    private final File<Integer> file;

    public Consommateur(File<Integer> file) {
        this.file = file;
    }

    @Override
    public void run() {
        while (true) {
            Integer item = file.retirer();
            if (item == null) break;

            try {
                Thread.sleep(250);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}

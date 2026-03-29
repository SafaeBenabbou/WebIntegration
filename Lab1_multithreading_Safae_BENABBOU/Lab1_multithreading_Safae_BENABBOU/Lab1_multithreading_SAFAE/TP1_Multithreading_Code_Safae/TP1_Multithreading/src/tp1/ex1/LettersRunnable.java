package tp1.ex1;

public class LettersRunnable implements Runnable {

    @Override
    public void run() {
        for (char c = 'a'; c <= 'z'; c++) {
            System.out.print(c + " ");
        }
    }
}
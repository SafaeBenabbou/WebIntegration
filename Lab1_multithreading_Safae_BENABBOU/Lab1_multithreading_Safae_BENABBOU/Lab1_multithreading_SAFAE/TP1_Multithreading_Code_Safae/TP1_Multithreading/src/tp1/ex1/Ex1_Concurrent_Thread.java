package tp1.ex1;

public class Ex1_Concurrent_Thread {
    public static void main(String[] args) {
        Thread t1 = new NumbersThread();
        Thread t2 = new LettersThread();

        t1.start();
        t2.start();
    }
}
package tp1.ex1;

public class Ex1_Concurrent_Runnable {

    public static void main(String[] args) {
        Thread tNumbers = new Thread(new NumbersRunnable());
        Thread tLetters = new Thread(new LettersRunnable());

        
        tNumbers.start();

        
        try {
            tNumbers.join();   
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println(); 

        
        tLetters.start();
    }
}


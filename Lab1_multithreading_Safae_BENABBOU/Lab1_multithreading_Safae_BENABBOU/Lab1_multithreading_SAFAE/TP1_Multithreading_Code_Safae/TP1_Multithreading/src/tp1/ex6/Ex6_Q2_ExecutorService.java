package tp1.ex6;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Ex6_Q2_ExecutorService {

    public static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(5);

        System.out.println("ExecutorService créé avec 5 threads.");

        executor.shutdown();
        System.out.println("ExecutorService shutdown.");
    }
}
package tp1.ex6;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Ex6_Q4_Shutdown {

    public static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(5);

        executor.execute(new SqrtTask(0, 999));
        executor.execute(new SqrtTask(1000, 1999));
        executor.execute(new SqrtTask(2000, 2999));
        executor.execute(new SqrtTask(3000, 3999));
        executor.execute(new SqrtTask(4000, 5000));

        executor.shutdown(); 
        System.out.println("shutdown() appelé : plus de tâches à soumettre.");
    }
}
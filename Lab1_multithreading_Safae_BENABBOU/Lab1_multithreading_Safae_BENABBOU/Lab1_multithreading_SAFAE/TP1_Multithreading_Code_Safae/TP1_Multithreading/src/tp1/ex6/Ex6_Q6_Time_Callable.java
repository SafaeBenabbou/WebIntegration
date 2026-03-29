package tp1.ex6;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Ex6_Q6_Time_Callable {

    public static void main(String[] args) {

        long start = System.currentTimeMillis();

        ExecutorService executor = Executors.newFixedThreadPool(5);
        List<Future<List<String>>> futures = new ArrayList<>();

        futures.add(executor.submit(new RootTask(0, 999)));
        futures.add(executor.submit(new RootTask(1000, 1999)));
        futures.add(executor.submit(new RootTask(2000, 2999)));
        futures.add(executor.submit(new RootTask(3000, 3999)));
        futures.add(executor.submit(new RootTask(4000, 5000)));

        for (Future<List<String>> f : futures) {
            try {
                List<String> lignes = f.get();
                for (String s : lignes) {
                    System.out.println(s);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            } catch (ExecutionException e) {
                e.printStackTrace();
            }
        }

        executor.shutdown();

        long end = System.currentTimeMillis();
        System.out.println("Temps Callable+Future = " + (end - start) + " ms");
    }
}

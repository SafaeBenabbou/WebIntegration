package tp1.ex6;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class Ex6_Parallel_Runnable {

    public static void main(String[] args) {
        long start = System.currentTimeMillis();

        ExecutorService executor = Executors.newFixedThreadPool(5);

        int total = 5000;
        int nbThreads = 5;
        int tailleBloc = (total + 1) / nbThreads; 

        int debut = 0;
        for (int t = 0; t < nbThreads; t++) {
            int fin = (t == nbThreads - 1) ? total : (debut + tailleBloc - 1);
            executor.execute(new SqrtTask(debut, fin));
            debut = fin + 1;
        }

        executor.shutdown(); 

        long end = System.currentTimeMillis();
        System.out.println("Temps parallèle (Runnable) = " + (end - start) + " ms");
        System.out.println("(NB: l'affichage peut être mélangé, et le temps affiché ici ne tient pas compte de la fin réelle des threads)");
    }
}
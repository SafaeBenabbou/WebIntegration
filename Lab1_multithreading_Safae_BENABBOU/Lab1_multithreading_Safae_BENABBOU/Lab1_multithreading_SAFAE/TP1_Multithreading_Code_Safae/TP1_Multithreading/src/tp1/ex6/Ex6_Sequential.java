package tp1.ex6;

public class Ex6_Sequential {

    public static void main(String[] args) {
        long start = System.currentTimeMillis();

        for (int i = 0; i <= 5000; i++) {
            double r = Math.sqrt(i);
            System.out.println("sqrt(" + i + ") = " + r);
        }

        long end = System.currentTimeMillis();
        System.out.println("Temps séquentiel = " + (end - start) + " ms");
    }
}

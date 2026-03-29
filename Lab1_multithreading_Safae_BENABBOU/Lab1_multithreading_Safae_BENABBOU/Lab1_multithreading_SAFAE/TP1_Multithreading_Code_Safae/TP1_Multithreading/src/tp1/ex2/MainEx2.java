package tp1.ex2;

public class MainEx2 {
    public static void main(String[] args) {

        Compte compte = new Compte();
        JobAhmedEtFatima job = new JobAhmedEtFatima(compte);

        Thread ahmed = new Thread(job);
        ahmed.setName("AHMED");

        Thread fatima = new Thread(job);
        fatima.setName("FATIMA");

        ahmed.start();
        fatima.start();
    }
}

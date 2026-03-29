package exe3;


import java.io.BufferedReader;

public class MessageReceiver extends Thread {
    private BufferedReader in;

    public MessageReceiver(BufferedReader in) {
        this.in = in;
    }

    @Override
    public void run() {
        try {
            String message;
            while ((message = in.readLine()) != null) {
                System.out.println(message);
            }
        } catch (Exception e) {
            System.out.println("Connexion au serveur fermée.");
        }
    }
}

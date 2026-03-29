package tp2;

import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class ProverbeClient {

    public static void main(String[] args) {

        String host = "localhost";
        int port = 9999;

        try (Socket s = new Socket(host, port);
             Scanner in = new Scanner(s.getInputStream())) {

            
            String proverbe = in.hasNextLine() ? in.nextLine() : "";
            System.out.println(" Proverbe reçu du serveur : " + proverbe);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

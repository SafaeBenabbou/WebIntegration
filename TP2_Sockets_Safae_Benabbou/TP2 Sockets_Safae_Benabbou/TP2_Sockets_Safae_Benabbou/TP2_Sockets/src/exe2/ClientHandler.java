package exe2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler extends Thread {
    private Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    public String lireFichier(String nomFichier) {
        StringBuilder contenu = new StringBuilder();

        try (BufferedReader br = new BufferedReader(new FileReader(nomFichier))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {
                contenu.append(ligne).append("\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return contenu.toString();
    }

    @Override
    public void run() {
        try {
            String corps = lireFichier("page.html");

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            out.println("HTTP/1.0 200 OK");
            out.println("Content-Type: text/html; charset=UTF-8");
            out.println();
            out.println(corps);

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
package exe2;

import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class WebServerSimple {
    public static void main(String[] args) {
        int port = 8000;

        String corps = "<HTML><TITLE>Mon serveur</TITLE>"
                + "Cette page a été envoyée par mon <B>Serveur</B>"
                + "</HTML>";

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serveur web démarré sur le port " + port);

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Client connecté : " + socket.getInetAddress());

                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                out.println("HTTP/1.0 200 OK");
                out.println("Content-Type: text/html; charset=UTF-8");
                out.println();
                out.println(corps);

                socket.close();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
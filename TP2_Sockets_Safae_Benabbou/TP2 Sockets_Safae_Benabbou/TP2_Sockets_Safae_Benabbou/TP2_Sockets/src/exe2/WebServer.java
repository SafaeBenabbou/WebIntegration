package exe2;


import java.net.ServerSocket;
import java.net.Socket;

public class WebServer {
    public static void main(String[] args) {
        int port = 8000;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serveur web démarré sur le port " + port);

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Client connecté : " + socket.getInetAddress());

                ClientHandler clientThread = new ClientHandler(socket);
                clientThread.start();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

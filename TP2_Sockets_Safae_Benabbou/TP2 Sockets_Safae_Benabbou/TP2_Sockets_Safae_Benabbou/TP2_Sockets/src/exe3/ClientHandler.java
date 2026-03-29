package exe3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler extends Thread {
    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;
    private String pseudo;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    public void sendMessage(String message) {
        out.println(message);
    }

    @Override
    public void run() {
        try {
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

            pseudo = in.readLine();

            ChatServer.broadcast(">> " + pseudo + " a rejoint le chat.", this);

            String message;
            while ((message = in.readLine()) != null) {
                System.out.println(pseudo + " : " + message);
                ChatServer.broadcast(pseudo + " : " + message, this);
            }

        } catch (Exception e) {
            System.out.println("Client déconnecté.");
        } finally {
            try {
                ChatServer.removeClient(this);
                ChatServer.broadcast(">> " + pseudo + " a quitté le chat.", this);

                if (socket != null) socket.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}

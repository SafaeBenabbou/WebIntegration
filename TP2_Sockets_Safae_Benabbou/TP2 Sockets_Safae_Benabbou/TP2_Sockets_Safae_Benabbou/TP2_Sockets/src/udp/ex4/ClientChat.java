package udp.ex4;

import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.util.Scanner;

public class ClientChat {
    public static void main(String[] args) {
        String groupAddress = "224.0.0.1";
        int port = 8686;

        try {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Entrez votre pseudo : ");
            String pseudo = scanner.nextLine();

            InetAddress group = InetAddress.getByName(groupAddress);
            MulticastSocket socket = new MulticastSocket(port);
            socket.joinGroup(group);
            Thread receptionThread = new Thread(() -> {
                try {
                    while (true) {
                        byte[] buffer = new byte[1024];
                        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

                        socket.receive(packet);

                        String message = new String(packet.getData(), 0, packet.getLength());
                        System.out.println(message);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
            Thread envoiThread = new Thread(() -> {
                try {
                    while (true) {
                        String texte = scanner.nextLine();
                        String message = pseudo + " : " + texte;

                        byte[] buffer = message.getBytes();
                        DatagramPacket packet = new DatagramPacket(buffer, buffer.length, group, port);

                        socket.send(packet);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });

            receptionThread.start();
            envoiThread.start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

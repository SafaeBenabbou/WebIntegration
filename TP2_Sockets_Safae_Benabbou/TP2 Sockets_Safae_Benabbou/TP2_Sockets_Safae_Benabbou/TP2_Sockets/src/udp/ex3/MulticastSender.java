package udp.ex3;

import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.util.Random;

public class MulticastSender {
    public static void main(String[] args) {
        String[] proverbes = {
            "Petit à petit, l'oiseau fait son nid.",
            "Après la pluie vient le beau temps.",
            "Qui ne tente rien n'a rien.",
            "L'union fait la force.",
            "Mieux vaut tard que jamais."
        };

        String groupAddress = "224.0.0.1";
        int port = 8686;
        Random random = new Random();

        try {
            MulticastSocket socket = new MulticastSocket();
            InetAddress group = InetAddress.getByName(groupAddress);

            String message = proverbes[random.nextInt(proverbes.length)];
            byte[] buffer = message.getBytes();

            DatagramPacket packet = new DatagramPacket(buffer, buffer.length, group, port);

            socket.send(packet);
            System.out.println("Proverbe envoyé : " + message);

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
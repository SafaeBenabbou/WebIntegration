package udp.ex2;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Random;

public class Sender {
    public static void main(String[] args) {
        String[] proverbes = {
            "Petit à petit, l'oiseau fait son nid.",
            "Après la pluie vient le beau temps.",
            "Qui ne tente rien n'a rien.",
            "L'union fait la force.",
            "Mieux vaut tard que jamais."
        };

        int port = 7676;
        String host = "localhost";
        Random random = new Random();

        try {
            String message = proverbes[random.nextInt(proverbes.length)];

            DatagramSocket socket = new DatagramSocket();
            InetAddress address = InetAddress.getByName(host);

            byte[] buffer = message.getBytes();
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length, address, port);

            socket.send(packet);
            System.out.println("Proverbe envoyé : " + message);

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

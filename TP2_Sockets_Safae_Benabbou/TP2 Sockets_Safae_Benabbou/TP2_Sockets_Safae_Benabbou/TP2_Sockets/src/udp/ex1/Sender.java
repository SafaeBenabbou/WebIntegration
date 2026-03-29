package tp2.udp.ex1;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Random;
import java.util.Scanner;
public class Sender {
    public static void main(String[] args) {
        String[] proverbes = {
            "Petit à petit, l'oiseau fait son nid.",
            "Après la pluie vient le beau temps.",
            "Qui ne tente rien n'a rien.",
            "L'union fait la force.",
            "Mieux vaut tard que jamais."
        };
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        try {
            System.out.print("Entrez le port du receiver : ");
            int port = scanner.nextInt();

            String message = proverbes[random.nextInt(proverbes.length)];
            String host = "localhost";

            DatagramSocket socket = new DatagramSocket();

            byte[] buffer = message.getBytes();
            InetAddress address = InetAddress.getByName(host);

            DatagramPacket packet = new DatagramPacket(buffer, buffer.length, address, port);

            socket.send(packet);
            System.out.println("Proverbe envoyé : " + message);

            socket.close();
            scanner.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
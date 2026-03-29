package udp.ex3;

import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;

public class MulticastReceiver {
    public static void main(String[] args) {
        String groupAddress = "224.0.0.1";
        int port = 8686;

        try {
            MulticastSocket socket = new MulticastSocket(port);
            InetAddress group = InetAddress.getByName(groupAddress);

            socket.joinGroup(group);

            System.out.println("MulticastReceiver en écoute sur " + groupAddress + ":" + port);

            while (true) {
                byte[] buffer = new byte[1024];
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

                socket.receive(packet);

                String message = new String(packet.getData(), 0, packet.getLength());
                System.out.println("Message reçu : " + message);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

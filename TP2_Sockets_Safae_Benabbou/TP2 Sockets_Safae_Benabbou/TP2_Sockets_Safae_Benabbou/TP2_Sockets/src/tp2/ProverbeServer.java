package tp2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ProverbeServer {

    private int port;
    private String file;
    private List<String> proverbs;
    private Random random;

    public ProverbeServer(int port, String file) {
        this.port = port;
        this.file = file;
        this.proverbs = new ArrayList<>();
        this.random = new Random();
    }

    
    public void load() throws IOException {
        proverbs.clear();
        try (BufferedReader in = new BufferedReader(new FileReader(file, StandardCharsets.UTF_8))) {
            String line;
            while ((line = in.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    proverbs.add(line);
                }
            }
        }

        if (proverbs.isEmpty()) {
            proverbs.add("Aucun proverbe trouvé dans le fichier.");
        }
    }

    private String randomProverb() {
        return proverbs.get(random.nextInt(proverbs.size()));
    }

    public void start() throws IOException {
        try (ServerSocket server = new ServerSocket(port)) {
            System.out.println(" Serveur démarré sur le port " + port);

            while (true) {
                System.out.println(" Le serveur est en attente d'un client...");
                Socket sc = server.accept();
                System.out.println(" Client connecté : " + sc.getInetAddress().getHostAddress() + ":" + sc.getPort());

                
                new Thread(() -> handleClient(sc)).start();
            }
        }
    }

    private void handleClient(Socket sc) {
        try (BufferedWriter out = new BufferedWriter(
                new OutputStreamWriter(sc.getOutputStream(), StandardCharsets.UTF_8))) {

            String msg = randomProverb();
            out.write(msg);
            out.newLine();
            out.flush();

            System.out.println(" Proverbe envoyé : " + msg);

        } catch (IOException e) {
            System.err.println(" Erreur avec client : " + e.getMessage());
        } finally {
            try { sc.close(); } catch (IOException ignored) {}
        }
    }

    public static void main(String[] args) {
        int port = 9999;
        String file = "proverbes.txt"; 

        
        if (args.length >= 1) port = Integer.parseInt(args[0]);
        if (args.length >= 2) file = args[1];

        try {
            ProverbeServer s = new ProverbeServer(port, file);
            s.load();
            s.start();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
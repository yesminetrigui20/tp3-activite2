package serverpackage;

import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;

public class ServeurCalculatrice {

    public static void main(String[] args) {
        int port = 1234;
        AtomicInteger clientCount = new AtomicInteger(0);

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serveur Calculatrice démarré sur le port " + port);

            while (true) {
                Socket socket = serverSocket.accept();
                int numClient = clientCount.incrementAndGet();

                System.out.println("\nNouveau client connecté !");
                System.out.println("Adresse : " + socket.getRemoteSocketAddress());
                System.out.println("Numéro d’ordre : Client n°" + numClient);

                ClientProcess clientThread = new ClientProcess(socket, numClient);
                clientThread.start();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

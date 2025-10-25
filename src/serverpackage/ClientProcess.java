package serverpackage;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;

public class ClientProcess extends Thread {
    private Socket socket;
    private int clientNumber;
    private static AtomicInteger operationCount = new AtomicInteger(0); // compteur global

    public ClientProcess(Socket socket, int clientNumber) {
        this.socket = socket;
        this.clientNumber = clientNumber;
    }

    @Override
    public void run() {
        try (ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {

            out.writeObject("Bienvenue ! Vous êtes le client n°" + clientNumber);

            Object obj;
            while ((obj = in.readObject()) != null) {
                if (obj instanceof String) {
                    String operation = (String) obj;
                    double result = eval(operation);
                    out.writeObject("Résultat: " + result);

                    int totalOps = operationCount.incrementAndGet();
                    System.out.println("Client " + clientNumber + " a fait l'opération: " + operation);
                    System.out.println("Nombre total d'opérations traitées: " + totalOps);
                }
            }

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Le client n°" + clientNumber + " s’est déconnecté.");
        } finally {
            try { socket.close(); } catch (IOException e) { e.printStackTrace(); }
        }
    }

  
    private double eval(String operation) {
        
        try {
            String[] parts;
            if (operation.contains("+")) {
                parts = operation.split("\\+");
                return Double.parseDouble(parts[0].trim()) + Double.parseDouble(parts[1].trim());
            } else if (operation.contains("-")) {
                parts = operation.split("\\-");
                return Double.parseDouble(parts[0].trim()) - Double.parseDouble(parts[1].trim());
            } else if (operation.contains("*")) {
                parts = operation.split("\\*");
                return Double.parseDouble(parts[0].trim()) * Double.parseDouble(parts[1].trim());
            } else if (operation.contains("/")) {
                parts = operation.split("\\/");
                return Double.parseDouble(parts[0].trim()) / Double.parseDouble(parts[1].trim());
            } else return 0;
        } catch (Exception e) {
            return 0;
        }
    }
}

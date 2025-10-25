package clientpackage;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;

public class ClientCalculatrice {
    public static void main(String[] args) {
        String host = "localhost"; 
        int port = 1234;

        try (Socket socket = new Socket(host, port);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
             BufferedReader clavier = new BufferedReader(new InputStreamReader(System.in))) {

            System.out.println(in.readObject());

            String operation;
            while (true) {
                System.out.print("Entrez une opération : ");
                operation = clavier.readLine();
                if (operation.equalsIgnoreCase("exit")) break;

                out.writeObject(operation);
                System.out.println("[Serveur] " + in.readObject());
            }

            System.out.println("Déconnexion du client.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

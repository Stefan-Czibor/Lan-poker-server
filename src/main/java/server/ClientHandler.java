package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;


/**
 * Each client gets their own ClientHandler running on their own Thread
 */
public class ClientHandler implements Runnable {
    private final Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        // Every client connects from a different port so this is unique
        String clientAddress = socket.getRemoteSocketAddress().toString();

        try (socket;
             BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()))){

            System.out.println("Client connected " + clientAddress);

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(clientAddress + ": " + line);
            }

        } catch (IOException e) {
            System.out.println("Connection lost with: " + clientAddress + ": " + e.getMessage());
        }
    }
}

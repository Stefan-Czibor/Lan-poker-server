package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerMain {
    public static void main(String[] args) throws IOException {
        final int PORT = 7777;

        // Start listening on the port
        try (ServerSocket server = new ServerSocket(PORT)) {

            System.out.println("Server started on port " + PORT);
            System.out.println("Waiting for a client...");

            while (true) {
                Socket socket = server.accept();
                Thread thread = new Thread(new ClientHandler(socket));
                thread.start();
            }

        } catch (IOException ex) {
            System.out.println("Server error: " + ex.getMessage());
        }
    }
}

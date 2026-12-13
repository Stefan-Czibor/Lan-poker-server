package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerMain {
    public static void main(String[] args) throws IOException {
        final int PORT = 7777;

        // Start listening on the port
        try (ServerSocket server = new ServerSocket(PORT)) {

            System.out.println("Server started on port " + PORT);
            System.out.println("Waiting for a client...");

            // the program stops until a client connects through the port
            try (Socket socket = server.accept();
                 BufferedReader bf = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
                System.out.println("Client accepted");

                String line;
                while ((line = bf.readLine()) != null) {
                    System.out.println(line);
                }

            } catch (IOException e) {
                System.out.println("Client disconnected");
            }

            System.out.println("Closing server");

        } catch (IOException ex) {
            System.out.println("IO Exception");
            System.out.println(ex.getMessage());
        }
    }
}

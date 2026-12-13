package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;

public class ServerMain {
    public static void main(String[] args) throws IOException {
        final int PORT = 7777;

        // Start listening on the port
        ServerSocket serverSocket = new ServerSocket(PORT);
        System.out.println("Server started on port " + PORT);
        // the program stops until a client connects through the port
        serverSocket.accept();

        try (BufferedReader bf = new BufferedReader(new InputStreamReader(System.in))) {
            String line;
            while ((line = bf.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException ex){
            System.out.println("IO Exception");
        }
    }
}

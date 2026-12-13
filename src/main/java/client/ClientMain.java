package client;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientMain {
    public static void main(String[] args) throws IOException {
        final int PORT = 7777;
        final String host = "127.0.0.1";

        try (Socket socket = new Socket(host, PORT);
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true)){

            out.println("Client is here");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}

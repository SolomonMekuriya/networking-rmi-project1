package org.example.TCP;

import java.io.*;
import java.net.*;

public class TCPServer {

    public static void main(String[] args) {

        int port = 5000;

        try (ServerSocket serverSocket = new ServerSocket(port)) {

            System.out.println("Server started...");
            System.out.println("Waiting for client...");

            Socket socket = serverSocket.accept();

            System.out.println("Client connected!");

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter output = new PrintWriter(
                    socket.getOutputStream(), true);

            String message;

            while ((message = input.readLine()) != null) {

                System.out.println("Client: " + message);

                if (message.equalsIgnoreCase("exit")) {
                    output.println("Goodbye Client!");
                    break;
                }

                output.println("Hello Client! I received: " + message);
            }

            socket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
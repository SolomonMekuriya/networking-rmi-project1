package org.example.TCP;

import java.io.*;
import java.net.*;

public class TCPClient {

    public static void main(String[] args) {

        String host = "localhost";
        int port = 5000;

        try (
                Socket socket = new Socket(host, port);

                BufferedReader keyboard = new BufferedReader(
                        new InputStreamReader(System.in));

                BufferedReader input = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

                PrintWriter output = new PrintWriter(
                        socket.getOutputStream(), true)
        ) {

            System.out.println("Connected to Server!");

            String message;

            while (true) {

                System.out.print("You: ");

                message = keyboard.readLine();

                output.println(message);

                String response = input.readLine();

                System.out.println("Server: " + response);

                if (message.equalsIgnoreCase("exit")) {
                    break;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
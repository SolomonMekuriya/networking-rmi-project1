
        package org.example.UDP;

import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class UDPClient {

    public static void main(String[] args) {

        final String HOST = "localhost";
        final int PORT = 6000;

        try (
                DatagramSocket clientSocket = new DatagramSocket();
                Scanner scanner = new Scanner(System.in)
        ) {

            clientSocket.setSoTimeout(5000);

            InetAddress serverAddress =
                    InetAddress.getByName(HOST);

            System.out.println("UDP Client Started!");
            System.out.println("Server: " + HOST);
            System.out.println("Type your message:");

            while (true) {

                System.out.print("You: ");

                String message = scanner.nextLine();

                byte[] sendBuffer =
                        message.getBytes(StandardCharsets.UTF_8);

                DatagramPacket sendPacket = new DatagramPacket(
                        sendBuffer,
                        sendBuffer.length,
                        serverAddress,
                        PORT
                );

                // Send message
                clientSocket.send(sendPacket);

                try {

                    byte[] receiveBuffer = new byte[1024];

                    DatagramPacket receivePacket =
                            new DatagramPacket(
                                    receiveBuffer,
                                    receiveBuffer.length
                            );

                    // Receive server response
                    clientSocket.receive(receivePacket);

                    String response = new String(
                            receivePacket.getData(),
                            receivePacket.getOffset(),
                            receivePacket.getLength(),
                            StandardCharsets.UTF_8
                    );

                    System.out.println("Server: " + response);

                } catch (SocketTimeoutException e) {

                    System.out.println(
                            "Server did not respond within 5 seconds."
                    );
                }

                if (message.equalsIgnoreCase("exit")) {
                    break;
                }
            }

        } catch (Exception e) {

            System.out.println("Client Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

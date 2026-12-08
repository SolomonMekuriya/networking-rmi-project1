
        package org.example.UDP;

import java.net.*;
import java.nio.charset.StandardCharsets;

public class UDPServer {

    public static void main(String[] args) {

        final int PORT = 6000;

        try (DatagramSocket serverSocket = new DatagramSocket(PORT)) {

            System.out.println("UDP Server Started!");
            System.out.println("Server Port: " + PORT);
            System.out.println("Waiting for client messages...");

            while (true) {

                byte[] receiveBuffer = new byte[1024];

                DatagramPacket receivePacket =
                        new DatagramPacket(
                                receiveBuffer,
                                receiveBuffer.length
                        );

                // Wait for client message
                serverSocket.receive(receivePacket);

                String message = new String(
                        receivePacket.getData(),
                        receivePacket.getOffset(),
                        receivePacket.getLength(),
                        StandardCharsets.UTF_8
                );

                System.out.println("\nClient IP: "
                        + receivePacket.getAddress());

                System.out.println("Client Port: "
                        + receivePacket.getPort());

                System.out.println("Client Message: " + message);

                String response;

                if (message.equalsIgnoreCase("exit")) {

                    response = "Goodbye Client!";

                } else {

                    response = "Server received your message: " + message;
                }

                byte[] sendBuffer =
                        response.getBytes(StandardCharsets.UTF_8);

                DatagramPacket sendPacket = new DatagramPacket(
                        sendBuffer,
                        sendBuffer.length,
                        receivePacket.getAddress(),
                        receivePacket.getPort()
                );

                // Send response to client
                serverSocket.send(sendPacket);

                System.out.println("Server Response: " + response);

                if (message.equalsIgnoreCase("exit")) {
                    System.out.println("Client ended communication.");
                    break;
                }
            }

        } catch (Exception e) {

            System.out.println("Server Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

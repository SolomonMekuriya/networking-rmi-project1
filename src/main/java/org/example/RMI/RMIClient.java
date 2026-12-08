
        package org.example.RMI;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIClient {

    public static void main(String[] args) {

        try {

            // Server address
            String serverHost = "localhost";

            // Connect to RMI Registry
            Registry registry =
                    LocateRegistry.getRegistry(serverHost, 1099);

            // Get remote object
            RemoteInterface remote =
                    (RemoteInterface) registry.lookup("MyRemoteService");

            System.out.println("Connected to RMI Server!");

            // Call remote greeting method
            String greeting = remote.sayHello("Solomon");
            System.out.println("Greeting: " + greeting);

            // Call remote addition method
            int sum = remote.addNumbers(10, 20);
            System.out.println("Addition: 50 + 20 = " + sum);

            // Call remote multiplication method
            int product = remote.multiplyNumbers(5, 4);
            System.out.println("Multiplication: 5 * 4 = " + product);

        } catch (Exception e) {

            System.out.println("RMI Client Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}


        package org.example.RMI;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class RMIServer extends UnicastRemoteObject
        implements RemoteInterface {

    // Constructor
    public RMIServer() throws RemoteException {
        super();
    }

    // Implement greeting method
    @Override
    public String sayHello(String name) throws RemoteException {
        return "Hello " + name + "! Welcome to Java RMI Server.";
    }

    // Implement addition method
    @Override
    public int addNumbers(int a, int b) throws RemoteException {
        return a + b;
    }

    // Implement multiplication method
    @Override
    public int multiplyNumbers(int a, int b) throws RemoteException {
        return a * b;
    }

    // Main method
    public static void main(String[] args) {

        try {

            // Create RMI Registry on port 1099
            Registry registry = LocateRegistry.createRegistry(1099);

            // Create remote object
            RMIServer server = new RMIServer();

            // Register remote object
            registry.rebind("MyRemoteService", server);

            System.out.println("RMI Server started successfully!");
            System.out.println("RMI Registry running on port 1099");
            System.out.println("Waiting for client requests...");

        } catch (Exception e) {
            System.out.println("RMI Server Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

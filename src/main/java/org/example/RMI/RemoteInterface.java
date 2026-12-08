
        package org.example.RMI;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface RemoteInterface extends Remote {

    // Remote method for sending a message
    String sayHello(String name) throws RemoteException;

    // Remote method for addition
    int addNumbers(int a, int b) throws RemoteException;

    // Remote method for multiplication
    int multiplyNumbers(int a, int b) throws RemoteException;
}

package client;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import server.CalculatorServer;
import server.RunServer;
import shared.CalculatorInterface;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 * Client side counterpart of the calculator RMI system
 */
public class CalculatorClient
{
    private final static int port = 1099;
    private static final Logger logger = LogManager.getLogger(CalculatorClient.class);
    private CalculatorInterface server; // Server stub


    /**
     * Launches the client by accessing the registry and getting a server stub
     */
    public void startClient() throws RemoteException, NotBoundException
    {
        // Access the registry
        Registry registry = LocateRegistry.getRegistry("localhost", port);
        server = (CalculatorInterface) registry.lookup("CalculatorServer");
    }

    /*
    Calculator methods. Not implementations, simply delegates
    to the server stub to access the methods therein
     */


    public double add(double x, double y) throws RemoteException
    {
        return server.add(x, y);
    }


    public double sub(double x, double y) throws RemoteException
    {
        return server.sub(x, y);
    }


    public double mul(double x, double y) throws RemoteException
    {
        return server.mul(x, y);
    }


    public double div(double x, double y) throws RemoteException
    {
        return server.div(x, y);
    }
}

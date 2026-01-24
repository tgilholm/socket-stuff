package server;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import shared.CalculatorInterface;

import java.rmi.AccessException;
import java.rmi.AlreadyBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 * Launches the server and creates the object registry
 */
public class RunServer
{
    private final static int port = 1099;
    private static final Logger logger = LogManager.getLogger(RunServer.class);


    /**
     * Launches the server
     * @param args the launch arguments
     */
    public static void main(String[] args)
    {
        try
        {
            // Create the stub
            CalculatorInterface server = new CalculatorServer();
            Registry registry = LocateRegistry.createRegistry(port);
            registry.bind("CalculatorServer", server);
            logger.info("Started server");
        } catch (RemoteException | AlreadyBoundException e)
        {
            logger.error("Failed to launch server", e);
        }
    }
}

package org.tom.hello;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

/**
 * RMI Server allowing connections from clients. Implements methods from
 * <code>HelloInterface</code>
 */
public class HelloServer implements HelloInterface
{
    private final static Logger logger = LogManager.getLogger();
    private final static int port = 1099;


    public HelloServer() throws RemoteException
    {
        UnicastRemoteObject.exportObject(this, 0);  // Exports the server to the remote object
    }


    /**
     * Returns a string
     *
     * @return the <code>String</code>
     * @throws RemoteException if something goes wrong
     */
    @Override
    public String sayHello() throws RemoteException
    {
        return "Hello!";
    }


    /**
     * Says hello to the name specified by <code>name</code>
     *
     * @param name the <code>String</code> name to say hello to
     * @return a <code>String</code> message
     * @throws RemoteException if something goes wrong
     */
    @Override
    public String sayHelloTo(String name) throws RemoteException
    {
        return "Hello " + name + "!";
    }


    /**
     * Launches the server
     *
     * @param args the launch arguments
     */
    public static void main(String[] args)
    {
        try
        {
            HelloInterface server = new HelloServer();                      // The "stub" to export
            Registry registry = LocateRegistry.createRegistry(port);        // Create & export the registry
            registry.bind("HelloServer", server);     // Bind the server to a name on the registry

            logger.debug("Server started");

        } catch (final Exception e)
        {
            logger.error("Failed to start server", e);
        }
    }
}

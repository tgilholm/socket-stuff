package org.tom.hello;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 * Client-side counterpart of the RMI system.
 */
public class HelloClient
{
    private final static String host = "localhost";
    private final static Logger logger = LogManager.getLogger();
    private HelloInterface server;


    /**
     * Creates a server stub via the registry
     *
     */
    public void startClient()
    {
        try
        {
            // Get the registry instance
            Registry registry = LocateRegistry.getRegistry(host, 1099);

            // Find the server on the registry. Returns remote, cast to a specific interface
            server = (HelloInterface) registry.lookup("HelloServer");

        } catch (final Exception e)
        {
            logger.error("Failed to create client", e);
        }
    }


    /**
     * Executes the sayHello method on the server stub
     *
     * @return the <code>String</code> result
     * @throws RemoteException if something goes wrong
     */
    public String sayHello() throws RemoteException
    {
        return server.sayHello();
    }


    /**
     * Executes the sayHelloTo method on the server stub
     *
     * @param name the <code>String</code> to provide to the server
     * @return the <code>String</code> result
     * @throws RemoteException if something goes wrong
     */
    public String sayHelloTo(String name) throws RemoteException
    {
        return server.sayHelloTo(name);
    }
}

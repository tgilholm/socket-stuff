package org.tom.hello;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * An interface specifying the methods that must be defined by remote objects.
 * Must extend <code>Remote</code> in order to be accessible by registries. All methods
 * in <code>Remote</code> interfaces must throw <code>RemoteException</code>
 */
public interface HelloInterface extends Remote
{
    /**
     * Returns a string
     * @return the <code>String</code>
     * @throws RemoteException if something goes wrong
     */
    String sayHello() throws RemoteException;

    /**
     * Says hello to the name specified by <code>name</code>
     * @param name the <code>String</code> name to say hello to
     * @return a <code>String</code> message
     * @throws RemoteException if something goes wrong
     */
    String sayHelloTo(String name) throws RemoteException;
}

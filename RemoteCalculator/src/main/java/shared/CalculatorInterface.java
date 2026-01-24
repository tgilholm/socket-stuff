package shared;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Declares calculator methods to be implemented by Servers
 */
public interface CalculatorInterface extends Remote
{
    /**
     * Adds x to y, returns the result
     * @param x a double
     * @param y a double
     * @return x + y
     */
    double add(double x, double y) throws RemoteException;

    /**
     * Subtracts y from x, returns the result
     * @param x a double
     * @param y a double
     * @return x - y
     */
    double sub(double x, double y) throws RemoteException;

    /**
     * Multiplies x from y, returns the result
     * @param x a double
     * @param y a double
     * @return x * y
     */
    double mul(double x, double y) throws RemoteException;

    /**
     * Divides x by y, returns the result
     * @param x a double
     * @param y a double
     * @return x / y
     */
    double div(double x, double y) throws RemoteException;
}

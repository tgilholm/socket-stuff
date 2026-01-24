package server;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import shared.CalculatorInterface;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 * Server counterpart of the calculator RMI system. Implements
 * the methods defined by the interface
 */
public class CalculatorServer implements CalculatorInterface
{
    private final static Logger logger = LogManager.getLogger();



    public CalculatorServer() throws RemoteException
    {
        UnicastRemoteObject.exportObject(this, 0);
    }


    /**
     * Adds x to y, returns the result
     *
     * @param x a double
     * @param y a double
     * @return x + y
     */
    @Override
    public double add(double x, double y) throws RemoteException
    {
        return x + y;
    }


    /**
     * Subtracts y from x, returns the result
     *
     * @param x a double
     * @param y a double
     * @return x - y
     */
    @Override
    public double sub(double x, double y) throws RemoteException
    {
        return x - y;
    }


    /**
     * Multiplies x from y, returns the result
     *
     * @param x a double
     * @param y a double
     * @return x * y
     */
    @Override
    public double mul(double x, double y) throws RemoteException
    {
        return x * y;
    }


    /**
     * Divides x by y, returns the result
     *
     * @param x a double
     * @param y a double
     * @return x / y
     */
    @Override
    public double div(double x, double y) throws RemoteException
    {
        // Protect against divide by 0 exceptions
        try
        {
            return x / y;
        } catch (final ArithmeticException e)
        {
            logger.info("Cannot divide by 0");
            return 0;
        }
    }
}

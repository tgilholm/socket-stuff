package org.tom.hello;

import java.rmi.RemoteException;
import java.util.Scanner;

/**
 * Responsible for launching the client
 */
public class RunClient
{

    /**
     * Starts the RMI client
     * @param args the launch arguments
     * @throws RemoteException if something goes wrong
     */
    public static void main(String[] args) throws RemoteException
    {
        HelloClient client = new HelloClient();

        // Start the client
        client.startClient();

        // Get the hello message
        System.out.println("Server: " + client.sayHello());

        // Accept user input for the sayHello method
        // Scanner reads keyboard input
        Scanner input = new Scanner(System.in); // System.in corresponds to the console input

        // Take the sayHelloTo input
        while (true)
        {
            System.out.println("Input: ");
            String line;

            if (input.hasNextLine())
            {
                line = input.nextLine(); // Read user input
            }
            else {
                break;
            }

            if (line.equalsIgnoreCase("exit")) break;   // Single-line if

            String result = client.sayHelloTo(line);    // Apply user input to the method

            // Print the result
            System.out.println("Result: " + result);
        }
    }
}

package client;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.rmi.RemoteException;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 * Launches the client, handles user input
 */
public class RunClient
{
    private static final Logger log = LogManager.getLogger(RunClient.class);


    public static void main(String[] args) throws RemoteException
    {
        // Create and launch the client
        CalculatorClient client = new CalculatorClient();
        try
        {
            client.startClient();
        } catch (Exception e)
        {
            log.error("Failed to launch client", e);
            return;
        }

        // Read user input
        // User must type "add", "mul", etc.
        Scanner scanner = new Scanner(System.in);

        while (true)
        {
            System.out.println("Type \"add\", \"sub\", \"mul\", \"div\", or \"end\" to exit");

            // Parse input
            String line;
            if (scanner.hasNextLine())
            {
                line = scanner.nextLine();
            } else
            {
                break;
            }

            if (line.equalsIgnoreCase("end")) break;


            String calculationType = line;

            // Verify the type is one of those requested
            if (calculationType.isEmpty() || !calculationType.matches("add|sub|mul|div"))
            {
                System.out.println("Invalid calculation type! ");
                continue; // Return to the beginning-skip the loop
            }

            // Otherwise accept the numbers
            // Get the next line
            System.out.println("Enter two numbers in the format: 1,2");
            if (scanner.hasNextLine())
            {
                line = scanner.nextLine().trim();
            } else
            {
                break;
            }

            // Split into two numbers
            double x = 0, y = 0;
            List<String> numList = Arrays.asList(line.split(","));

            // Parse into numbers
            if (!numList.isEmpty())
            {
                try
                {
                    x = Double.parseDouble(numList.getFirst());
                    y = Double.parseDouble(numList.getLast());
                } catch (NumberFormatException e)
                {
                    System.out.println("Failed to parse numbers");
                }
            } else
            {
                System.out.println("No numbers entered");
            }


            // Separate into cases
            switch (calculationType.trim().toLowerCase())
            {
                case "add":
                    System.out.println("Result: " + client.add(x, y));
                    break;
                case "sub":
                    System.out.println("Result: " + client.sub(x, y));
                    break;
                case "mul":
                    System.out.println("Result: " + client.mul(x, y));
                    break;
                case "div":
                    System.out.println("Result: " + client.div(x, y));
                    break;
            }
        }

    }
}

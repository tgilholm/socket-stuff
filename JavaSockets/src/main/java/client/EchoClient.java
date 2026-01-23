package client;

import java.io.*;
import java.net.*;

public class EchoClient
{
	public static void main(String[] args) throws IOException
	{
		int port = 1234;
		Socket clSocket;
		String host = "localhost";
		clSocket = new Socket(host, port);

		// Reading/writing to the stream 
		DataInputStream istream = new DataInputStream(clSocket.getInputStream());
		DataOutputStream ostream = new DataOutputStream(clSocket.getOutputStream());
		BufferedReader stdIn = new BufferedReader(new InputStreamReader(System.in));

		String userInput = "";

		// Launches the istream in a different thread so as not to have to wait for
		// user input to receive server input
		Thread thread = new Thread(() ->
        {
            String s = "";
            System.out.println("istream reader thread started");
            try
            {
                while (clSocket.isConnected() && !((s = istream.readUTF()) == null))
                {
                    System.out.println(s);
                }
            } catch (IOException e)
            {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        });

		thread.start();

		// While the server is open, send all input to the server
		while (clSocket.isConnected())
		{
			try
			{
				while ((userInput = stdIn.readLine()) != null)
				{
					// Takes the user's keyboard input and sends it to the server
					ostream.writeUTF(userInput);
					ostream.flush();
				}

			} catch (IOException e)
			{
				System.err.println("Couldn't get I/O");
				clSocket.close();
			}
			clSocket.close();
		}
		istream.close();
		ostream.close();
		stdIn.close();
		thread.interrupt();

	}
}

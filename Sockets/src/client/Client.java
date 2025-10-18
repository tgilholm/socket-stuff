package client;

import java.io.IOException;
import java.net.*;

// Client counterpart to the one-shot server
public class Client
{
	public static void main(String[] args) throws IOException
	{
		int port = 1234;
		Socket clSocket;
		String host="localhost"; // For now, only works on local machine
		
		clSocket = new Socket(host, port); // Opens a socket & attempts to connect to the server
		if (clSocket.isConnected())
		{
			System.out.println(String.format("Established connection to server on port %s", port));
			clSocket.close();
		}
	}
}

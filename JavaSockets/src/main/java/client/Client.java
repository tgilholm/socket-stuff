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
		String host="192.168.0.14";
		
		clSocket = new Socket(host, port); // Opens a socket & attempts to connect to the server
		if (clSocket.isConnected())
		{
			System.out.printf("Established connection to server on port %s%n", port);
			clSocket.close();
		}
	}
}

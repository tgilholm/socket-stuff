package server;
import java.net.*;
import java.io.*;

// A simple one-shot server
public class SocketServer
{
	public static void main(String args[]) throws IOException
	{
		int port = 1234;
		
		// Stream readers for sending/receiving data
		DataOutputStream stream;
		
		System.out.printf("Server opened on port: %s, waiting for response...%n", port);
		
		// Declare a server and client socket
		ServerSocket svSocket = new ServerSocket(port); // Binds the server to a specified port
		Socket clSocket = svSocket.accept(); // Listens for connection to the port
		
		// When a connection is established, run the following code
		stream = new DataOutputStream(clSocket.getOutputStream()); // Opens a stream to the client
		stream.writeUTF("Hello client!"); // Sends the client a little message :)

		// Always close sockets on exit
		svSocket.close();
		clSocket.close();
	}
}

package server;

import java.io.*;
import java.net.*;

public class EchoServer
{
    public static void main(String[] args) throws IOException
    {
        int port = 1234;
        Socket clSocket;
        ServerSocket svSocket = new ServerSocket(port);
        DataInputStream istream;
        DataOutputStream ostream;
        System.out.println("Server started");

        // Connect to the client
        clSocket = svSocket.accept();
        istream = new DataInputStream(clSocket.getInputStream());
        ostream = new DataOutputStream(clSocket.getOutputStream());

        System.out.printf("Connected to client on port %s%n", port);

        // Send a message to the client informing them that they are connected
        ostream.writeUTF(String.format("Connected to echo server on port %s", port));
        ostream.flush();

        String s;
        while (clSocket.isConnected())
        {
            s = istream.readUTF();

            System.out.println("From client: " + s);
            if (s.equals("end"))
            {
                break;
            }

            ostream.writeUTF("From server: " + s);
            ostream.flush();
        }
        System.out.println("Closing server");
        ostream.writeUTF("Closing connection");
        ostream.flush();

        ostream.close();
        istream.close();
        clSocket.close();
        svSocket.close();

    }
}

import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        try {
            // Create server socket on port 5000
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Server is waiting for client on port 5000...");

            // This line pauses the program until a client connects
            Socket socket = serverSocket.accept();
            System.out.println("Client connected!");

            // Setup input stream to receive the message
            DataInputStream dis = new DataInputStream(socket.getInputStream());
            String message = dis.readUTF();

            System.out.println("Message received: " + message);

            // Clean up
            dis.close();
            socket.close();
            serverSocket.close();
        } catch (Exception e) {
            System.out.println("Server Error: " + e);
        }
    }
}
import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) {
        try {
            // Connect to the server running on localhost at port 5000
            Socket socket = new Socket("localhost", 5000);
            System.out.println("Connected to server!");

            // Setup output stream to send the message
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
            dos.writeUTF("Hello Server! This is the Client.");
            
            dos.flush(); // Ensure data is sent
            dos.close();
            socket.close();
            System.out.println("Message sent and connection closed.");
        } catch (Exception e) {
            System.out.println("Client Error: " + e);
        }
    }
}
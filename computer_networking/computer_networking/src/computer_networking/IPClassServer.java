
package computer_networking;


import java.io.*;
import java.net.*;

public class IPClassServer {
    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(4000);
        System.out.println("Server started... Waiting for client");

        Socket socket = server.accept();
        System.out.println("Client connected.");

        DataOutputStream out = new DataOutputStream(socket.getOutputStream());

        String serverIP = InetAddress.getLocalHost().getHostAddress();
        String clientIP = socket.getInetAddress().getHostAddress();

        int firstOctet = Integer.parseInt(serverIP.split("\\.")[0]);
        String ipClass;

        if (firstOctet >= 1 && firstOctet <= 126) ipClass = "Class A";
        else if (firstOctet >= 128 && firstOctet <= 191) ipClass = "Class B";
        else if (firstOctet >= 192 && firstOctet <= 223) ipClass = "Class C";
        else if (firstOctet >= 224 && firstOctet <= 239) ipClass = "Class D";
        else ipClass = "Class E";

        System.out.println("Server IP: " + serverIP + " → " + ipClass);   
        out.writeBytes("Your IP: " + clientIP + "\nServer IP: " + serverIP + " belongs to " + ipClass + "\n");

        socket.close();
        server.close();
    }
}


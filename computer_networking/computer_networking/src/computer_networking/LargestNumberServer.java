package computer_networking;

import java.io.*;
import java.net.*;

public class LargestNumberServer {

    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(3456);
        System.out.println("Server Started...");

        Socket socket = server.accept();
        System.out.println("Client connected");
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());

        String msg = in.readLine();
        String[] numbers = msg.split(" ");

        int largest = Integer.parseInt(numbers[0]);
        for (int i = 1; i < numbers.length; i++) {
            int value = Integer.parseInt(numbers[i]);
            if (value > largest) {
                largest = value;
            }
        }
        out.writeBytes("Largest Number is: " + largest + "\n");
//        for server side print
        System.out.println("Received numbers: " + msg);
        System.out.println("Largest Number calculated: " + largest);
        socket.close();
        server.close();

    }

}

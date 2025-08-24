package computer_networking;

import java.io.*;
import java.net.*;

public class LargestNumberClient {

    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 3456);

        BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        System.out.println("Enter numbers:");
        String numbers = userInput.readLine();

        out.writeBytes(numbers + "\n");
        System.out.println("Server: " + in.readLine());

        socket.close();
    }
}

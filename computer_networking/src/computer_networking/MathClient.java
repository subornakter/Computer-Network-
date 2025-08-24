package computer_networking;
import java.io.*;
import java.net.*;

public class MathClient {
      public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 5003);

        BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());

        System.out.println("Connected to Math Server.");
        System.out.println("Enter expression: ");

        String input;
        while ((input = userInput.readLine()) != null) {
            out.writeBytes(input + "\n");
            System.out.println("Server: " + in.readLine());
         
        }

        socket.close();
    }
}
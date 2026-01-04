
package computer_networking;

import java.io.*;
import java.net.*;
public class EchoClient {
      public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 1234);

        BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        String input;
        System.out.println("Type messages to send to Echo Server:");
        while ((input = userInput.readLine()) != null) {
            out.println(input);
            System.out.println("Server replied: " + in.readLine());
        }

        in.close();
        out.close();
        socket.close();
    }
}

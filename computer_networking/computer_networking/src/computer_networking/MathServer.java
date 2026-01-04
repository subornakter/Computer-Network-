package computer_networking;

import java.io.*;
import java.net.*;

public class MathServer {

    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(5003);
        System.out.println(" Server started...");
        Socket socket = server.accept();
        System.out.println("Client connected.");
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
          DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        String input;
        while ((input = in.readLine()) != null) {
            String[] parts = input.split(" ");
            System.out.println("Received: " + input);
            if (input.equalsIgnoreCase("exit")) {
                break;
            }
            int result = 0;
            if (parts.length == 3) {
                int num1 = Integer.parseInt(parts[0]);
                String op = parts[1];
                int num2 = Integer.parseInt(parts[2]);
                switch (op) {
                    case "+":
                        result = num1 + num2;
                        break;
                    case "-":
                        result = num1 - num2;
                        break;
                    case "*":
                        result = num1 * num2;
                        break;
                    case "/":
                        result = num2 != 0 ? num1 / num2 : 0;
                        break;
                    default:
                        out.writeBytes("Invalid operator \n");
                        continue;
                }
                out.writeBytes("Result: " + result + "\n");
                System.out.println("From Client: " + result);
            } else {
                out.writeBytes("Invalid format. Use: number operator number");
            }
        }
        socket.close();
        server.close();
    }
}

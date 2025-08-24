
package computer_networking;


import java.io.*;
import java.net.*;

public class IPClassClient {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 4000);

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        System.out.println("Server Response: ");
        String line;
        while ((line = in.readLine()) != null) {
            System.out.println(line);
        }

        socket.close();
    }
}


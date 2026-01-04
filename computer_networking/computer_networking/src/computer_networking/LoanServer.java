
package computer_networking;
import java.io.*;
import java.net.*;

public class LoanServer {
    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(1236);
        System.out.println("Loan Server started. Waiting for client...");

        Socket socket = server.accept();
        System.out.println("Client connected!");
        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream()); 
        double annualRate = in.readDouble();
        int years = in.readInt();
        double loanAmount = in.readDouble();       
        double monthlyRate = annualRate / 1200;
        double monthlyPayment = loanAmount * monthlyRate / (1 - (1 / Math.pow(1 + monthlyRate, years * 12)));
//        double monthlyPayment = (loanAmount * monthlyRate * 
//                                    Math.pow(1 + monthlyRate, years*12)) /
//                                    (Math.pow(1 + monthlyRate, years*12) - 1);  
        double totalPayment = monthlyPayment * years * 12;
        out.writeDouble(monthlyPayment);
        out.writeDouble(totalPayment);

        System.out.println("Sent results to client.");

        socket.close();
        server.close();
    }
}



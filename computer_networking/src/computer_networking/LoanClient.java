package computer_networking;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class LoanClient {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("localhost", 1236);
        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Annual Interest Rate (%): ");
        double annualRate = sc.nextDouble();

        System.out.print("Enter Number of Years: ");
        int years = sc.nextInt();

        System.out.print("Enter Loan Amount: ");
        double loanAmount = sc.nextDouble();

        out.writeDouble(annualRate);
        out.writeInt(years);
        out.writeDouble(loanAmount);
        double monthlyPayment = in.readDouble();
        double totalPayment = in.readDouble();

        System.out.println("Annual Interest Rate: " + annualRate + "%");
        System.out.println("Years: " + years);
        System.out.println("Loan Amount: " + loanAmount);
        System.out.printf("Monthly Payment: %.2f\n", monthlyPayment);
        System.out.printf("Total Payment: %.2f\n", totalPayment);

        socket.close();
        sc.close();
    }
}



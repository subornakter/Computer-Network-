/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computer_networking;

/**
 *
 * @author User
 */
import java.net.*;
import java.io.*;
import java.util.Scanner;

public class SalaryClient {
    public static void main(String[] args) throws Exception {

        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("localhost");
        Scanner sc = new Scanner(System.in);

        System.out.print("Base Salary: ");
        double base = sc.nextDouble();
        System.out.print("House Rent: ");
        double rent = sc.nextDouble();
        System.out.print("Incentive %: ");
        double inc = sc.nextDouble();

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        DataOutputStream out = new DataOutputStream(baos);
        out.writeDouble(base);
        out.writeDouble(rent);
        out.writeDouble(inc);

        byte[] data = baos.toByteArray();
        DatagramPacket packet =
                new DatagramPacket(data, data.length, address, 7000);
        socket.send(packet);

        byte[] buffer = new byte[1024];
        DatagramPacket reply =
                new DatagramPacket(buffer, buffer.length);
        socket.receive(reply);

        DataInputStream in =
                new DataInputStream(
                        new ByteArrayInputStream(reply.getData()));
        System.out.println("Total Salary: " + in.readDouble());

        socket.close();
    }
}


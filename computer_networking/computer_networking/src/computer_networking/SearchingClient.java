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

public class SearchingClient {
    public static void main(String[] args) throws Exception {

        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("localhost");
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        DataOutputStream out = new DataOutputStream(baos);

        out.writeInt(n);
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++)
            out.writeInt(sc.nextInt());

        System.out.print("Enter element to search: ");
        out.writeInt(sc.nextInt());

        byte[] data = baos.toByteArray();
        DatagramPacket packet =
                new DatagramPacket(data, data.length, address, 6000);
        socket.send(packet);

        byte[] buffer = new byte[1024];
        DatagramPacket reply =
                new DatagramPacket(buffer, buffer.length);
        socket.receive(reply);

        System.out.println("Result: " +
                new String(reply.getData(), 0, reply.getLength()));

        socket.close();
    }
}
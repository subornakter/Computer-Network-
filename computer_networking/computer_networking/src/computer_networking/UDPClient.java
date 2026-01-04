/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computer_networking;

import java.net.*;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class UDPClient {

    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("localhost");
        Scanner sc = new Scanner(System.in);
        String msg = sc.nextLine();
        byte[] data = msg.getBytes();
        DatagramPacket packet = new DatagramPacket(data, data.length, address, 5000);
        socket.send(packet);
        byte[] buffer = new byte[1024];
        DatagramPacket reply = new DatagramPacket(buffer, buffer.length);
        socket.receive(reply);

        System.out.println("Echo: "
                + new String(reply.getData(), 0, reply.getLength()));
        socket.close();

    }

}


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

public class SearchingServer {
    public static void main(String[] args) throws Exception {

        DatagramSocket socket = new DatagramSocket(6000);
        byte[] buffer = new byte[1024];

        DatagramPacket packet =
                new DatagramPacket(buffer, buffer.length);
        socket.receive(packet);

        DataInputStream in =
                new DataInputStream(
                        new ByteArrayInputStream(packet.getData()));

        int n = in.readInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = in.readInt();

        int key = in.readInt();

        boolean found = false;
        for (int x : arr)
            if (x == key) found = true;
         if (found) {
            System.out.println("Server: Element FOUND -> " + key);
        } else {
            System.out.println("Server: Element NOT FOUND -> " + key);
        }

        String result = found ? "Element Found" : "Element Not Found";
        byte[] sendData = result.getBytes();

        DatagramPacket reply =
                new DatagramPacket(
                        sendData,
                        sendData.length,
                        packet.getAddress(),
                        packet.getPort());

        socket.send(reply);
        socket.close();
    }
}


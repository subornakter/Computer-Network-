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

public class SalaryServer {
    public static void main(String[] args) throws Exception {

        DatagramSocket socket = new DatagramSocket(7000);
        byte[] buffer = new byte[1024];

        DatagramPacket packet =
                new DatagramPacket(buffer, buffer.length);
        socket.receive(packet);

        DataInputStream in =
                new DataInputStream(
                        new ByteArrayInputStream(packet.getData()));

        double base = in.readDouble();
        double rent = in.readDouble();
        double incentive = in.readDouble();

        double totalSalary =
                base + rent + (base * incentive / 100);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        DataOutputStream out = new DataOutputStream(baos);
        out.writeDouble(totalSalary);

        byte[] sendData = baos.toByteArray();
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


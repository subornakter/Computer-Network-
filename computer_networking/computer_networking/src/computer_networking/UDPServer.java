/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computer_networking;

import java.net.*;


/**
 *
 * @author User
 */
public class UDPServer {
    public static void main(String[] args) throws Exception {
    DatagramSocket socket =new DatagramSocket(5000);
    byte[] buffer =new byte[1024];
        System.out.println("UDP echo server started");
        while(true){
            DatagramPacket request=new DatagramPacket(buffer,buffer.length);
            socket.receive(request);
            DatagramPacket reply=new DatagramPacket(
            request.getData(),
            request.getLength(),
            request.getAddress(),
            request.getPort()
            
            );
            socket.send(reply);
        }
    } 
}

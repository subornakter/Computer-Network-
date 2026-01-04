/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computer_networking;

import java.io.*;
import java.net.*;
import java.util.Scanner;


public class practice {

    public static void main(String[] args) throws Exception {
    DatagramSocket socket=new DatagramSocket();
    InetAddress address=InetAddress.getByName("localhost");
    Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of elements: ");
        
    int n=sc.nextInt();
    ByteArrayOutputStream baos=new   ByteArrayOutputStream();
    DataOutputStream out=new DataOutputStream(baos);
    out.writeInt(n);
        System.out.println("Enter elements: ");
        for(int i=0;i<n;i++)
            out.writeInt(sc.nextInt());
        System.out.println("Search element: ");
        out.writeInt(sc.nextInt());
        byte[] data=baos.toByteArray();
            

    DatagramPacket packet=new DatagramPacket(data,data.length,address,5000);
    socket.send(packet);
    byte[] buffer=new byte[1024];
    DatagramPacket reply=new DatagramPacket(buffer,buffer.length);
    socket.receive(reply);
   System.out.println("Result: "+new String(reply.getData(),0,reply.getLength()));
            
    socket.close();
    
    
    

    }
}

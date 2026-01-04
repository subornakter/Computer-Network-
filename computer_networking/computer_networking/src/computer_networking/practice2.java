/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computer_networking;

import java.io.*;
import java.net.*;

/**
 *
 * @author User
 */
public class practice2 {

    public static void main(String[] args) throws Exception {
   DatagramSocket socket=new DatagramSocket(5000);
   byte[] buffer=new byte[1024];
        System.out.println("UDP conneted");

        DatagramPacket packet=new DatagramPacket(buffer,buffer.length);
        socket.receive(packet);
        DataInputStream in=new DataInputStream(new ByteArrayInputStream(packet.getData()));
        int n=in.readInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++)
            arr[i]=in.readInt();
        int key=in.readInt();
        boolean found=false;
        for(int x:arr)
            if(x==key) found=true;
        String res=found?"Element found":"not found";
        byte[] sendData=res.getBytes();
        DatagramPacket reply= new DatagramPacket(
        sendData,
                sendData.length,
                packet.getAddress(),
                packet.getPort()
        );
        
        socket.send(reply);
        socket.close();
        
        
        
        
        
        
    }

}

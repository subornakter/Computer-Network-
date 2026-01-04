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
public class IPtoBinary {
       public static void main(String[] args) throws Exception {
   String ip=InetAddress.getLocalHost().getHostAddress();
        System.out.println("ip Address: "+ ip);
        System.out.print("Binary IP: ");
        
        String[] parts=ip.split("\\.");
        for(int i=0;i<parts.length;i++){
            int num=Integer.parseInt(parts[i]);
            String binary=String.format("%8s",Integer.toBinaryString(num)).replace(' ','0');
            System.out.print(binary);
            if (i<3) System.out.print(".");
        }
    } 
}

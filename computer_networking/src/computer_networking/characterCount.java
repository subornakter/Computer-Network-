
package computer_networking;


import java.util.*;
import java.util.Scanner;

public class characterCount {
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Sender Side
        System.out.print("Enter number of frames: ");
        int n = sc.nextInt();
        sc.nextLine(); // clear newline

        StringBuilder transmitted = new StringBuilder();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter frame " + (i + 1) + ": ");
            String frame = sc.nextLine();
            transmitted.append(frame.length() + 1).append(frame);
        }

        System.out.println("Transmitted data: " + transmitted);

        // Receiver Side
        System.out.print("Enter received data: ");
        String data = sc.nextLine();

        int i = 0, frameNo = 1;
        List<Integer> sizes = new ArrayList<>();
       

        while (i < data.length()) {
            int len = data.charAt(i) - '0';  // get frame size
            sizes.add(len);
            String frame = data.substring(i + 1, i + len);
            System.out.println("Frame " + frameNo + ": " + frame);
            i += len;
            frameNo++;
        }
        System.out.print("Frame sizes are: ");
        for (int size : sizes) {
            System.out.print(size + " ");
        }
        
        System.out.println();
    }
}


package computer_networking;

import java.util.Scanner;

public class parity_check {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input the binary string
        System.out.print("Enter the string: ");
        String data = sc.nextLine();

        // Input parity choice
        System.out.println("Enter the choice\n1. even parity\n2. odd parity");
        int choice = sc.nextInt();

        // Count number of 1's
        int count = 0;
        for (int i = 0; i < data.length(); i++) {
            if (data.charAt(i) == '1') {
                count++;
            }
        }

        // Determine parity bit
        char parityBit = '0';
        if (choice == 1) { // Even parity
            parityBit = (count % 2 == 0) ? '0' : '1';
        } else if (choice == 2) { // Odd parity
            parityBit = (count % 2 == 0) ? '1' : '0';
        } else {
            System.out.println("Invalid choice!");
            return;
        }

        // Output the final string
        String result = data + parityBit;
        System.out.println("The string is " + result);
    }
}

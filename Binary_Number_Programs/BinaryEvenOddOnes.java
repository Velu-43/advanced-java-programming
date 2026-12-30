
import java.util.Scanner;

public class BinaryEvenOddOnes {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter decimal number: ");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("Enter a non-negative number");
            sc.close();
            return;
        }

        int temp = num;
        String binary = "";

        while (temp > 0) {
            int remainder = temp % 2;
            binary = remainder + binary;
            temp = temp / 2;
        }

        if (binary.equals("")) {
            binary = "0";
        }

        int count = 0;

        for (int i = 0; i < binary.length(); i++) {
            if (binary.charAt(i) == '1') {
                count++;
            }
        }

        System.out.println("Binary Number: " + binary);
        System.out.println("Number of 1s: " + count);

        if (count % 2 == 0) {
            System.out.println("Number of 1s is EVEN");
        } else {
            System.out.println("Number of 1s is ODD");
        }

        sc.close();
    }
}

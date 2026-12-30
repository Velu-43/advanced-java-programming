
import java.util.Scanner;

public class ConsecutiveOnes {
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
            binary = (temp % 2) + binary;
            temp = temp / 2;
        }

        if (binary.isEmpty()) {
            binary = "0";
        }

        int count = 0;
        int maxCount = 0;

        for (int i = 0; i < binary.length(); i++) {

            if (binary.charAt(i) == '1') {
                count++;

                if (count > maxCount) {
                    maxCount = count;
                }

            } else {
                count = 0;
            }
        }

        System.out.println("Binary Number: " + binary);
        System.out.println("Maximum Consecutive 1s: " + maxCount);

        sc.close();
    }
}

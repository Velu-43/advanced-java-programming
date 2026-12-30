
import java.util.Scanner;

public class BinaryOverflow {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter bit size: ");
        int n = sc.nextInt();

        System.out.print("Enter first binary number: ");
        String a = sc.next();

        System.out.print("Enter second binary number: ");
        String b = sc.next();

        if (n <= 0 || a.length() != n || b.length() != n
                || !a.matches("[01]+") || !b.matches("[01]+")) {
            System.out.println("Invalid input");
            sc.close();
            return;
        }

        int carry = 0;
        StringBuilder result = new StringBuilder();

        for (int i = n - 1; i >= 0; i--) {

            int sum = (a.charAt(i) - '0')
                    + (b.charAt(i) - '0') + carry;

            result.append(sum % 2);
            carry = sum / 2;
        }

        System.out.println("Binary Result: " + result.reverse());

        if (carry == 1) {
            System.out.println("Overflow Occurred");
        } else {
            System.out.println("No Overflow");
        }

        sc.close();
    }
}

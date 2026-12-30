
import java.util.Scanner;

public class BinarySubtraction {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        String a = sc.nextLine();

        System.out.print("Enter second binary number: ");
        String b = sc.nextLine();

        int n = Math.max(a.length(), b.length());

        a = String.format("%" + n + "s", a).replace(' ', '0');
        b = String.format("%" + n + "s", b).replace(' ', '0');

        StringBuilder complement = new StringBuilder();

        for (int i = 0; i < n; i++) {
            complement.append(b.charAt(i) == '0' ? '1' : '0');
        }

        StringBuilder result = new StringBuilder();
        int carry = 1;

        for (int i = n - 1; i >= 0; i--) {

            int sum = (a.charAt(i) - '0')
                    + (complement.charAt(i) - '0')
                    + carry;

            result.append(sum % 2);
            carry = sum / 2;
        }

        System.out.println("Subtraction Result: " + result.reverse());

        sc.close();
    }
}

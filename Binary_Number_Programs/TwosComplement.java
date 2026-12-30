
import java.util.Scanner;

public class TwosComplement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter binary number: ");
        String binary = sc.nextLine();

        if (binary.isEmpty() || !binary.matches("[01]+")) {
            System.out.println("Invalid Binary Number");
            sc.close();
            return;
        }

        int n = binary.length();

        StringBuilder complement = new StringBuilder();

        // Find 1's complement
        for (int i = 0; i < n; i++) {
            complement.append(
                binary.charAt(i) == '0' ? '1' : '0'
            );
        }

        // Find 2's complement
        StringBuilder twos = new StringBuilder();
        int carry = 1;

        for (int i = n - 1; i >= 0; i--) {

            int sum = (complement.charAt(i) - '0') + carry;

            twos.append(sum % 2);
            carry = sum / 2;
        }

        String result = twos.reverse().toString();

        System.out.println("1's Complement: " + complement);
        System.out.println("2's Complement: " + result);

        // Verification
        int verifyCarry = 0;
        StringBuilder verify = new StringBuilder();

        for (int i = n - 1; i >= 0; i--) {

            int sum = (binary.charAt(i) - '0')
                    + (result.charAt(i) - '0')
                    + verifyCarry;

            verify.append(sum % 2);
            verifyCarry = sum / 2;
        }

        String verification = verify.reverse().toString();

        System.out.println("Verification Result: " + verification);

        if (verifyCarry == 1 && verification.matches("0+")) {
            System.out.println("Verification Successful");
        } else if (binary.matches("0+")
                && verification.matches("0+")
                && verifyCarry == 0) {
            System.out.println("Verification Successful (Zero Input)");
        } else {
            System.out.println("Verification Failed");
        }

        sc.close();
    }
}


import java.util.Scanner;

public class BinaryToDecimal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter binary number: ");
        String binary = sc.nextLine();

        long decimal = 0;

        for (int i = 0; i < binary.length(); i++) {

            char bit = binary.charAt(i);

            if (bit != '0' && bit != '1') {
                System.out.println("Invalid Binary Number");
                sc.close();
                return;
            }

            decimal = decimal * 2 + (bit - '0');
        }

        System.out.println("Decimal Number: " + decimal);

        sc.close();
    }
}

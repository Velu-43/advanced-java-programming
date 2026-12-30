
import java.util.Scanner;

public class HexadecimalParity {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hexadecimal number: ");
        String hex = sc.nextLine().trim().toUpperCase();

        if (hex.startsWith("0X")) {
            hex = hex.substring(2);
        }

        if (hex.isEmpty() || !hex.matches("[0-9A-F]+")) {
            System.out.println("Invalid Hexadecimal Number");
            sc.close();
            return;
        }

        char last = hex.charAt(hex.length() - 1);

        if ("02468ACE".indexOf(last) != -1) {
            System.out.println("The number is EVEN");
        } else {
            System.out.println("The number is ODD");
        }

        sc.close();
    }
}

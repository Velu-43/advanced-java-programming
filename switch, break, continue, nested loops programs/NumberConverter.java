import java.util.Scanner;

class NumberConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a decimal number: ");
        int n = sc.nextInt();

        System.out.println("1. Binary");
        System.out.println("2. Octal");
        System.out.println("3. Hexadecimal");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        String result = "";
        int num = n;

        switch (choice) {
            case 1:
                if (num == 0) {
                    result = "0";
                }
                while (num > 0) {
                    result = (num % 2) + result;
                    num /= 2;
                }
                System.out.println("Binary: " + result);
                break;

            case 2:
                if (num == 0) {
                    result = "0";
                }
                while (num > 0) {
                    result = (num % 8) + result;
                    num /= 8;
                }
                System.out.println("Octal: " + result);
                break;

            case 3:
                char[] hex = "0123456789ABCDEF".toCharArray();

                if (num == 0) {
                    result = "0";
                }
                while (num > 0) {
                    result = hex[num % 16] + result;
                    num /= 16;
                }
                System.out.println("Hexadecimal: " + result);
                break;

            default:
                System.out.println("Invalid choice");
        }
    }
}
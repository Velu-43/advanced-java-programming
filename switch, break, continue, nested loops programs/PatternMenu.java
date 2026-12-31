import java.util.Scanner;

class PatternMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1. Right Triangle");
            System.out.println("2. Inverted Triangle");
            System.out.println("3. Hollow Square");
            System.out.println("4. Number Pyramid");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            if (ch == 5)
                break;

            System.out.print("Enter size: ");
            int n = sc.nextInt();

            switch (ch) {

                case 1:
                    for (int i = 1; i <= n; i++) {
                        for (int j = 1; j <= i; j++)
                            System.out.print("* ");
                        System.out.println();
                    }
                    break;

                case 2:
                    for (int i = n; i >= 1; i--) {
                        for (int j = 1; j <= i; j++)
                            System.out.print("* ");
                        System.out.println();
                    }
                    break;

                case 3:
                    for (int i = 1; i <= n; i++) {
                        for (int j = 1; j <= n; j++) {
                            if (i == 1 || i == n ||
                                j == 1 || j == n)
                                System.out.print("* ");
                            else
                                System.out.print("  ");
                        }
                        System.out.println();
                    }
                    break;

                case 4:
                    for (int i = 1; i <= n; i++) {

                        for (int j = 1; j <= n - i; j++)
                            System.out.print(" ");

                        for (int j = 1; j <= i; j++)
                            System.out.print(j);

                        for (int j = i - 1; j >= 1; j--)
                            System.out.print(j);

                        System.out.println();
                    }
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }

        System.out.println("Program terminated");
    }
}
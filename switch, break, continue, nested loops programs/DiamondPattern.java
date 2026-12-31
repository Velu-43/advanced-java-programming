import java.util.Scanner;

class DiamondPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= 2 * n - 1; i++) {

            int stars;

            if (i <= n)
                stars = i;
            else
                stars = 2 * n - i;

            if (stars < 1)
                break;

            for (int j = 1; j <= n - stars; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= 2 * stars - 1; j++) {

                if (j > 2 * stars - 1)
                    continue;

                System.out.print("*");
            }

            System.out.println();
        }
    }
}
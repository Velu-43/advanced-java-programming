import java.util.Scanner;

class GradeAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter grade (A, B, C, D, F): ");
        char grade = sc.next().toUpperCase().charAt(0);

        switch (grade) {
            case 'A':
                System.out.println("Excellent Performance");
                System.out.println("Keep it up!");
                break;

            case 'B':
                System.out.println("Very Good Performance");
                System.out.println("Well done!");
                break;

            case 'C':
                System.out.println("Good Performance");
                System.out.println("You can improve further.");
                break;

            case 'D':
                System.out.println("Average Performance");
                System.out.println("Work harder.");
                break;

            case 'F':
                System.out.println("Fail");
                System.out.println("Practice more.");
                break;

            default:
                System.out.println("Invalid Grade");
        }
    }
}
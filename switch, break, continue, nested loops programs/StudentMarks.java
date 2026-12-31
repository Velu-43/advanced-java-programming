import java.util.Scanner;

class StudentMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sum = 0, count = 0;

        for (int i = 1; i <= 10; i++) {

            System.out.print("Enter marks of student " + i + ": ");
            int marks = sc.nextInt();

            if (marks == -1)
                break;

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks");
                continue;
            }

            sum += marks;
            count++;
        }

        if (count > 0)
            System.out.println("Average = " + (sum / (double) count));
        else
            System.out.println("No valid marks entered");
    }
}

import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of grades: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Please enter a valid number of grades.");
            sc.close();
            return;
        }

        double[] grades = new double[n];
        double total = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Enter grade " + (i + 1) + ": ");
            grades[i] = sc.nextDouble();
            total += grades[i];
        }

        double average = total / n;

        System.out.println("Total Marks: " + total);
        System.out.printf("Average Grade: %.2f%n", average);

        sc.close();
    }
}

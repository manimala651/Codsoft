import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int total = 0;

        System.out.print("Enter marks for Tamil: ");
        int tamil = sc.nextInt();

        System.out.print("Enter marks for English: ");
        int english = sc.nextInt();

        System.out.print("Enter marks for Maths: ");
        int maths = sc.nextInt();

        System.out.print("Enter marks for Science: ");
        int science = sc.nextInt();

        System.out.print("Enter marks for Social: ");
        int social = sc.nextInt();

        total = tamil + english + maths + science + social;

        double average = total / 5.0;

        String grade;

        if (average >= 90) {
            grade = "A";
        } else if (average >= 75) {
            grade = "B";
        } else if (average >= 60) {
            grade = "C";
        } else if (average >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }
        System.out.println("\n----- RESULT -----");
        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);

        sc.close();
    }
}
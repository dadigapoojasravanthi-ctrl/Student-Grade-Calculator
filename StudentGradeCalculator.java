import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String studentName;
        int[] marks = new int[5];
        int total = 0;
        double average;
        String grade;
        String result = "PASS";

        System.out.println("===== STUDENT GRADE CALCULATOR =====");

        System.out.print("Enter Student Name: ");
        studentName = sc.nextLine();

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter marks for Subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();

            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid marks! Please enter marks between 0 and 100.");
                i--;
                continue;
            }

            total += marks[i];

            if (marks[i] < 35) {
                result = "FAIL";
            }
        }

        average = total / 5.0;

        if (average >= 90)
            grade = "A+";
        else if (average >= 80)
            grade = "A";
        else if (average >= 70)
            grade = "B";
        else if (average >= 60)
            grade = "C";
        else if (average >= 50)
            grade = "D";
        else
            grade = "F";

        System.out.println("\n===== RESULT =====");
        System.out.println("Student Name : " + studentName);
        System.out.println("Total Marks  : " + total + "/500");
        System.out.printf("Average      : %.2f\n", average);
        System.out.printf("Percentage   : %.2f%%\n", average);
        System.out.println("Grade        : " + grade);
        System.out.println("Result       : " + result);

        sc.close();
    }
}
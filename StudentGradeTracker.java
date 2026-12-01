import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        String[] names = new String[n];
        int[] marks = new int[n];

        int total = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {

            System.out.print("\nEnter student name: ");
            names[i] = sc.next();

            System.out.print("Enter marks: ");
            marks[i] = sc.nextInt();

            total += marks[i];

            if (marks[i] > highest) {
                highest = marks[i];
            }

            if (marks[i] < lowest) {
                lowest = marks[i];
            }
        }

        double average = (double) total / n;

        System.out.println("\n===== STUDENT GRADE REPORT =====");

        for (int i = 0; i < n; i++) {

    String grade;

    if (marks[i] >= 90) {
        grade = "A Grade";
    }
    else if (marks[i] >= 80) {
        grade = "B Grade";
    }
    else if (marks[i] >= 70) {
        grade = "C Grade";
    }
    else if (marks[i] >= 60) {
        grade = "D Grade";
    }
    else {
        grade = "F Grade";
    }

    System.out.println(
        names[i] + " - " + marks[i] + " - " + grade
    );
}
        System.out.println("-------------------------------");
        System.out.println("Average Marks: " + average);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);

        sc.close();
    }
}
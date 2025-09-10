
import java.util.Scanner;

public class student {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] subjects = {"Physics", "Chemistry", "Mathematics"};
        int[][] marks = new int[5][3];
        String[] grades = new String[5];

        for (int i = 0; i < marks.length; i++) {
            System.out.println("Enter marks for Student " + (i + 1) + ":");
            for (int j = 0; j < subjects.length; j++) {
                System.out.print("  " + subjects[j] + ": ");
                marks[i][j] = scanner.nextInt();
            }
        }
        for (int i = 0; i < marks.length; i++) {
            int total = 0;
            for (int j = 0; j < marks[i].length; j++) {
                total += marks[i][j];
            }
            double percentage = total / 3.0;
            if (percentage >= 60) {
                grades[i] = "A";
            } else if (percentage >= 50) {
                grades[i] = "B";
            } else if (percentage >= 40) {
                grades[i] = "C";
            } else {
                grades[i] = "D";
            }
        }

        System.out.println("\nStudent Results:");
        for (int i = 0; i < marks.length; i++) {
            System.out.print("Student " + (i + 1) + ": ");
            for (int j = 0; j < subjects.length; j++) {
                System.out.print(subjects[j] + " - " + marks[i][j] + " | ");
            }
            System.out.println("Percentage: " + (marks[i][0] + marks[i][1] + marks[i][2]) / 3.0 + "% | Grade: " + grades[i]);
        }

        scanner.close();
    }
}

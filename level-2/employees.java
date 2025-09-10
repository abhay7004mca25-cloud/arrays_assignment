
import java.util.Scanner;

public class employees {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[] oldSalary = new double[10];
        double[] yearsOfService = new double[10];
        double[] bonus = new double[10];
        double[] newSalary = new double[10];

        double totalBonus = 0;
        double totalOldSalary = 0;
        double totalNewSalary = 0;

        for (int i = 0; i < 10; i++) {
            System.out.print("Enter the old salary of employee " + (i + 1) + ": ");
            oldSalary[i] = scanner.nextDouble();

            System.out.print("Enter the years of service of employee " + (i + 1) + ": ");
            yearsOfService[i] = scanner.nextDouble();

            if (oldSalary[i] < 0 || yearsOfService[i] < 0) {
                System.out.println("Invalid input. Please enter positive values.");
                i--;
                continue;
            }

            if (yearsOfService[i] > 5) {
                bonus[i] = oldSalary[i] * 0.05;
            } else {
                bonus[i] = oldSalary[i] * 0.02;
            }

            newSalary[i] = oldSalary[i] + bonus[i];

            totalBonus += bonus[i];
            totalOldSalary += oldSalary[i];
            totalNewSalary += newSalary[i];
        }

        System.out.println("Total bonus payout: " + totalBonus);
        System.out.println("Total old salary: " + totalOldSalary);
        System.out.println("Total new salary: " + totalNewSalary);

        scanner.close();
    }
}

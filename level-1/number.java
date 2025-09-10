
import java.util.Scanner;

public class number {

    public static void main(String[] args) {

        int[] numbers = new int[5];
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter 5 numbers:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        System.out.println("\nChecking each number:");
        for (int number : numbers) {
            if (number > 0) {
                System.out.print("The number " + number + " is positive and ");
                if (number % 2 == 0) {
                    System.out.println("is an even number.");
                } else {
                    System.out.println("is an odd number.");
                }
            } else if (number < 0) {
                System.out.println("The number " + number + " is negative.");
            } else {
                System.out.println("The number " + number + " is zero.");
            }
        }
        int firstElement = numbers[0];
        int lastElement = numbers[numbers.length - 1];

        System.out.println("\nComparing the first and last elements:");
        if (firstElement == lastElement) {
            System.out.println("The first element (" + firstElement + ") is equal to the last element (" + lastElement + ").");
        } else if (firstElement > lastElement) {
            System.out.println("The first element (" + firstElement + ") is greater than the last element (" + lastElement + ").");
        } else {
            System.out.println("The first element (" + firstElement + ") is less than the last element (" + lastElement + ").");
        }

        scanner.close();
    }
}

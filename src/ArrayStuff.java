import java.util.Random;
import java.util.Scanner;

public class ArrayStuff {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        Random rnd = new Random();

        // Task 1: Create an array of 100 integers
        int[] dataPoints = new int[100];

        // Task 2: Fill the array with random numbers 1-100
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1;
        }

        // Task 3: Display array values
        System.out.println("The values in dataPoints are:");

        for (int i = 0; i < dataPoints.length; i++) {
            System.out.print(dataPoints[i]);

            if (i < dataPoints.length - 1) {
                System.out.print(" | ");
            }
        }

        System.out.println();

        // Task 4: Calculate sum and average
        int sum = 0;

        for (int i = 0; i < dataPoints.length; i++) {
            sum += dataPoints[i];
        }

        double average = (double) sum / dataPoints.length;

        System.out.println("\nThe sum of dataPoints is: " + sum);
        System.out.println("The average of dataPoints is: " + average);

        // Task 5: Get a number from the user
        int searchValue = SafeInput.getRangedInt(
                in,
                1,
                100,
                "Enter a number to search for"
        );

        // Task 6: Count occurrences
        int count = 0;

        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == searchValue) {
                count++;
            }
        }

        System.out.println("The value " + searchValue +
                " was found " + count + " times in the array.");

        // Task 7: Find the first occurrence
        int findValue = SafeInput.getRangedInt(
                in,
                1,
                100,
                "Enter another number to search for"
        );

        int position = -1;

        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == findValue) {
                position = i;
                break;
            }
        }

        if (position != -1) {
            System.out.println("The value " + findValue +
                    " was found at array index " + position + ".");
        }
        else {
            System.out.println("The value " + findValue +
                    " was not found in the array.");
        }

        // Task 8: Find minimum and maximum
        int min = dataPoints[0];
        int max = dataPoints[0];

        for (int i = 1; i < dataPoints.length; i++) {

            if (dataPoints[i] < min) {
                min = dataPoints[i];
            }

            if (dataPoints[i] > max) {
                max = dataPoints[i];
            }
        }

        System.out.println("The minimum value in dataPoints is: " + min);
        System.out.println("The maximum value in dataPoints is: " + max);

        // Task 9: Test the getAverage method
        System.out.println("Average of dataPoints using getAverage is: "
                + getAverage(dataPoints));

        in.close();
    }

    // Task 9: Method to calculate the average
    public static double getAverage(int[] values) {

        int sum = 0;

        for (int i = 0; i < values.length; i++) {
            sum += values[i];
        }

        return (double) sum / values.length;
    }
}
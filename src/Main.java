//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;  // For Scanner and Random

import static java.lang.System.in;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rnd = new Random();

        // Task 1 //
        // Declare an array of 100 integers
        int[] dataPoints = new int[100];

        System.out.println("The random array name 'dataPoints' has been " + " created with length of: " + dataPoints.length);
        System.out.println("\nData Points (100 random numbers 1–100):");

        System.out.println(" ===========================================================");

        boolean useRandom = SafeInput.getYNConfirm(in, "Do you want to auto-fill with random numbers?");
        if (useRandom) {
            // Fill with random numbers 1–100
            for (int i = 0; i < dataPoints.length; i++) {
                dataPoints[i] = rnd.nextInt(100) + 1;
            }
            System.out.println("\n This Array filled with random numbers!");
        } else {
            // Fill manually using SafeInput
            for (int i = 0; i < dataPoints.length; i++) {
                dataPoints[i] = SafeInput.getRangedInt(in, "Enter integer #" + (i + 1), 1, 100);
            }
            System.out.println("\n This Array was filled using manual inputs!");
        }
        // Display the array contents
        System.out.println("\nData Points:");

        for (int num : dataPoints) {
            System.out.print(num + " ");
        }
        System.out.println();

        for (int i = 0; i < dataPoints.length; i++) {
            //  System.out.printf("%-5d %3d%n", i, dataPoints[i]);
        }
        System.out.println("\n ========== Done! =========================");

        // Task 2

        // Declare the array
        dataPoints = new int[100];

        // Regular for loop to fill array with random numbers 1–100
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1; // random number between 1 and 100
        }
        // Optional: print to verify
        for (int i = 0; i < dataPoints.length; i++) {
            System.out.printf("dataPoints[%d] = %d%n", i, dataPoints[i]);

            // Declare an array of 100 integers
            // Table header
            System.out.printf("%-10s%-10s%n", "Index", "Value");
            System.out.println("--------------------");

            // Regular for loop: initialize and print each element
            for (i = 0; i < dataPoints.length; i++) {
                dataPoints[i] = rnd.nextInt(100) + 1; // random number 1–100
                System.out.printf("%-10d%-10d%n", i, dataPoints[i]);

                System.out.printf("%-10s%-10s%n", "Index", "Value");
                System.out.println("--------------------");

                for (i = 0; i < dataPoints.length; i++) {
                    dataPoints[i] = rnd.nextInt(100) + 1; // random number between 1 and 100
                    System.out.printf("%-10d%-10d%n", i, dataPoints[i]);
                }

                // Confirmation of completion
                System.out.println("\nArray initialized with random values between 1 and 100!");
                System.out.println(" ========================-----=========================");

                // Task 3

                dataPoints = new int[100];

                //  First loop — initialize array with random numbers 1–100
                for (i = 0; i < dataPoints.length; i++) {
                    dataPoints[i] = rnd.nextInt(100) + 1; // random number between 1 and 100
                }

                //  Second loop — display all values on one line separated by " | "
                System.out.println("\nData Points:");
                for (i = 0; i < dataPoints.length; i++) {
                    System.out.print(dataPoints[i]);

                    // Print separator only between numbers (not after the last one)
                    if (i < dataPoints.length - 1) {
                        System.out.print(" | ");
                    }
                    //  Display values separated by " | "
                    System.out.println("\nData Points:");
                    for (i = 0; i < dataPoints.length; i++) {
                        System.out.print(dataPoints[i]);
                        if (i < dataPoints.length - 1) {
                            System.out.print(" | ");
                        }
                    }
                    System.out.println();
                }

                // Move to new line after printing all values
                System.out.println();
                System.out.println(" ==================== || ================");
            }
        }

        // Task 4 //

        dataPoints = new int[100];

        // Initialize array with random numbers 1–100
        //for (int i = 0; i < dataPoints.length; i++) {
        // dataPoints[i] = rnd.nextInt(100) + 1;
        // }

        //  Loop to calculate sum and average
        int sum = 0;
        for (int value : dataPoints) {
            sum += value;
        }

        double average = (double) sum / dataPoints.length;

        // Using SafeInput
        // Ask user if they want to auto-fill the array with random numbers
        useRandom = SafeInput.getYNConfirm(in, "Do you want to auto-fill with random numbers?");

        //  Initialize array
        for (int i = 0; i < dataPoints.length; i++) {
            if (useRandom) {
                dataPoints[i] = rnd.nextInt(100) + 1; // random value 1–100
            } else {
                dataPoints[i] = SafeInput.getRangedInt(in, "Enter integer #" + (i + 1), 1, 100);
            }
        }

        //  Display values separated by " | "
        //System.out.println("\nData Points:");
        for (int i = 0; i < dataPoints.length; i++) {
            System.out.print(dataPoints[i]);
            if (i < dataPoints.length - 1) {
                System.out.print(" | ");
            }
        }
        System.out.println();

        // Calculate sum and average
        sum = 0;
        for (int value : dataPoints) {
            sum += value;
        }
        average = (double) sum / dataPoints.length;

        //  Display results
        System.out.println("\n------------------------------------");
        System.out.printf("The sum of random array dataPoints: %d%n", +sum);
        System.out.printf("The random array average of dataPoints is: %.2f%n", average);
        System.out.println("---======================================------===============");

        // Part 2- Task 5 //

        // Prompt for an integer between 1 and 100
        int userNumber = SafeInput.getRangedInt(in, " Please enter a number", 1, 100);
        System.out.println("You entered: " + userNumber);

        // Linear scan example using a for loop
        System.out.println("\nPerforming a linear scan from 1 to 100:");
        for (int i = 1; i <= 100; i++) {
            System.out.println("Searching data value: " + i);
            if (i == userNumber) {
                System.out.println("Found your value (" + userNumber + ") at position: " + i);
                //  break; // Exit the loop once the value is found

                System.out.println("================================");
                // Declare an array of 100 integers
                // dataPoints = new int[100];

                // Fill array with random values 1–100
                // for (i = 0; i < dataPoints.length; i++) {
                //    dataPoints[i] = rnd.nextInt(100) + 1;
            }

            // Optional: prompt the user for a ranged integer (just to use SafeInput)
            int userNum = SafeInput.getRangedInt(in, "Enter an integer between 1 and 100", 1, 100);
            System.out.printf("You entered: %d%n", userNum);

            // Display the 100 data points in a table using printf
            System.out.println("\nData Points (100 values between 1–100):");

            for (i = 0; i < dataPoints.length; i++) {
                System.out.printf("%5d", dataPoints[i]); // right-aligned in 5 spaces

                // Print 10 numbers per line for readability
                if ((i + 1) % 10 == 0) {
                    System.out.println();

                }
            }
        }
        System.out.println(" =============================================-------");

        // Task 6//

        // Declare an array of 100 integers
        dataPoints = new int[100];

        // Initialize array with random values between 1 and 100
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1;
        }

        //  Prompt the user for an integer between 1 and 100
        int userValue = SafeInput.getRangedInt(in, "Enter an integer to search for", 1, 100);

        //  Display the array neatly in 10 columns using printf
        System.out.println("\nData Points (100 random numbers 1–100):");
        for (int i = 0; i < dataPoints.length; i++) {
            System.out.printf("%5d", dataPoints[i]);
            if ((i + 1) % 10 == 0) {
                System.out.println(); // new line every 10 numbers
            }
        }

        //  Loop to count how many times the user's value appears
        int count = 0;
        for (int num : dataPoints) {
            if (num == userValue) {
                count++;
            }
        }

        // Display feedback clearly, echoing the searched value
        System.out.println("\n------------------------------------");
        if (count > 0) {
            System.out.printf("The value %d was found %d time(s) in the array.%n", userValue, count);
        } else {
            System.out.printf("The value %d was NOT found in the array.%n", userValue);
        }
        System.out.println("------------------------------------");
        System.out.println(" ======== ===================");

        // Task 7 //

        // Declare and initialize the array with random values between 1 and 100
        dataPoints = new int[100];
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1;
        }

        // Display array in a 10x10 table
        System.out.println("\nData Points (100 random integers 1–100):");
        for (int i = 0; i < dataPoints.length; i++) {
            System.out.printf("%5d", dataPoints[i]);
            if ((i + 1) % 10 == 0) {
                System.out.println();
            }
        }

        //  Prompt user for value to count using existing SafeInput method
        int searchValue = SafeInput.getRangedInt(in, "\nEnter an integer to count its occurrences", 1, 100);

        // Count how many times the number appears
        count = 0;
        for (int num : dataPoints) {
            if (num == searchValue) {
                count++;
            }
        }

        System.out.println("\n------------------------------------");
        System.out.printf("The value %d was found %d time(s) in the array.%n", searchValue, count);
        System.out.println("------------------------------------");

        //  Prompt user for another value to find its first position
        int findValue = SafeInput.getRangedInt(in, "\nEnter another integer to find its first position", 1, 100);

        //  Loop to find first occurrence (short-circuit using break)
        int position = -1;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == findValue) {
                position = i;
                break;          // stop loop when position is found
            }
        }
        //  Display echoed feedback
        System.out.println("\n------------------------------------");
        if (position != -1) {
            System.out.printf("The value %d was first found at array index position %d.%n", findValue, position);
        } else {
            System.out.printf("The value %d was NOT found in the array.%n", findValue);
        }
        System.out.println("------------------------------------");
        System.out.println(" ======= ==========  ================");

        // Task 8 //

        //  Display array dataPoints
        System.out.println("\nData Points (100 random integers 1–100):");
        for (int i = 0; i < dataPoints.length; i++) {
            System.out.printf("%5d", dataPoints[i]);
            if ((i + 1) % 10 == 0)
                System.out.println();
        }
        //  Use SafeInput.getRangedInt to get a valid search range
        int lowRange = SafeInput.getRangedInt(in, "\nEnter the LOW end of the range", 1, 100);
        int highRange = SafeInput.getRangedInt(in, "Enter the HIGH end of the range", lowRange, 100);

        //  Initialize min and max within the specified range
        Integer min = null;
        Integer max = null;

        //  Loop through dataPoints to find values within the range and track min/max
        for (int value : dataPoints) {
            if (value >= lowRange && value <= highRange) {
                if (min == null || value < min) {
                    min = value;
                }
                if (max == null || value > max) {
                    max = value;
                }
            }
        }

        //  Display results clearly
        System.out.println("\n------------------------------------");
        if (min != null && (max != null)) {
            System.out.printf("Within your range [%d - %d]:%n", lowRange, highRange);
            System.out.printf("The minimum value is: %d%n", min);
            System.out.printf("The maximum value is: %d%n", max);
        } else {
            System.out.printf("No values found in the range [%d - %d].%n", lowRange, highRange);
        }
        System.out.println("------------------------------------");

        //  Declare and fill the array with random values between 1 and 100
        dataPoints = new int[100];
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1;
        }

        //  Display the array (10 numbers per line)
        System.out.println("\nData Points (100 random integers 1–100):");
        for (int i = 0; i < dataPoints.length; i++) {
            System.out.printf("%5d", dataPoints[i]);
            if ((i + 1) % 10 == 0)
                System.out.println();
        }

        //  Prompt user to enter an integer value)
        int userVal = SafeInput.getRangedInt(in, "\n please enter a value between 1 and 100", 1, 100);

        //  Initialize min and max using the first element of the array
        min = dataPoints[0];
        max = dataPoints[0];

        //  Loop through the rest of the array to find min and max
        for (int i = 1; i < dataPoints.length; i++) {
            if (dataPoints[i] < min) {
                min = dataPoints[i];
            }
            if (dataPoints[i] > max) {
                max = dataPoints[i];
            }
        }

        System.out.println("\n------------------------------------");
        System.out.printf("You entered: %d%n", userVal);
        System.out.printf("The minimum value in the dataPoints array is: %d%n", min);
        System.out.printf("The maximum value in the dataPoints array is: %d%n", max);

        System.out.println("------- =====================---------------");

        // Task 9 //

        dataPoints = new int[100];
        // Populate dataPoints with some sample values for testing
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = i + 1;
        }
        System.out.printf("The Average of dataPoints is: %.2f%n", getAverage(dataPoints));

    }

    /**
     * Calculates the average of an array of integer values.
     *
     * @param values The array of integer values.
     * @return The average of the values as a double.
     */
    public static double getAverage(int[] values) {
        if (values == null || values.length == 0) {
            return 0.0; // Handle empty or null array case
        }

        long sum = 0; // Use long to prevent potential overflow for large sums
        for (int value : values) {
            sum += value;
        }

        return (double) sum / values.length;
    }
}



public class getAverage {

    public static void main(String[] args) {
        int[] dataPoints = new int[100];
        // Populate dataPoints with some sample values for testing
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = i + 1; // Example: 1, 2, ..., 100
        }

        System.out.println("Average of dataPoints is: " + getAverage(dataPoints));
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

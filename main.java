public class Main {
    public static int sumOfOdds(int[] values) {
        int sum = 0;
        for (int num : values) {
            if (num % 2 != 0) {
                sum += num;
            }
        }
        return sum;
    }

    // Method to return an array containing min and max values
    public static int[] getMinAndMax(int[] values) {
        int min = values[0];
        int max = values[0];
        for (int num : values) {
            if (num < min) min = num;
            if (num > max) max = num;
        }
        return new int[]{min, max};
    }

    // Method to compute the range (max - min)
    public static int range(int[] values) {
        int[] minMax = getMinAndMax(values);
        return minMax[1] - minMax[0];
    }

    // Method to find and return the second largest value in the array
    public static int getSecondLargest(int[] values) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int num : values) {
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num != largest) {
                secondLargest = num;
            }
        }
        return secondLargest;
    }

    // Method to return an array of differences between contiguous pairs
    public static int[] getDifferences(int[] values) {
        int[] differences = new int[values.length - 1];
        for (int i = 0; i < values.length - 1; i++) {
            differences[i] = values[i + 1] - values[i];
        }
        return differences;
    }

    // Testing the methods
    public static void main(String[] args) {
        int[] myArray = {3, 7, 6, 2, 9, 0, 4, 8};

        System.out.println("Sum of odds: " + sumOfOdds(myArray));
        System.out.println("Min and Max: " + java.util.Arrays.toString(getMinAndMax(myArray)));
        System.out.println("Range: " + range(myArray));
        System.out.println("Second Largest: " + getSecondLargest(myArray));
        System.out.println("Differences: " + java.util.Arrays.toString(getDifferences(myArray)));
    }
}

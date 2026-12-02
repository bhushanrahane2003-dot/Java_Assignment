import java.util.Scanner;

/**
 * Demonstrates core 1D integer array operations:
 * storing elements, displaying them, computing sum and average,
 * finding largest and smallest values, and searching for a target element.
 */
public class ArrayOperationsDemo {

    public static void main(String[] args) {
        int[] numbers = {42, 17, 89, 5, 63, 28, 94, 12};

        System.out.println("=== 1D Integer Array Operations ===");
        displayArray(numbers);

        int sum = calculateSum(numbers);
        double average = calculateAverage(numbers);
        int largest = findLargest(numbers);
        int smallest = findSmallest(numbers);

        System.out.println("Sum      : " + sum);
        System.out.printf("Average  : %.2f%n", average);
        System.out.println("Largest  : " + largest);
        System.out.println("Smallest : " + smallest);

        int targetPresent = 63;
        int targetMissing = 100;
        printSearchResult(numbers, targetPresent);
        printSearchResult(numbers, targetMissing);

        // Optional interactive search if stdin is available
        if (args.length > 0 && "--interactive".equals(args[0])) {
            runInteractiveMode();
        }
    }

    public static void displayArray(int[] arr) {
        System.out.print("Elements : [");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public static int calculateSum(int[] arr) {
        int sum = 0;
        for (int value : arr) {
            sum += value;
        }
        return sum;
    }

    public static double calculateAverage(int[] arr) {
        if (arr.length == 0) {
            return 0.0;
        }
        return (double) calculateSum(arr) / arr.length;
    }

    public static int findLargest(int[] arr) {
        if (arr.length == 0) {
            throw new IllegalArgumentException("Array must not be empty.");
        }
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    public static int findSmallest(int[] arr) {
        if (arr.length == 0) {
            throw new IllegalArgumentException("Array must not be empty.");
        }
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }

    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    private static void printSearchResult(int[] arr, int target) {
        int index = linearSearch(arr, target);
        if (index != -1) {
            System.out.println("Search " + target + " : Found at index " + index);
        } else {
            System.out.println("Search " + target + " : Not found in array");
        }
    }

    private static void runInteractiveMode() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("\nEnter number of elements: ");
            int count = scanner.nextInt();
            int[] custom = new int[count];
            for (int i = 0; i < count; i++) {
                System.out.print("Element " + (i + 1) + ": ");
                custom[i] = scanner.nextInt();
            }
            displayArray(custom);
            System.out.println("Sum     : " + calculateSum(custom));
            System.out.printf("Average : %.2f%n", calculateAverage(custom));
            System.out.println("Largest : " + findLargest(custom));
            System.out.println("Smallest: " + findSmallest(custom));
            System.out.print("Enter target to search: ");
            int target = scanner.nextInt();
            printSearchResult(custom, target);
        }
    }
}

import java.util.Arrays;

/**
 * Demonstrates 1D and 2D arrays across multiple Java data types
 * (double, String, char, boolean, and 2D int/String matrices).
 */
public class TwoDArrayAndTypesDemo {

    public static void main(String[] args) {
        System.out.println("=== 1D Arrays with Different Data Types ===");
        double[] prices = {19.99, 45.50, 12.25, 89.00};
        String[] courses = {"Core Java", "Collections", "Exception Handling", "Spring Boot"};
        char[] grades = {'A', 'B', 'A', 'A'};
        boolean[] completed = {true, true, true, false};

        System.out.println("Prices    : " + Arrays.toString(prices));
        System.out.printf("Total Cost: %.2f%n", sumDoubles(prices));
        System.out.println("Courses   : " + Arrays.toString(courses));
        System.out.println("Grades    : " + Arrays.toString(grades));
        System.out.println("Completed : " + Arrays.toString(completed));

        System.out.println("\n=== 2D Integer Matrix Operations ===");
        int[][] matrixA = {
            {1, 2, 3},
            {4, 5, 6}
        };
        int[][] matrixB = {
            {7, 8, 9},
            {1, 2, 3}
        };

        System.out.println("Matrix A:");
        print2DIntArray(matrixA);
        System.out.println("Matrix B:");
        print2DIntArray(matrixB);

        int[][] sumMatrix = addMatrices(matrixA, matrixB);
        System.out.println("Matrix A + Matrix B:");
        print2DIntArray(sumMatrix);

        int[][] transposeA = transposeMatrix(matrixA);
        System.out.println("Transpose of Matrix A:");
        print2DIntArray(transposeA);

        System.out.println("\n=== 2D String Table (Student Marks) ===");
        String[][] studentTable = {
            {"ID", "Name", "Track"},
            {"101", "Bhushan", "Spring Boot"},
            {"102", "Aarav", "Java Core"},
            {"103", "Meera", "Collections"}
        };
        print2DStringTable(studentTable);
    }

    public static double sumDoubles(double[] values) {
        double total = 0.0;
        for (double v : values) {
            total += v;
        }
        return total;
    }

    public static int[][] addMatrices(int[][] a, int[][] b) {
        int rows = a.length;
        int cols = a[0].length;
        int[][] result = new int[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                result[r][c] = a[r][c] + b[r][c];
            }
        }
        return result;
    }

    public static int[][] transposeMatrix(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] transposed = new int[cols][rows];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                transposed[c][r] = matrix[r][c];
            }
        }
        return transposed;
    }

    public static void print2DIntArray(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.printf("%4d", val);
            }
            System.out.println();
        }
    }

    public static void print2DStringTable(String[][] table) {
        for (String[] row : table) {
            for (String cell : row) {
                System.out.printf("%-14s", cell);
            }
            System.out.println();
        }
    }
}

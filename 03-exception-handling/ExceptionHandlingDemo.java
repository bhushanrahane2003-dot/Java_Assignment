/**
 * Demonstrates Java exception handling keywords (try, catch, finally, throw, throws)
 * covering division by zero (ArithmeticException), invalid input and array index errors,
 * and a custom checked exception.
 */
public class ExceptionHandlingDemo {

    /**
     * Custom checked exception for invalid age validation.
     */
    static class InvalidAgeException extends Exception {
        public InvalidAgeException(String message) {
            super(message);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Division by Zero (ArithmeticException) ===");
        divideNumbers(20, 4);
        divideNumbers(20, 0);

        System.out.println("\n=== 2. Invalid Input & Array Index Errors ===");
        int[] scores = {90, 82, 76};
        readScore(scores, "1");
        readScore(scores, "abc"); // NumberFormatException (invalid input)
        readScore(scores, "5");   // ArrayIndexOutOfBoundsException (invalid index)

        System.out.println("\n=== 3. Custom Exception with throw & throws ===");
        try {
            registerVoter("Bhushan", 22);
            registerVoter("Aarav", 15);
        } catch (InvalidAgeException ex) {
            System.out.println("Caught Custom Exception: " + ex.getMessage());
        } finally {
            System.out.println("Voter registration check completed (finally block).");
        }
    }

    public static void divideNumbers(int numerator, int denominator) {
        try {
            int result = numerator / denominator;
            System.out.println(numerator + " / " + denominator + " = " + result);
        } catch (ArithmeticException ex) {
            System.out.println("ArithmeticException caught: Cannot divide " + numerator + " by zero.");
        } finally {
            System.out.println("  [finally] Division attempt finished.");
        }
    }

    public static void readScore(int[] scores, String rawIndex) {
        try {
            int index = Integer.parseInt(rawIndex);
            System.out.println("Score at index " + index + " = " + scores[index]);
        } catch (NumberFormatException ex) {
            System.out.println("Invalid input '" + rawIndex + "': Please enter a valid integer.");
        } catch (ArrayIndexOutOfBoundsException ex) {
            System.out.println("Index error for '" + rawIndex + "': Valid range is 0 to " + (scores.length - 1));
        }
    }

    public static void registerVoter(String name, int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Applicant '" + name + "' is " + age + " years old; minimum age is 18.");
        }
        System.out.println("Registered voter: " + name + " (age " + age + ")");
    }
}

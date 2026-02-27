public class MathDemo {

    // a. minimum
    public static int min(int a, int b) {
        return (a < b) ? a : b;
    }

    // b. maximum
    public static int max(int a, int b) {
        return (a > b) ? a : b;
    }

    // c. sum of array
    public static int sum(int[] args) {
        int total = 0;
        for (int num : args) {
            total += num;
        }
        return total;
    }

    // d. mean (average)
    public static float mean(int[] args) {
        if (args.length == 0)
            return 0;
        return (float) sum(args) / args.length;
    }

    // e. factorial
    public static int factorial(int n) {
        if (n < 0)
            return -1; // error case
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    // test etmək üçün main
    public static void main(String[] args) {
        int[] numbers = { 1, 2, 3, 4, 5 };

        System.out.println("Min: " + min(3, 7));
        System.out.println("Max: " + max(3, 7));
        System.out.println("Sum: " + sum(numbers));
        System.out.println("Mean: " + mean(numbers));
        System.out.println("Factorial 5: " + factorial(5));
    }
}
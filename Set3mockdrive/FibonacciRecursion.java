public class FibonacciRecursion {
    public static int fibonacci(int n) {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void printFibonacci(int count) {
        for (int i = 0; i < count; i++) {
            System.out.print(fibonacci(i) + (i == count - 1 ? "" : " "));
        }
        System.out.println();
    }

    public static void main(String[] args) {
        printFibonacci(5);  // Output: 0 1 1 2 3
        printFibonacci(7);  // Output: 0 1 1 2 3 5 8
        printFibonacci(10); // Output: 0 1 1 2 3 5 8 13 21 34
    }
}
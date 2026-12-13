import java.util.Scanner;

public class PowerOfNumber {
    public static double power(double x, long n) {
        if (n == 0) {
            return 1.0;
        }
        if (n < 0) {
            return 1.0 / power(x, -n);
        }
        double half = power(x, n / 2);
        if (n % 2 == 0) {
            return half * half;
        } else {
            return x * half * half;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double x = sc.nextDouble();
        long n = sc.nextLong();
        double result = power(x, n);
        if (result == (long) result) {
            System.out.println((long) result);
        } else {
            System.out.println(result);
        }
        sc.close();
    }
}
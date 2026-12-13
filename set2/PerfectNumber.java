package set2;

public class PerfectNumber {

    static boolean isPerfect(int n) {

        int sum = 1;

        for (int i = 2; i <= Math.sqrt(n); i++) {

            if (n % i == 0) {
                sum += i;

                if (i != n / i)
                    sum += n / i;
            }
        }

        return n > 1 && sum == n;
    }

    public static void main(String[] args) {
        int n = 28;

        if (isPerfect(n))
            System.out.println("Perfect Number");
        else
            System.out.println("Not Perfect Number");
    }
}
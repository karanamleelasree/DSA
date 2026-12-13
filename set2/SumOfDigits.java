package set2;

public class SumOfDigits {

    static int singleDigit(int n) {
        while (n >= 10) {
            int sum = 0;

            while (n > 0) {
                sum += n % 10;
                n /= 10;
            }

            n = sum;
        }
        return n;
    }

    public static void main(String[] args) {
        int num = 9875;
        System.out.println(singleDigit(num));
    }
}
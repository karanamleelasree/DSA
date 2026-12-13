public class GCDAndLCM {
    public static int findGCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static int findLCM(int a, int b) {
        return (a * b) / findGCD(a, b);
    }

    public static void main(String[] args) {
        int a = 12, b = 18;
        int gcd = findGCD(a, b);
        int lcm = findLCM(a, b);
        System.out.println("GCD: " + gcd + ", LCM: " + lcm); // Output: GCD: 6, LCM: 36
    }
}
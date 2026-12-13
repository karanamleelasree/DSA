import java.util.Arrays;
import java.util.Scanner;

public class MatrixMultiplication {
    static int[][] multiply(int[][] a, int[][] b) {
        int rowsA = a.length;
        int colsA = a[0].length;
        int rowsB = b.length;
        int colsB = b[0].length;

        if (colsA != rowsB) {
            return null;
        }

        int[][] result = new int[rowsA][colsB];
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                int sum = 0;
                for (int k = 0; k < colsA; k++) {
                    sum += a[i][k] * b[k][j];
                }
                result[i][j] = sum;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rowsA = sc.nextInt();
        int colsA = sc.nextInt();
        int[][] a = new int[rowsA][colsA];
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsA; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        int rowsB = sc.nextInt();
        int colsB = sc.nextInt();
        int[][] b = new int[rowsB][colsB];
        for (int i = 0; i < rowsB; i++) {
            for (int j = 0; j < colsB; j++) {
                b[i][j] = sc.nextInt();
            }
        }

        int[][] product = multiply(a, b);
        if (product == null) {
            System.out.println("Multiplication not possible");
        } else {
            System.out.println(Arrays.deepToString(product));
        }
        sc.close();
    }
}
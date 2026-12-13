import java.util.Arrays;

public class WaveArray {
    public static void sortInWave(int[] arr) {
        Arrays.sort(arr);
        for (int i = 0; i < arr.length - 1; i += 2) {
            int temp = arr[i];
            arr[i] = arr[i + 1];
            arr[i + 1] = temp;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        sortInWave(arr);
        System.out.println(Arrays.toString(arr)); // [2, 1, 4, 3, 5]
    }
}
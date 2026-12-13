import java.util.Arrays;

public class MaxMinRearrange {
    public static int[] rearrangeMaxMin(int[] arr) {
        int n = arr.length;
        int[] result = new int[n];
        int left = 0, right = n - 1;
        boolean pickMax = true;

        for (int i = 0; i < n; i++) {
            if (pickMax) {
                result[i] = arr[right--];
            } else {
                result[i] = arr[left++];
            }
            pickMax = !pickMax;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        System.out.println(Arrays.toString(rearrangeMaxMin(arr))); // [6, 1, 5, 2, 4, 3]
    }
}
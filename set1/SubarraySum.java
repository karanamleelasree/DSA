package set1;

public class SubarraySum {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 7, 5};
        int target = 12;

        int start = 0;
        int sum = 0;

        for (int end = 0; end < arr.length; end++) {

            sum += arr[end];

            while (sum > target) {
                sum -= arr[start];
                start++;
            }

            if (sum == target) {

                System.out.print("[");

                for (int i = start; i <= end; i++) {
                    System.out.print(arr[i]);

                    if (i < end)
                        System.out.print(", ");
                }

                System.out.print("]");
                return;
            }
        }

        System.out.println("No Subarray Found");
    }
}
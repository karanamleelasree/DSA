import java.util.*;

public class LIS {

    static int lengthOfLIS(int[] nums) {

        int[] dp = new int[nums.length];
        int len = 0;

        for (int num : nums) {

            int pos = Arrays.binarySearch(dp, 0, len, num);

            if (pos < 0)
                pos = -(pos + 1);

            dp[pos] = num;

            if (pos == len)
                len++;
        }

        return len;
    }

    public static void main(String[] args) {
        int[] arr = {10,9,2,5,3,7,101,18};
        System.out.println(lengthOfLIS(arr));
    }
}
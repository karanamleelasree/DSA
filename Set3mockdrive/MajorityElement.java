import java.util.Scanner;

public class MajorityElement {
    static Integer findMajority(int[] nums) {
        int candidate = 0;
        int count = 0;

        for (int num : nums) {
            if (count == 0) {
                candidate = num;
                count = 1;
            } else if (num == candidate) {
                count++;
            } else {
                count--;
            }
        }

        int occurrences = 0;
        for (int num : nums) {
            if (num == candidate) {
                occurrences++;
            }
        }

        return occurrences > nums.length / 2 ? candidate : null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        Integer majority = findMajority(nums);
        if (majority != null) {
            System.out.println(majority);
        } else {
            System.out.println("No Majority Element");
        }
        sc.close();
    }
}
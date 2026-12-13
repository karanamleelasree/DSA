public class MinDistance {
    public static int minDist(int[] arr, int x, int y) {
        int prevIndex = -1;
        int minDistance = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x || arr[i] == y) {
                if (prevIndex != -1 && arr[i] != arr[prevIndex]) {
                    minDistance = Math.min(minDistance, i - prevIndex);
                }
                prevIndex = i;
            }
        }
        return minDistance == Integer.MAX_VALUE ? -1 : minDistance;
    }

    public static void main(String[] args) {
        int[] arr = {3, 5, 4, 2, 6, 5, 6, 6, 5, 4, 8};
        System.out.println(minDist(arr, 5, 6)); // 1
    }
}
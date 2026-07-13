public class BubbleSortSwapCount {
    static int bubbleSortAndCountSwaps(int[] nums) {
        int swaps = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < nums.length - 1 - i; j++) {
                if (nums[j] > nums[j + 1]) {
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                    swaps++;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
        return swaps;
    }

    public static void main(String[] args) {
        int[] nums = {4, 3, 2, 1};
        System.out.println(bubbleSortAndCountSwaps(nums));
    }
}
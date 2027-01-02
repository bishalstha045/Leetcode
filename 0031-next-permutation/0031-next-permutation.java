
class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        // Step 1: Find breakpoint
        int gola_index = -1;
        for (int i = n - 1; i > 0; i--) {
            if (nums[i] > nums[i - 1]) {
                gola_index = i - 1;
                break;
            }
        }
        // Step 2: Find next greater element and swap
        if (gola_index != -1) {
            int swap_index = -1;
            for (int j = n - 1; j > gola_index; j--) {
                if (nums[j] > nums[gola_index]) {
                    swap_index = j;
                    break;
                }
            }
            swap(nums, gola_index, swap_index);
        }
        // Step 3: Reverse suffix
        reverse(nums, gola_index + 1, n - 1);
    }
    // Swap two elements
    void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    // Reverse using two pointers
    void reverse(int[] nums, int left, int right) {
        while (left < right) {
            swap(nums, left, right);
            left++;
            right--;
        }
    }
}

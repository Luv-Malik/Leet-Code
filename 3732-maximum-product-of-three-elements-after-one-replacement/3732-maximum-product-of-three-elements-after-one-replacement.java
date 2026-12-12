import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;

        long min1 = nums[0];
        long min2 = nums[1];
        long max2 = nums[n - 2];
        long max1 = nums[n - 1];

        final long LIMIT = 100_000L;

        long option1 = min1 * min2 * LIMIT;
        long option2 = max1 * max2 * LIMIT;
        long option3 = min1 * max1 * (-LIMIT);

        return Math.max(option1, Math.max(option2, option3));
    }
}
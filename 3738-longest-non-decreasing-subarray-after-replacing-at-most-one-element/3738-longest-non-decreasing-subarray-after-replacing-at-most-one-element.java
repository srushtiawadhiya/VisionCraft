
class Solution {
    public int longestSubarray(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Longest non-decreasing subarray ending at i
        Arrays.fill(left, 1);

        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Longest non-decreasing subarray starting at i
        Arrays.fill(right, 1);

        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        // At most one replacement
        int ans = Math.min(n, Arrays.stream(left).max().getAsInt() + 1);

        for (int i = 1; i < n - 1; i++) {

            // Can we connect left and right parts
            if (nums[i - 1] <= nums[i + 1]) {

                int len = left[i - 1] + 1 + right[i + 1];

                ans = Math.max(ans, len);
            }
        }

        return ans;
    }
}

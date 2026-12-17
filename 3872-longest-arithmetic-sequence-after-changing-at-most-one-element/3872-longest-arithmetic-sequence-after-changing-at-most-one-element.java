
class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Step 1: Initialize arrays
        Arrays.fill(left, 2);
        Arrays.fill(right, 2);

        left[0] = 1;
        right[n - 1] = 1;

        // Step 2: Calculate left array
        for (int i = 2; i < n; i++) {

            int d1 = nums[i] - nums[i - 1];
            int d2 = nums[i - 1] - nums[i - 2];

            if (d1 == d2) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Step 3: Calculate right array
        for (int i = n - 3; i >= 0; i--) {

            int d1 = nums[i + 1] - nums[i];
            int d2 = nums[i + 2] - nums[i + 1];

            if (d1 == d2) {
                right[i] = right[i + 1] + 1;
            }
        }

        // Step 4: Handle replacement at endpoints
        int ans = Math.max(left[n - 2], right[1]) + 1;

        // Step 5: Try replacing every middle element
        for (int i = 1; i < n - 1; i++) {

            // Extend only one side
            int curr = Math.max(left[i - 1],
                                right[i + 1]) + 1;

            // Try connecting both sides
            int diff = nums[i + 1] - nums[i - 1];

            if (diff % 2 == 0) {

                diff /= 2;

                int a = 1;
                int b = 1;

                // Check left side difference
                if (i > 1 &&
                    nums[i - 1] - nums[i - 2] == diff) {

                    a = left[i - 1];
                }

                // Check right side difference
                if (i < n - 2 &&
                    nums[i + 2] - nums[i + 1] == diff) {

                    b = right[i + 1];
                }

                curr = Math.max(curr, a + b + 1);
            }

            ans = Math.max(ans, curr);
        }

        return ans;
    }
}

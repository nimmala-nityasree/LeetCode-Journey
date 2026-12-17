
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int m = n - 1;

        int[] left = new int[m];
        int[] right = new int[m];

        left[0] = 1;

        for (int i = 1; i < m; i++) {
            left[i] = 1;
            if (nums[i + 1] - nums[i] == nums[i] - nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        right[m - 1] = 1;

        for (int i = m - 2; i >= 0; i--) {
            right[i] = 1;
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 3;

        // Change an endpoint
        for (int i = 0; i < m; i++) {
            ans = Math.max(ans, left[i] + 2);
            ans = Math.max(ans, right[i] + 2);
        }

        // Change one middle element
        for (int k = 1; k < n - 1; k++) {
            long diff = (long) nums[k + 1] - nums[k - 1];

            if (diff % 2 != 0) continue;

            long d = diff / 2;
            int l = 0, r = 0;

            if (k >= 2 &&
                (long) nums[k - 1] - nums[k - 2] == d) {
                l = left[k - 2];
            }

            if (k + 2 < n &&
                (long) nums[k + 2] - nums[k + 1] == d) {
                r = right[k + 1];
            }

            ans = Math.max(ans, l + r + 3);
        }

        return Math.min(ans, n);
    }
}

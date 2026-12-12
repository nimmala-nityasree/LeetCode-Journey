
class Solution {
    public long maxProduct(int[] nums) {
        long min1 = Long.MAX_VALUE;
        long min2 = Long.MAX_VALUE;
        long max1 = Long.MIN_VALUE;
        long max2 = Long.MIN_VALUE;

        for (int num : nums) {
            if (num < min1) {
                min2 = min1;
                min1 = num;
            } else if (num < min2) {
                min2 = num;
            }

            if (num > max1) {
                max2 = max1;
                max1 = num;
            } else if (num > max2) {
                max2 = num;
            }
        }

        long a = min1 * min2 * 100000;
        long b = max1 * max2 * 100000;
        long c = min1 * max1 * -100000;

        return Math.max(a, Math.max(b, c));
    }
}

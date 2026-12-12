class Solution {
    public long maxProduct(int[] nums) {
        if (nums.length < 3) {
            return 0;
        }

        long mx1 = 0, mx2 = 0;
        for (int num : nums) {
            long absVal = Math.abs((long) num);
            if (absVal > Math.abs(mx1)) {
                mx2 = mx1;
                mx1 = num;
            } else if (absVal > Math.abs(mx2)) {
                mx2 = num;
            }
        }

        if (mx1 == 0 || mx2 == 0) {
            return 0;
        }

        if ((mx2 < 0) ^ (mx1 < 0)) {
            return mx1 * mx2 * 100_000L * -1;
        }
        return mx1 * mx2 * 100_000L;
    }
}
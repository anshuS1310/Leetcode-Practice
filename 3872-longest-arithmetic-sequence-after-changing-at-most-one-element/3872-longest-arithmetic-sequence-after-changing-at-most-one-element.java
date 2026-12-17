class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int m = n - 1;
        long[] a = new long[m];
        for (int i = 0; i < m; i++) {
            a[i] = (long) nums[i + 1] - nums[i];
        }

        int[] left = new int[m];
        left[0] = 1;
        for (int i = 1; i < m; i++) {
            left[i] = (a[i] == a[i - 1]) ? left[i - 1] + 1 : 1;
        }

        int[] right = new int[m];
        right[m - 1] = 1;
        for (int i = m - 2; i >= 0; i--) {
            right[i] = (a[i] == a[i + 1]) ? right[i + 1] + 1 : 1;
        }

        int ans = 1;
        for (int i = 0; i < m; i++) {
            ans = Math.max(ans, left[i]);
        }

        if (ans < m) {
            ans++;
        }

        for (int i = 0; i < m - 1; i++) {
            long sum = a[i] + a[i + 1];

            if (i - 1 >= 0 && sum == 2 * a[i - 1]) {
                ans = Math.max(ans, left[i - 1] + 2);
            }

            if (i + 2 < m && sum == 2 * a[i + 2]) {
                ans = Math.max(ans, 2 + right[i + 2]);
            }

            if (i - 1 >= 0 && i + 2 < m && a[i - 1] == a[i + 2] && sum == 2 * a[i - 1]) {
                ans = Math.max(ans, left[i - 1] + 2 + right[i + 2]);
            }
        }

        return ans + 1;
    }
}
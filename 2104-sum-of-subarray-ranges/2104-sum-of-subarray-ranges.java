class Solution {
    public long subArrayRanges(int[] nums) {
        long ans = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            int l = nums[i];
            int s = nums[i];
            for (int j = i + 1; j < n; j++) {
                if (nums[j] < s) {
                    s = nums[j];
                } else if (nums[j] > l) {
                    l = nums[j];
                }
                ans += l - s;
            }
        }

        return ans;
    }
}
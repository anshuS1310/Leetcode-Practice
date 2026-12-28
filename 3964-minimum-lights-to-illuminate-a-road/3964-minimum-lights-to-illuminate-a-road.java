class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] != 0) {
                int l = Math.max(0, i - lights[i]);
                int h = Math.min(n - 1, i + lights[i]);
                diff[l]++;
                diff[h + 1]--;
            }
        }
        int cov = 0;
        boolean[] c = new boolean[n];
        for (int i = 0; i < n; i++) {
            cov += diff[i];
            c[i] = cov > 0;
        }

        int ans = 0;
        int j = 0;
        while (j < n) {
            if (!c[j]) {
                j += 3;
                ans++;
            } else {
                j++;
            }
        }
        return ans;
    }
}
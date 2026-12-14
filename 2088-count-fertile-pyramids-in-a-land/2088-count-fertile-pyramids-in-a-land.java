class Solution {
    int m, n;
    int[][] rowPrefix;
    int[][][] memo;

    public int countPyramids(int[][] grid) {
        m = grid.length;
        n = grid[0].length;
        rowPrefix = new int[m][n + 1];
        memo = new int[m][n][2];

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                rowPrefix[r][c + 1] = rowPrefix[r][c] + grid[r][c];
                memo[r][c][0] = -1;
                memo[r][c][1] = -1;
            }
        }

        int count = 0;

        for (int r = 0; r < m; r++) {
            int c = 0;
            while (c < n) {
                if (grid[r][c] == 0) {
                    c++;
                    continue;
                }
                int segEnd = c;
                while (segEnd < n && grid[r][segEnd] == 1) {
                    segEnd++;
                }

                for (int len = 3; len <= segEnd - c; len += 2) {
                    for (int start = c; start + len <= segEnd; start++) {
                        int end = start + len - 1;
                        if (checkPyramid(r - 1, start + 1, end - 1, -1)) {
                            count++;
                        }
                        if (checkPyramid(r + 1, start + 1, end - 1, 1)) {
                            count++;
                        }
                    }
                }
                c = segEnd;
            }
        }

        return count;
    }

    private boolean checkPyramid(int r, int start, int end, int dir) {
        if (r < 0 || r >= m) return false;
        int needed = end - start + 1;
        int mid = (start + end) / 2;
        int d = (dir == -1) ? 0 : 1;
        return maxValidWidth(r, mid, d, dir) >= needed;
    }

    private int maxValidWidth(int r, int mid, int d, int dir) {
        if (r < 0 || r >= m) return -1;
        if (memo[r][mid][d] != -1) return memo[r][mid][d];

        if (rowPrefix[r][mid + 1] - rowPrefix[r][mid] != 1) return memo[r][mid][d] = -1;

        int prevMax = maxValidWidth(r + dir, mid, d, dir);
        if (prevMax <= 0) return memo[r][mid][d] = 1;

        for (int w = prevMax + 2; w >= 3; w -= 2) {
            int half = w / 2;
            if (mid - half >= 0 && mid + half < n &&
                rowPrefix[r][mid + half + 1] - rowPrefix[r][mid - half] == w) {
                return memo[r][mid][d] = w;
            }
        }
        return memo[r][mid][d] = 1;
    }
}
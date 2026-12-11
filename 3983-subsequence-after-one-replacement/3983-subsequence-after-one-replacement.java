class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int sl = s.length(), tl = t.length();
        if (sl > tl) return false;

        int i = 0, j = 0;
        while (i < sl && j < tl) {
            if (t.charAt(j) == s.charAt(i)) i++;
            j++;
        }
        if (i == sl) return true;

        int[] rightMatch = new int[sl + 1];
        rightMatch[sl] = tl;
        int r = tl - 1;
        for (int k = sl - 1; k >= 0; k--) {
            while (r >= 0 && t.charAt(r) != s.charAt(k)) r--;
            rightMatch[k] = r;
            r--;
        }

        int l = 0;
        for (int k = 0; k < sl; k++) {
            if (l <= rightMatch[k + 1] - 1) {
                return true;
            }
            while (l < tl && t.charAt(l) != s.charAt(k)) l++;
            if (l == tl) break;
            l++;
        }

        return false;
    }
}
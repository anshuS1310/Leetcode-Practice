import java.util.*;
class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> m = new HashMap<>();
        for (char a : s.toCharArray()) {
            m.put(a, m.getOrDefault(a, 0) + 1);
        }
        List<Integer> res = new ArrayList<>(m.values());
        Collections.sort(res);
        int n = res.size();
        int ans = 0;
        for (int i = 0; i < n - k; i++) {
            ans += res.get(i);
        }

        return ans;
    }
}
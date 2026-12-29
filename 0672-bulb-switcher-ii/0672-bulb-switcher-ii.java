class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 6);             // Pattern repeats every 6 bulbs
        presses = Math.min(presses, 3); // Max unique states reached within 3 presses

        boolean[] bulbs = new boolean[n]; // false = ON (as you chose)
        Set<String> uniqueStates = new HashSet<>();

        dfs(bulbs, presses, uniqueStates);
        return uniqueStates.size();
    }

    private void dfs(boolean[] bulbs, int presses, Set<String> uniqueStates) {
        if (presses == 0) {
            // Convert boolean[] to String so HashSet automatically keeps unique ones
            StringBuilder sb = new StringBuilder();
            for (boolean b : bulbs) {
                sb.append(b ? '1' : '0');
            }
            uniqueStates.add(sb.toString());
            return;
        }

        // Try all 4 buttons, then backtrack (flip again to undo)
        for (int btn = 1; btn <= 4; btn++) {
            toggle(bulbs, btn);
            dfs(bulbs, presses - 1, uniqueStates);
            toggle(bulbs, btn); // undo for next branch
        }
    }

    private void toggle(boolean[] bulbs, int btn) {
        for (int i = 0; i < bulbs.length; i++) {
            int pos = i + 1; // 1-indexed bulb number from the problem
            if (btn == 1 ||
                (btn == 2 && pos % 2 == 0) ||
                (btn == 3 && pos % 2 == 1) ||
                (btn == 4 && pos % 3 == 1)) {
                bulbs[i] = !bulbs[i];
            }
        }
    }
}
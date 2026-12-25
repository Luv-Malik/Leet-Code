class Solution {
    public int flipLights(int n, int presses) {
        if (presses == 0) {
            return 1;
        }

        // The first 3 bulbs determine all reachable distinct states
        // for the cases covered by the closed-form table.
        n = Math.min(n, 3);

        if (presses == 1) {
            return n == 1 ? 2 : (n == 2 ? 3 : 4);
        }
        if (presses == 2) {
            return n == 1 ? 2 : (n == 2 ? 4 : 7);
        }

        // presses >= 3
        return 1 << n; // 2, 4, or 8
    }
}
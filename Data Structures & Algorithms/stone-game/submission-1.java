class Solution {
    public boolean stoneGame(int[] piles) {
        int n = piles.length;
        Integer[][] memo = new Integer[n][n];
        return maxLead(0, n - 1, piles, memo) > 0;
    }

    private int maxLead(int l, int r, int[] piles, Integer[][] memo) {
        if (l == r) return piles[l]; // Only one pile left, current player takes it
        if (memo[l][r] != null) return memo[l][r];

        // Subtract opponent's best lead on the remaining interval because roles flip
        int pickLeft = piles[l] - maxLead(l + 1, r, piles, memo);
        int pickRight = piles[r] - maxLead(l, r - 1, piles, memo);

        return memo[l][r] = Math.max(pickLeft, pickRight);
    }
}

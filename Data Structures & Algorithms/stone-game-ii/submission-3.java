class Solution {
    public int stoneGameII(int[] piles) {
        int totalScore = 0;
        for (int pile : piles) {
            totalScore += pile;
        }
        Integer[][] memo = new Integer[piles.length][piles.length + 1];
        int diff = score(0, piles.length, 1, piles, memo);
        int aliceScore = (totalScore + diff) / 2;
        return aliceScore;
    }

    public int score(int l, int n, int m, int[] piles, Integer[][] memo) {
        if (l >= n)
            return 0;

        int cappedM = Math.min(m, n);
        if (memo[l][cappedM] != null)
            return memo[l][cappedM];
        int taken = 0;
        int best = Integer.MIN_VALUE;
        int limit = Math.min(2 * m, n - l);

        for (int x = 1; x <= limit; x++) {
            taken += piles[l + x - 1];
            best = Math.max(best, taken - score(l + x, n, Math.max(m, x), piles, memo));
        }
        memo[l][m] = best;
        return best;
    }
}
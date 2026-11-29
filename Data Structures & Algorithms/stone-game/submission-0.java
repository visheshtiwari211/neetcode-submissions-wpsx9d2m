class Solution {
    public boolean stoneGame(int[] piles) {
        Integer[][] memo = new Integer[piles.length][piles.length];

        getMaxLead(0, piles.length - 1, piles, memo);
        if(memo[0][piles.length - 1] > 0) return true; else return false;
    }

    public int getMaxLead(int l, int r, int[] piles, Integer[][] memo) {
        if (l == r)
            return piles[l];

        if (memo[l][r] != null)
            return memo[l][r];

        int maxLead = Math.max((piles[l] - getMaxLead(l + 1, r, piles, memo)),
            (piles[r] - getMaxLead(l, r - 1, piles, memo)));

        memo[l][r] = maxLead;
        return maxLead;
    }
}
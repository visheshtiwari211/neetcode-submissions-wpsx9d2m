class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] nums1 = new int[n + 2];
        Integer[][] memo = new Integer[n+2][n+2];
        nums1[0] = 1;
        nums1[n + 1] = 1;
        for(int i = 1; i<=n; i++) {
            nums1[i] = nums[i-1];
        }
        return getMaxCoins(nums1, 0, n + 1, memo);
    }

    public int getMaxCoins(int[] nums, int l, int r, Integer[][] memo) {
        if (r == l + 1)
            return 0;
        if(memo[l][r] != null) return memo[l][r];
        int best = Integer.MIN_VALUE;
        for (int i = l + 1; i < r; i++) {
            int best1 = getMaxCoins(nums, l, i, memo) + (nums[l] * nums[i] * nums[r]) + getMaxCoins(nums, i, r, memo);
            best = Math.max(best, best1);
        }
        memo[l][r] = best;
        return best;
    }
}

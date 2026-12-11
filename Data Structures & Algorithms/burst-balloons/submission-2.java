class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] nums1 = new int[n + 2];
        nums1[0] = 1;
        nums1[n + 1] = 1;
        for (int i = 1; i <= n; i++) {
            nums1[i] = nums[i - 1];
        }

        int[][] dp = new int[n + 2][n + 2];   // every cell starts at 0, which covers the base case
        for (int len = 2; len <= n + 1; len++) {// shortest ranges first
            for (int l = 0; l + len <= n + 1; l++) { // every range of this length
                int r = l + len;
                // try every k with l < k < r, reading dp[l][k] and dp[k][r]
                int best1 = Integer.MIN_VALUE;
                for(int k = l + 1; k<r; k++) {
                    best1 = Math.max(best1, dp[l][k] + nums1[l] * nums1[k] * nums1[r] + dp[k][r]);
                }
                dp[l][r] = best1;
            }
        }
        return dp[0][n+1];
    }
}

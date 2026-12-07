class Solution {
    public int minDistance(String word1, String word2) {
        int n = word1.length(), m = word2.length();
        int[][] dp = new int[n + 1][m + 1];
        dp[n][m] = 0;
        for (int i = 0; i <= n; i++) {
            dp[i][m] = n - i;
        }

        for (int j = 0; j <= m; j++) {
            dp[n][j] = m - j;
        }

        for(int i = n-1; i >= 0; i--) {
            for(int j = m-1; j>=0; j--) {
                if(word1.charAt(i) == word2.charAt(j)) {
                    dp[i][j] = dp[i+1][j+1];
                } else {
                    dp[i][j] = 1 + Math.min(dp[i+1][j+1], Math.min(dp[i+1][j], dp[i][j+1]));
                }
            }
        }
        return dp[0][0];
    }

    // public int getCount(String word1, String word2, int i, int j, Integer[][] memo) {
    //     if (i == word1.length())
    //         z return word2.length() - j;
    //     if (j == word2.length())
    //         return word1.length() - i;

    //     if (memo[i][j] != null)
    //         return memo[i][j];

    //     int n1 = Integer.MAX_VALUE, n2 = Integer.MAX_VALUE, n3 = Integer.MAX_VALUE,
    //         n4 = Integer.MAX_VALUE;
    //     if (word1.charAt(i) != word2.charAt(j)) {
    //         // deletion
    //         n1 = 1 + getCount(word1, word2, i + 1, j, memo);
    //         // replace
    //         n2 = 1 + getCount(word1, word2, i + 1, j + 1, memo);
    //         // insert
    //         n3 = 1 + getCount(word1, word2, i, j + 1, memo);
    //     } else {
    //         n4 = getCount(word1, word2, i + 1, j + 1, memo);
    //     }

    //     return memo[i][j] = Math.min(n4, Math.min(n3, Math.min(n2, n1)));
    // }
}

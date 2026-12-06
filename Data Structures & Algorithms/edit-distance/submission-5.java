class Solution {
    public int minDistance(String word1, String word2) {
        Integer[][] memo = new Integer[word1.length()][word2.length()];
        return getCount(word1, word2, 0, 0, memo);
    }

    public int getCount(String word1, String word2, int i, int j, Integer[][] memo) {
        if (j >= word2.length() && i >= word1.length()) {
            return 0;
        }


        if (i < word1.length() && j >= word2.length()) {
            return word1.length() - i;
        }

        if (i >= word1.length() && j < word2.length()) {
            return word2.length() - j;
        }

        if(memo[i][j] != null) return memo[i][j];

        int n1 = Integer.MAX_VALUE, n2 = Integer.MAX_VALUE, n3 = Integer.MAX_VALUE, n4 = Integer.MAX_VALUE;
        if (word1.charAt(i) != word2.charAt(j)) {
            //deletion
            n1 = 1 + getCount(word1, word2, i + 1, j, memo);
            //replace
            n2 = 1 + getCount(word1, word2, i + 1, j + 1,  memo);
            //insert
            n3 = 1 + getCount(word1, word2, i, j + 1, memo);
        } else {
            n4 = getCount(word1, word2, i + 1, j + 1, memo);
        }

        return memo[i][j] = Math.min(n4, Math.min(n3, Math.min(n2,n1)));
    }
}

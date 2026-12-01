class Solution {
    public int numDistinct(String s, String t) {
        Integer[][] memo = new Integer[s.length()][t.length()];
        getSubsq(0, 0, s, t, memo);
        return memo[0][0];
    }

    public int getSubsq(int i, int j, String s, String t, Integer[][] memo) {
        if(j >= t.length()) return 1;
        if(i >= s.length() && j < t.length()) return 0;

        if(memo[i][j] != null) return memo[i][j];

        int include = 0, exclude = 0;
        if(s.charAt(i) == t.charAt(j)) {
            include = getSubsq(i + 1, j + 1, s, t, memo);
            exclude = getSubsq(i + 1, j, s, t, memo);
        } else {
            exclude = getSubsq(i + 1, j, s, t, memo);
        }

        return memo[i][j] = include + exclude;
    }
}

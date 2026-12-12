class Solution {
    public boolean isMatch(String s, String p) {
        Boolean[][] memo = new Boolean[s.length() + 1][p.length() + 1];
        return getMatch(s,p,0,0, memo);
    }

    public boolean getMatch(String s, String p, int i, int j, Boolean[][] memo) {
        if(j == p.length()) return i == s.length();
        if(memo[i][j] != null) return memo[i][j];
        boolean first = (i < s.length() && j < p.length() && (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.'));
        boolean t = false;
        if(first)  t = getMatch(s,p, i+ 1, j + 1, memo);
        if(t) {
            return memo[i][j] = t;
        }
        if(j+1 < p.length() && p.charAt(j + 1) == '*') {
            return memo[i][j] = (getMatch(s,p,i, j+2, memo) || (first && getMatch(s,p,i+1,j,memo)));
        }
        memo[i][j]= false;
        return false;
    }
}

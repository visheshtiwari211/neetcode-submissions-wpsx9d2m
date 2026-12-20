class Solution {
    public boolean canReach(String s, int minJump, int maxJump) {
        int n = s.length();
        int i = 0;
        int l = i + minJump, r = i + maxJump;
        if(s.charAt(n-1)=='1') return false;

        while(r < n - 1) {
            int j = l, maxindex = l;
            boolean nozero = true;
            while(j <= r) {
                if(s.charAt(j) != '1' && j + minJump <= n - 1) {
                    maxindex = j;
                    nozero = false; 
                }
                j++;
            }
            if(nozero) return false;
            i = maxindex;
            l = i + minJump;
            r = i + maxJump;
        }
        if(l > n - 1) return false;
        return true;
    }
}
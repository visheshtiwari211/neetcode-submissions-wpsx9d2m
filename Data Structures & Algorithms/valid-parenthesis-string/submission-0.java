class Solution {
    public boolean checkValidString(String s) {
        int n = s.length();
        int lo = 0, hi = 0;
        for(int i = 0; i<n; i++) {
            if(s.charAt(i) == '(') {
                lo++;
                hi++;
            } else if(s.charAt(i) == ')') {
                lo--;
                hi--;
            } else {
                lo--;
                hi++;
            }

            if(hi < 0) return false;
            if(lo < 0) lo = 0;
        }

        return lo == 0;
    }
}

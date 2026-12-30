class Solution {
    public String predictPartyVictory(String senate) {
        int n = senate.length();
        int nR = 0, nS = 0;
        for (int i = 0; i < n; i++) {
            if (senate.charAt(i) == 'R') {
                nR++;
            } else {
                nS++;
            }
        }

        StringBuilder sb = new StringBuilder(senate);
        int rSkip = 0, dSkip = 0;
        int i = 0;
        while (true) {
            if (i >= n)
                i %= n;
            if (nR == 0)
                return "Dire";
            if (nS == 0)
                return "Radiant";

            if(sb.charAt(i) == 'B') {
                i++;
                continue;
            }

            if (sb.charAt(i) == 'R') {
                if (rSkip > 0) {
                    sb.setCharAt(i, 'B');
                    rSkip--;
                } else {
                    dSkip++;
                    nS--;
                }
            } else {
                if (dSkip > 0) {
                    sb.setCharAt(i, 'B');
                    dSkip--;
                } else {
                    rSkip++;
                    nR--;
                }
            }
            i++;
        }
    }
}

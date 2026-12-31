class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        int n = triplets.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 3; j++) {
                if (triplets[i][j] > target[j]) {
                    triplets[i][0] = 0;
                    triplets[i][1] = 0;
                    triplets[i][2] = 0;
                    break;
                }
            }
        }
        int i = 0;
        int lastindex = 0;
        while (i < n) {
            if (triplets[i][0] == 0) {
                i++;
                continue;
            }
            lastindex = i;
            int j = i + 1;
            while (j < n && triplets[j][0] == 0) j++;
            if(j >= n) break;
            for (int k = 0; k < 3; k++) {
                triplets[j][k] = Math.max(triplets[i][k], triplets[j][k]);
            }
            i = j;
            lastindex = j;
        }

        for (int k = 0; k < 3; k++) {
            if(triplets[lastindex][k] != target[k]) return false;
        }

        return true;
    }
}

class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        Integer[][] memo = new Integer[matrix.length][matrix[0].length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if(memo[i][j] == null) {
                    getPath(i, j, matrix, memo);
                }
            }
        }
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                max = Math.max(max, memo[i][j]);
            }
        }
        return max;
    }

    public int getPath(int r, int c, int[][] matrix, Integer[][] memo) {
        if(r < 0 || r >= matrix.length || c < 0 || c>=matrix[0].length) return 0;

        if(memo[r][c] != null) return memo[r][c];
        int f = 1;
        int force = 0;
        if(r > 0 && matrix[r-1][c] > matrix[r][c]) {
            int left = getPath(r-1,c,matrix,memo);
            force = Math.max(force, left);
        }

        if(c> 0 && matrix[r][c-1] > matrix[r][c]) {
            int top = getPath(r, c - 1, matrix, memo);
            force = Math.max(force, top);
        }
        if(r < matrix.length - 1 && matrix[r+1][c] > matrix[r][c]) {
            int right = getPath(r+1, c, matrix, memo);
            force = Math.max(force, right);
        }

        if(c < matrix[0].length - 1 && matrix[r][c+1] > matrix[r][c]) {
            int down = getPath(r, c + 1, matrix, memo);
            force = Math.max(force, down);
        }

        return memo[r][c] = f + force;
    }
}

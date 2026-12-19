class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;
        if(n == 1) return true;
        int reach = nums[0];

        for(int i = 1; i <= n - 1; i++) {
            if(i > reach) return false;
            if(reach >= i && reach >= n - 1) return true;
            reach = Math.max(reach, i + nums[i]); 
        }

        return true;
    }
}

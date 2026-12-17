class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;
        if(n == 1) return true;
        int i = 0;
        while(i < n) {
            if(nums[i] == 0) break;
            int num = nums[i];
            int maxnum = Integer.MIN_VALUE, maxindex = i, maxnext = Integer.MIN_VALUE;
            if(i + num >= n-1) return true;
            while(num > 0) {
                int nextindex = i + num;
                if(nums[nextindex] + nextindex >= n-1) return true;
                if(nums[nextindex] > maxnum && nums[nextindex] + nextindex > maxnext) {
                    maxnum = nums[i+num];
                    maxnext = nums[nextindex] + nextindex;
                    maxindex = i + num;
                }
                num--;
            }
            i = maxindex;
        }
        if(i >= n - 1) return true; return false;
    }
}

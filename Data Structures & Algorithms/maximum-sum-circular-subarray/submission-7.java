class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int n = nums.length;
        int total = 0;
        int gminsum = nums[0], gmaxsum = nums[0], currmin = 0, currmax = 0;

        for (int i = 0; i < n; i++) {
            total += nums[i];

            // min kadane's algo
            currmin = Math.min(nums[i], currmin + nums[i]);
            gminsum = Math.min(currmin, gminsum);

            // max kadane's algo
            currmax = Math.max(nums[i], currmax + nums[i]);
            gmaxsum = Math.max(currmax, gmaxsum);
        }

        if(gmaxsum < 0) return gmaxsum;

        return Math.max(total - gminsum, gmaxsum);
    }
}
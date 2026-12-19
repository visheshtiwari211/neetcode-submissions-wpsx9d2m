class Solution {
    public int jump(int[] nums) {
        int n = nums.length;
        if (n == 1)
            return 0;
        int count = 0;
        int l = 0, r = nums[0];
        while (r < n - 1) {
            int i = l + 1, maxrange = Integer.MIN_VALUE, maxindex = l;
            while(i <= r) {
                if(i + nums[i] > maxrange) {
                    maxrange = i + nums[i];
                    maxindex = i;
                }
                i++;
            }
            l = maxindex;
            r = maxrange;
            count++;
        }
        return count + 1;
    }
}

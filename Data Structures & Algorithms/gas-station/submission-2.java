class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalSurplus = 0;
        int n = gas.length;
        int tank = 0, start = 0;
        int i = 0;
        while(i < n) {
            int diff = gas[i] - cost[i];
            totalSurplus += diff;
            tank += diff;
            if(tank < 0) {
                start = i + 1;
                tank = 0;
            }
            i++;
        }

        return (totalSurplus >= 0) ?  start : -1;
    }
}

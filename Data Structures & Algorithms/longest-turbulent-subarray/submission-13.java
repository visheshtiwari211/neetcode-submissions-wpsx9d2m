class Solution {
    public int maxTurbulenceSize(int[] arr) {
        int n = arr.length;
        if(n == 1) return 1;
        int count = (arr[0] != arr[1]) ? 2 : 1, maxCount = (arr[0] != arr[1]) ? 2 : 1;
        TURB turb = (arr[0] > arr[1]) ? TURB.GREATER : TURB.SMALLER;

        for(int i = 1; i<n-1; i++) {
            if(turb == TURB.SMALLER) {
                if(arr[i] > arr[i+1]) {
                    if(count == 0) count = 2; else count++;
                    turb = TURB.GREATER;
                } else {
                    if(arr[i] != arr[i+1]) count = 2; else count = 0;
                }
            } else {
                if(arr[i] < arr[i+1]) {
                    if(count == 0) count = 2; else count++;
                    turb = TURB.SMALLER;
                } else {
                    if(arr[i] != arr[i+1]) count = 2; else count = 0;
                }
            }

            maxCount = Math.max(maxCount, count);
        }
        return (maxCount == 0) ? 2 : maxCount;
    }

    public enum TURB {
        SMALLER, GREATER
    }
}
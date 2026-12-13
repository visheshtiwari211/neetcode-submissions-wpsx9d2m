class Solution {
    public boolean lemonadeChange(int[] bills) {
        int fiveDB = 0, tenDB = 0;

        for(int bill: bills) {
            int change = bill - 5;
            if(bill == 10) tenDB++;
            if(bill == 5) fiveDB++;

            if(change >= 10 && tenDB > 0) {
                tenDB--;
                change -= 10;
            }
            if(change == 0) continue;
            int req = change/5;
            if(fiveDB >= req) {
                fiveDB -= req;
                continue;
            } else {
                return false;
            }
        }

        return true;
    }
}
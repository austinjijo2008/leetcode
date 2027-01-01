class Solution {
    public int maxProfit(int[] prices) {
        int mp=prices[0];
        int l=1;
        int maxp=0;
        int a=0;
        while(l<prices.length){
            if(prices[l]<mp){
                mp=prices[l];
            }
            a=prices[l]-mp;
            maxp=Math.max(maxp,a);
            l++;
        }
        return maxp;
    }
}
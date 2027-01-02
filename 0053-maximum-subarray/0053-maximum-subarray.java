class Solution {
    public int maxSubArray(int[] nums) {
        int maxs=nums[0];
        int s=0;
        int e=nums.length;
        int i=0;
        while(s<e){
            i+=nums[s];
            maxs=Math.max(maxs,i);
            
            if(i<0){
                i=0;
            }
            s++;
            
        }
        return maxs;
    }
}
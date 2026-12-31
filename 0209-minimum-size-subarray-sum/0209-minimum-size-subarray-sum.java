class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int l=0;
        int s=0;
        int ml=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            s+=nums[i];
            while(s>=target){
                ml=Math.min(ml,i-l+1);
                s-=nums[l];
                l++;
            }
        }
        return ml == Integer.MAX_VALUE ? 0 : ml;

    }
}
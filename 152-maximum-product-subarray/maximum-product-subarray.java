class Solution {
    public int maxProduct(int[] nums) {
       int maxp=nums[0];
       int minp=nums[0];
       int best=nums[0];
       for(int i=1;i<nums.length;i++){
        int x=nums[i];
        int a=nums[i]*maxp;
        int b=nums[i]*minp;
        maxp=Math.max(x,Math.max(a,b));
        minp=Math.min(x,Math.min(a,b));
        best=Math.max(best,maxp);
       } 
       return best;
    }
}
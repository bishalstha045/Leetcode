class Solution {
    public int maxProduct(int[] nums) {
        return Math.max(leftSum(nums), rightSum(nums));
    }
    public int leftSum(int [] nums){
        int n= nums.length;
        int max=Integer.MIN_VALUE;
        int mul=1;
        for(int i=0;i<n;i++){
            mul *= nums[i];
            max=Math.max(mul,max);
            if(mul==0)mul=1;
        }
        return max;
    }
    public int rightSum(int [] nums){
        int n= nums.length;
        int max=Integer.MIN_VALUE;
        int mul=1;
        for(int i=n-1;i>=0;i--){
            mul *= nums[i];
            max=Math.max(mul,max);
            if(mul==0)mul=1;
        }
        return max;
    }
}
/*
consider both sides multiplicatin beacuse in some cases multiplication sum of left might be greater otherwise right
and findout max between them
and another thing is you must consider edgecase for handling 0 product , you have already done this with maximum subarray by handling negative sum. 
 */
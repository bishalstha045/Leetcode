class Solution {
    public int maxSubArray(int[] nums) {
        int max=Integer.MIN_VALUE;
        int sum=0;
        for(int el:nums){
            sum+=el;
            max=Math.max(sum,max);
            if(sum<0)sum=0;//consider negative sum when you get negative sum shoul have to eleminate this and start fresh from 0
        }
        return max;
    }
}

//standard kadane's algorithm
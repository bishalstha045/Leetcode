/*
class Solution {
    public int majorityElement(int[] nums) {
        Arrays.sort(nums);
        return nums[nums.length/2];
    }
}
// time complexity is O(nlog(n))
*/
class Solution {
    public int majorityElement(int[] nums) {
        int candidate=0;
        int count=0;
        for (int num:nums){
            if(count==0){
                candidate=num;
            }
            if(candidate==num)count++;
            else count--;
        }
        return candidate;
    }
}
// Boyer-Moore Voting Algorithm
//optimal solution (time complexity O(n) and space complexity O(1))

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        ArrayList<List<Integer>> ans= new ArrayList<>();
        for(int fix=0;fix<nums.length-2;fix++){
            if(fix>0 && nums[fix]==nums[fix-1])continue;
            int left=fix+1;
            int right = nums.length-1;
            while(left<right){
                int sum=nums[fix]+nums[left]+nums[right];
                if(sum==0){
                    ArrayList<Integer>res= new ArrayList<>();
                    res.add(nums[fix]);
                    res.add(nums[left]);
                    res.add(nums[right]);
                    ans.add(res);
                    left++;
                    right--;
                    while(left< right && nums[left] == nums[left-1])left++;
                    while(left< right && nums[right] == nums[right+1])right--;
                }
                else if(sum>0)right--;
                else left++;
            }
        }
        return ans;
    }
}



// class Solution {
//     public List<List<Integer>> threeSum(int[] nums) {
//         ArrayList<List<Integer>> ans= new ArrayList<>();
//         for(int i=0;i<nums.length;i++){
//             for(int j=i+1; j<nums.length;j++){
//                 for(int k=j+1; k< nums.length;k++){
//                     if(nums[i]+nums[j]+nums[k] ==0){
//                         ArrayList<Integer> sum = new ArrayList<>();
//                         sum.add(nums[i]);
//                         sum.add(nums[j]);
//                         sum.add(nums[k]);
//                         if(!ans.contains(sum)) ans.add(sum);
//                     }
//                 }
//             }
//         }
//         return ans;
//     }
// }

//this is brute force technique
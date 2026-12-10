//https://leetcode.com/problems/arithmetic-slices/
//dp solution
//checking if nums difference of previous value is same as current value and increase the value +1 , this is the case when there are 3 elements which are following the pattern on fourth element you would have total of 3.
and add it to the count. 

class Solution {
    public int numberOfArithmeticSlices(int[] nums) {
        
        if(nums.length < 3){ return 0;}
        int n = nums.length;

        int[] dp = new int[n];
        

        int count = 0;

        for(int i = 2; i< nums.length ; i++){
           if(nums[i] - nums[i-1] == nums[i-1] - nums[i-2]){
            dp[i] = dp[i-1] + 1;
            count = count + dp[i];
           }
        }

           return count;
       
    }
}

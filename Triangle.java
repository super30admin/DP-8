//https://leetcode.com/problems/triangle/
//O(n2) time complexity
O(n2) space complexity
  // dp solution


class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
      
       
        int n = triangle.size();

        int[][] dp = new int[n][n];


        dp[0][0] = triangle.get(0).get(0);

        


        for(int i = 1 ; i < n ; i++){
            for(int j = 0; j <= i ; j++){
           
           if(j == 0){
              dp[i][j] = triangle.get(i).get(j) + dp[i-1][0];
           } else if (j ==i) {
            dp[i][j] = triangle.get(i).get(j)+ dp[i-1][j-1];
           } else {
            dp[i][j] = triangle.get(i).get(j)+ Math.min(dp[i-1][j-1] , dp[i-1][j]);
           }
         }
        }

         int min = Integer.MAX_VALUE;

         for(int i = 0 ; i < n ; i++){
            min = Math.min(dp[n-1][i], min);

         }

         return min;
        
    }
}

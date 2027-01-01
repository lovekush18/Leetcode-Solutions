class Solution {
    public boolean canPartition(int[] nums) {
        
        int n = nums.length;
        int sum = 0;
        for(int i = 0;i<n;i++){
            sum+=nums[i];
        }
        
        if(sum%2==0){
            return subsetsum(nums,sum/2);
        }
        else{
            return false;
        }

    }

    public boolean subsetsum(int[] arr, int sum) {

        int n = arr.length;
        boolean[][] dp = new boolean[sum+1][n+1];

        for(int i=0;i<dp.length;i++){
            Arrays.fill(dp[i],false);
        }

        for(int i = 0;i<=sum;i++){
            for(int j = 0;j<=n;j++){

                if(j==0){
                    dp[i][j] = false;
                }

                if(i==0){
                    dp[i][j] = true;
                }
            }
        }

        for(int i = 1;i<=sum;i++){
            for(int j = 1;j<=n;j++){

                if(arr[j-1]<=i){
                    boolean pick = dp[i-arr[j-1]][j-1];
                    boolean skip = dp[i][j-1];
                    dp[i][j] = pick||skip;
                }

                else{
                     dp[i][j] = dp[i][j-1];
                }
            }
        }

        return dp[sum][n];




    }


}
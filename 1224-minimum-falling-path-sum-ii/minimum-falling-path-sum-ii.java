class Solution {
    public int minFallingPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i],Integer.MAX_VALUE);
        }

        int ans = Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            ans = Math.min(ans,fun(grid,0,i,m,n,dp));
        }
        return ans;
    }

    public int fun(int[][] mat, int i , int j, int m , int n,int[][] dp){


        if(i>=m || j>=n){
            return Integer.MAX_VALUE;
        }

        if(i==m-1){
            dp[i][j] = mat[i][j];
            return  dp[i][j];
        }

        if(dp[i][j]!=Integer.MAX_VALUE){

            return dp[i][j];
        }
        int a = Integer.MAX_VALUE;
        int b = Integer.MAX_VALUE;

        int mini = Integer.MAX_VALUE;

        for(int k=0; k<n; k++){
            if(k != j){
                mini = Math.min(mini, fun(mat,i+1,k,m,n,dp));
            }

        }
        return dp[i][j] = mat[i][j]+mini;
    }
}
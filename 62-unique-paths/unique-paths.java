class Solution {
    public int uniquePaths(int m, int n) {
      int[][] dp = new int[m+1][n+1];
        for(int i=0;i<dp.length;i++){
            Arrays.fill(dp[i],-1);
        }

        return fun(m,n,0,0,dp);
    }

    public static int fun(int m , int n , int i , int j,int[][] dp){
        if(i==m-1 && j==n-1){
            dp[i][j] = 1;
            return dp[i][j];
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(i>=m || j>=n){
            return 0;
        }

        int right = fun(m,n,i,j+1,dp);
        int down = fun(m,n,i+1,j,dp);
        
        return dp[i][j] = right + down;
    }
}
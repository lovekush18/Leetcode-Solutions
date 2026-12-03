class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
    
        int[][] dp = new int[m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i],-1);
        }
        return fun(grid,m,n,0,0,dp);
    }
    public int fun(int[][] arr,int m , int n,int i,int j,   int[][] dp){
        if(i==m-1 && j==n-1){
            dp[i][j] = arr[i][j];
            return dp[i][j];
        }
        if(i>=m || j>=n){
            return Integer.MAX_VALUE;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int right = fun(arr,m,n,i,j+1,dp);
        int down = fun(arr,m,n,i+1,j,dp);
        return  dp[i][j] = arr[i][j]+Math.min(right,down);
    }
}
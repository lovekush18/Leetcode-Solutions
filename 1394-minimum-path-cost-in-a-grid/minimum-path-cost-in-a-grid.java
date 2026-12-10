class Solution {
    public int minPathCost(int[][] grid, int[][] moveCost) {

        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i],-1);
        }

        int ans = Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            ans = Math.min(ans,cost(grid,moveCost,0,i,m,n,dp));
        }
        return ans;
    }

    public int cost(int[][] grid, int[][] moveCost, int i, int j, int m, int n, int[][] dp) {
        
        if(i>=m || j>=n){
            return Integer.MAX_VALUE;
        }

        if(i==m-1){
            return grid[i][j];
        }

        if(dp[i][j]!=-1){
            return dp[i][j];
        }

        int ans = Integer.MAX_VALUE;
        for(int k = 0;k<n;k++){
            int a = cost(grid,moveCost,i+1,k,m,n,dp);
            int b = moveCost[grid[i][j]][k];
            ans = Math.min(ans,a+b);
        }

        return dp[i][j] = ans+grid[i][j];
    }
}
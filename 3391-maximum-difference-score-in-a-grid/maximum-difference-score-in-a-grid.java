class Solution {
    public int maxScore(List<List<Integer>> grid) {
        int m = grid.size();
        int n = grid.get(0).size();
        int[][] dp = new int[m][n];
        for (int i = 0; i < m; i++) {
            Arrays.fill(dp[i], -1);
        }
        int ans = Integer.MIN_VALUE;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if(solve(grid, i, j, m, n, dp)!=Integer.MIN_VALUE){
                     ans = Math.max(ans, solve(grid, i, j, m, n, dp)-grid.get(i).get(j));
                }
               
                
            }
        }
        return ans;
    }
    public int solve(List<List<Integer>> list , int i , int j , int m , int n, int[][] dp){

        if(i>=m || j>=n){
            return Integer.MIN_VALUE;
        }

        if(i==m-1 && j==n-1){
            return Integer.MIN_VALUE;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int right = Integer.MIN_VALUE;
        int down = Integer.MIN_VALUE;
        
        if(j!=n-1){
            right = Math.max((list.get(i).get(j+1)),solve(list,i,j+1,m,n,dp));
        }
            
        if(i!=m-1){
            down = Math.max((list.get(i+1).get(j)),solve(list,i+1,j,m,n,dp));
        }
        return dp[i][j] = Math.max(right,down);

        
            
        
    }
}
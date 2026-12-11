class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int[][] dp = new int[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],Integer.MAX_VALUE);
        }
        int ans = Integer.MAX_VALUE;
        for(int j=0;j<n;j++){ 
            ans =  Math.min(ans,fun(matrix,0,j,n,n,dp));
        }
        return ans;
    }
    public int fun(int[][] matrix,int i, int j,int row,int col,int[][] dp){
        if(i>=row || j>=col){
            return Integer.MAX_VALUE;
        }
        if(i==row-1){
            dp[i][j] = matrix[i][j];
            return dp[i][j];
        }
        if(dp[i][j]!=Integer.MAX_VALUE){
            return dp[i][j];
        }
        
        int a = fun(matrix,i+1,j,row,col,dp);
        int b = Integer.MAX_VALUE;
        if(j!=0){
            b = fun(matrix,i+1,j-1,row,col,dp);
        }
        int c = Integer.MAX_VALUE;
        if(j!=col-1){
            c = fun(matrix,i+1,j+1,row,col,dp);
        }
        int l = Math.min(a,Math.min(b,c));
        if(l==Integer.MAX_VALUE){
            return dp[i][j] = Integer.MAX_VALUE;
        }
        return dp[i][j] = l+matrix[i][j];

        
    }
}
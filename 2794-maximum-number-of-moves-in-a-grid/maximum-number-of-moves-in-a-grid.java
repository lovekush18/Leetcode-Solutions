class Solution {
    public int maxMoves(int[][] mat) {
      int m = mat.length;
      int n = mat[0].length;
      int[][] dp = new int[m][n];
      for(int i=0;i<m;i++){
          Arrays.fill(dp[i],-1);
      }
      int ans = Integer.MIN_VALUE;
      for(int i = 0;i<m;i++){
          ans = Math.max(ans,solve(mat,i,0,m,n,dp));
      } 
      return ans;
      
    }
    
    public int solve(int[][] mat , int i , int j , int m , int n,int[][] dp){
        
        if(i>=m || j>=n){
            return 0;
        }
        if(j==n-1){
            dp[i][j] = 0;
            return dp[i][j];
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int a = 0;
        int b = 0;
        int c = 0;
        if(mat[i][j]<mat[i][j+1]){
            a = 1 + solve(mat,i, j+1,m,n,dp);
        }
        if(i!=0 && mat[i][j]<mat[i-1][j+1] ){
            b = 1 + solve(mat,i-1, j+1,m,n,dp);
        }
        if(i!=m-1 && mat[i][j]<mat[i+1][j+1]){
            c = 1 + solve(mat,i+1,j+1,m,n,dp);
        }
        return dp[i][j] = Math.max(a,Math.max(b,c));
        
    }
}
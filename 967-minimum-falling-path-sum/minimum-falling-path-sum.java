class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int ans = Integer.MAX_VALUE;
        int[][] dp = new int[m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i],Integer.MAX_VALUE);
        }
        for(int l=0;l<n;l++){
            ans = Math.min(ans,fun(matrix,0,l,m,n,dp));
        }
        return ans;
    }
    public int fun(int[][] matrix, int cr, int cc,int m,int n,int[][] dp){
        
        if(cc>=n || cr>=m || cc<0){
            return Integer.MAX_VALUE;
        }
        if(cr==m-1){
            dp[cr][cc] = matrix[cr][cc];
            return dp[cr][cc];
        }
        if(dp[cr][cc]!=Integer.MAX_VALUE){
            return dp[cr][cc];
        }
        int a = Integer.MAX_VALUE;
        int c = Integer.MAX_VALUE;
        if(cc>0){
            a = fun(matrix,cr+1,cc-1,m,n,dp);
        }
        int b = fun(matrix,cr+1,cc,m,n,dp);
        if(cc<n-1)
        {
            c = fun(matrix,cr+1,cc+1,m,n,dp);
        }
        int m1 = Math.min(a,Math.min(b,c));
        if(m1==Integer.MAX_VALUE){
            return m1;
        }
        return dp[cr][cc] = m1+matrix[cr][cc];
    }
}
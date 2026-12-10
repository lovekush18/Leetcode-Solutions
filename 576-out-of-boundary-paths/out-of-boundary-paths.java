class Solution {
    static long mod = 1000000007;
    public int findPaths(int m, int n, int maxMove, int startRow, int startColumn) {

        int[][][] dp = new int[m+1][n+1][maxMove+1];
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                Arrays.fill(dp[i][j], -1);
            }
        }

        int l = fun(m,n,maxMove,startRow,startColumn,dp);
        return (int) (l%mod);
    
    }

     public static int fun(int m, int n, int maxMove, int i, int j, int[][][] dp){

        if(i<0 || j<0 || i>=m || j>=n){
            return 1;
        }
        
        if(maxMove==0) return 0;
        if(dp[i][j][maxMove]!=-1){
            return dp[i][j][maxMove];
        }
        

        int right = fun(m,n,maxMove-1,i,j+1,dp);
        int left = fun(m,n,maxMove-1,i,j-1,dp);
        int up = fun(m,n,maxMove-1,i-1,j,dp);
        int down = fun(m,n,maxMove-1,i+1,j,dp);
        
        long l8 = (long)right + left + up+ down;
        int m2 = (int)(l8%mod);

        return dp[i][j][maxMove] = m2;
    }

}
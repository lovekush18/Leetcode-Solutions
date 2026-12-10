class Solution {
    public int uniquePathsWithObstacles(int[][] arr) {
        int m = arr.length;
        int n = arr[0].length;
        int[][] dp = new int[m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i],-1);
        }
        return check(m, n, 0, 0, arr, dp);
    }
    public static int check(int m, int n, int i, int j,int[][] arr,int[][] dp){
        if(i==m || j==n) return 0;
        if(arr[i][j]==1){
            return 0;
        }

        if(i==m-1 && j==n-1 && arr[i][j]!=1 ){
            
            dp[i][j] = 1;
            return dp[i][j];
            
           
        }
        
        if(dp[i][j]!=-1){
            return dp[i][j];
        }

        int rightways=check(m,n,i,j+1,arr,dp);
        int downways=check(m,n,i+1,j,arr,dp);
        
        return dp[i][j]= rightways + downways;
        
    }
}  
    

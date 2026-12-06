class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int m = triangle.size();
        int n = triangle.get(0).size();
        int[][] dp = new int[m][m];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i],Integer.MAX_VALUE);
        }
        return fun(triangle,0,0,m,n,dp);

    }

    public int fun(List<List<Integer>> list, int i , int j , int m , int n, int[][] dp){
        if(i>=m || j>=list.get(i).size()){
            return Integer.MAX_VALUE;
        }
        if(i==m-1){
             dp[i][j] = list.get(i).get(j);
            return dp[i][j];
        }
        if(dp[i][j]!=Integer.MAX_VALUE){
            return dp[i][j];
        }
        int a = fun(list,i+1,j,m,n,dp);
        int b = fun(list,i+1,j+1,m,n,dp);
        return  dp[i][j] = list.get(i).get(j) + Math.min(a,b);
    }

    
}
class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int m = triangle.size();
        int[][] dp = new int[m][m];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i],Integer.MAX_VALUE);
        }
        return fun(triangle,0,0,m,dp);

    }

    public int fun(List<List<Integer>> list, int i , int j , int m , int[][] dp){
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
        int a = fun(list,i+1,j,m,dp);
        int b = fun(list,i+1,j+1,m,dp);
        return  dp[i][j] = list.get(i).get(j) + Math.min(a,b);
    }

    
}
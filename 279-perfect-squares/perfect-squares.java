class Solution {
    public int numSquares(int n) {
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
        return fun(n,dp);
    }

    public int fun(int n, int[] arr){
        if(n==0){
            arr[n] = 0;
            return arr[n];
        }
        if(arr[n]!=-1){
            return arr[n];
        }
        int ans = Integer.MAX_VALUE;
        for(int i=1;i*i<=n;i++){
            int a = fun(n-i*i,arr);
            ans = Math.min(ans,1+a);
        }
        return arr[n] = ans;
    }
}
class Solution {
    public int countValidStrings(int n, int k) {
        long mod = 1000000007;
        int ans = 1;
        for(int i=0;i<n;i++){
            if(i<k){
                long m = (long)ans*26;
                ans = (int)(m%mod);
            }
            else{
                long u = (long)ans*25;
                ans = (int)(u%mod);
            }
        }
        return ans;
    }
}
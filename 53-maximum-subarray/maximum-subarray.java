class Solution {
    public int maxSubArray(int[] nums) {
        // int n = nums.length;
        // int max = Integer.MIN_VALUE;
        // for(int start = 0; start<n;start++){
        //     int cursum = 0;
        //         for(int end = start; end<n; end++){
        //             cursum = cursum+nums[end];
        //             if(cursum>max){
        //                 max = cursum;
        //             }
        //         }
            
        // }
        // return max;
        // o(n^2)
        int n = nums.length;
        int cursum = 0;
        int maxsum =Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            cursum = cursum+nums[i];
            if(cursum>maxsum){
                maxsum = Math.max(cursum,maxsum);
            }
            if(cursum<0) cursum = 0;
        }
        return maxsum;
    }
}
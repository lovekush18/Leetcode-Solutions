class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int count = 1;
        int total = intervals.length;
        Arrays.sort(intervals,(a,b)->a[1]-b[1]);
        int lastfinishtime = intervals[0][1];
        for(int i=1;i<intervals.length;i++){
            if(intervals[i][0]>=lastfinishtime){
               count++;
               lastfinishtime = intervals[i][1];
            }
        }
        return total - count;
    }
}
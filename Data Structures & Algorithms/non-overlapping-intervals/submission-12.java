class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a,b) ->  Integer.compare(a[1], b[1]));
        int erase = 0, prevEnd = intervals[0][1];

        for(int i=1; i<intervals.length; i++) {
            int start = intervals[i][0];
            int end = intervals[i][1];

            if (start < prevEnd) {
                erase++;
            } 
            else {
                prevEnd = Math.max(prevEnd, end);
            }
        }
        return erase;
    }
}
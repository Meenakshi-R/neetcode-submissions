class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();

        for (int[] interval : intervals) {
            if (newInterval != null) {
                int start = interval[0];
                int end = interval[1];

                if (newInterval[0] > end) {
                    result.add(interval);
                }
                else if (newInterval[1] < start) {
                    result.add(newInterval);
                    result.add(interval);
                    newInterval = null;
                }
                else {
                    newInterval[0] = Math.min(newInterval[0], start);
                    newInterval[1] = Math.max(newInterval[1], end);
                }
            }
            else {
                result.add(interval);
            }
        }
        if (newInterval != null) {
            result.add(newInterval);
        }
        return result.toArray(new int[result.size()][]);
    }
}

import java.util.Arrays;

class Solution {
    public int leetcode435(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

        int count = 0;
        int end = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < end) {
                count++; // Overlap, remove current interval
            } else {
                end = intervals[i][1]; // Keep current interval
            }
        }

        return count;
    }
}
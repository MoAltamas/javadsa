
class Solution {
    public int maxFreeTime(int eventTime, int k,
                           int[] startTime, int[] endTime) {

        int n = startTime.length;

        int[] gaps = new int[n + 1];

        // Calculate gaps before, between and after meetings
        gaps[0] = startTime[0];

        for (int i = 1; i < n; i++) {
            gaps[i] = startTime[i] - endTime[i - 1];
        }

        gaps[n] = eventTime - endTime[n - 1];

        // Sliding window of size k + 1
        int windowSum = 0;
        int maxFreeTime = 0;

        for (int i = 0; i <= n; i++) {
            windowSum += gaps[i];

            if (i >= k) {
                maxFreeTime = Math.max(maxFreeTime, windowSum);
                windowSum -= gaps[i - k];
            }
        }

        return maxFreeTime;
    }
}

class Solution {
    public int earliestFinishTime(int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {
        int minEnd = Integer.MAX_VALUE;
        for (int i = 0; i < landStartTime.length; i++) {
            minEnd = Math.min(minEnd, landStartTime[i] + landDuration[i]);
        }
        int minEndW = Integer.MAX_VALUE;
        int res = Integer.MAX_VALUE;
        for (int i = 0; i < waterStartTime.length; i++) {
            res = Math.min(res, waterStartTime[i] + waterDuration[i] + Math.max(0, minEnd - waterStartTime[i]));
            minEndW = Math.min(minEndW, waterStartTime[i] + waterDuration[i]);
        }
        for (int i = 0; i < landStartTime.length; i++) {
            res = Math.min(res, landStartTime[i] + landDuration[i] + Math.max(0, minEndW - landStartTime[i]));
        }
        return res;
    }
}
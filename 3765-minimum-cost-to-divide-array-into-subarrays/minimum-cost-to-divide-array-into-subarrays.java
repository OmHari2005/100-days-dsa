class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] pn = new long[n + 1];
        long[] pc = new long[n + 1];
        for (int i = 0; i < n; i++) {
            pn[i + 1] = pn[i] + nums[i];
            pc[i + 1] = pc[i] + cost[i];
        }
        long[] dp = new long[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            dp[i] = Long.MAX_VALUE;
            for (int j = i + 1; j <= n; j++) {
                long cur = pn[j] * (pc[j] - pc[i]) + (long) k * (pc[n] - pc[i]) + dp[j];
                dp[i] = Math.min(dp[i], cur);
            }
        }
        return dp[0];
    }
}
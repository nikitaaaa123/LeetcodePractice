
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
        java.util.Arrays.fill(dp, Long.MAX_VALUE);
        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                long curr = pn[j + 1] * (pc[j + 1] - pc[i])
                          + (long) k * (pc[n] - pc[i])
                          + dp[j + 1];

                dp[i] = Math.min(dp[i], curr);
            }
        }

        return dp[0];
    }
}

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long totalCost = prefCost[n];
        long kLong = k;
        long[] dp = new long[n + 1];

        // Primitive deque storing candidate split indices j in [0..n]
        int[] deque = new int[n + 1];
        int head = 0;
        int tail = 0;
        deque[tail++] = 0;

        for (int i = 1; i <= n; i++) {
            long x = prefNums[i] + kLong;

            // Pop front while next line on the lower hull gives a strictly smaller value at x
            while (tail - head >= 2 && eval(dp, prefCost, deque[head], x) >= eval(dp, prefCost, deque[head + 1], x)) {
                head++;
            }

            int bestJ = deque[head];
            dp[i] = prefNums[i] * prefCost[i] + kLong * totalCost + eval(dp, prefCost, bestJ, x);

            // Maintain lower hull for incoming line j = i (slope = -prefCost[i], intercept = dp[i])
            while (tail - head >= 2 && isBad(dp, prefCost, deque[tail - 2], deque[tail - 1], i)) {
                tail--;
            }
            deque[tail++] = i;
        }

        return dp[n];
    }

    private long eval(long[] dp, long[] prefCost, int j, long x) {
        return dp[j] - prefCost[j] * x;
    }

    // Returns true if line j2 is redundant/dominated between j1 and j3 on the lower hull.
    // Slopes are m(j) = -prefCost[j] (non-increasing), so m1 >= m2 >= m3.
    private boolean isBad(long[] dp, long[] prefCost, int j1, int j2, int j3) {
        long m1 = -prefCost[j1];
        long m2 = -prefCost[j2];
        long m3 = -prefCost[j3];
        long b1 = dp[j1];
        long b2 = dp[j2];
        long b3 = dp[j3];

        // Avoid overflow by checking cross-products in double/128-bit-safe comparison
        // Intersection(l1, l2) >= Intersection(l2, l3)  <=>  (b2 - b1)/(m1 - m2) >= (b3 - b2)/(m2 - m3)
        double lhs = (double) (b2 - b1) * (m2 - m3);
        double rhs = (double) (b3 - b2) * (m1 - m2);
        return lhs >= rhs;
    }
}
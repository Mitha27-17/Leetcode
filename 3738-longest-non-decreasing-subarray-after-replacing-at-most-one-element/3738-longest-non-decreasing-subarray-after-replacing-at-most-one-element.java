class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 1) {
            return n;
        }

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        int ans = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
            if (left[i] > ans) {
                ans = left[i];
            }
        }

        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        for (int i = 0; i < n; i++) {
            int a = (i > 0) ? left[i - 1] : 0;
            int b = (i + 1 < n) ? right[i + 1] : 0;

            if (i > 0 && i + 1 < n && nums[i - 1] <= nums[i + 1]) {
                int merged = a + b + 1;
                if (merged > ans) {
                    ans = merged;
                }
            } else {
                int singleSide = (a > b ? a : b) + 1;
                if (singleSide > ans) {
                    ans = singleSide;
                }
            }
        }

        return ans;
    }
}
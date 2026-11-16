package leetcode.problems._3364_minimum_positive_sum_subarray;

import java.util.List;

class Solution {

    public int minimumSumSubarray(List<Integer> nums, int l, int r) {

        int n = nums.size();
        int[] prefixSums = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            prefixSums[i] = nums.get(i - 1) + prefixSums[i - 1];
        }

        int minimum = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            for (int length = l; length <= r && i + length <= n; length++) {
                int sum = prefixSums[i + length] - prefixSums[i];
                if (sum > 0) {
                    minimum = Math.min(sum, minimum);
                }
            }
        }

        return minimum == Integer.MAX_VALUE ? -1 : minimum;
    }
}

package leetcode.problems._3105_longest_strictly_increasing_or_strictly_decreasing_subarray;

class Solution {

    public int longestMonotonicSubarray(int[] nums) {

        int increasing = 1;
        int decreasing = 1;
        int max = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[i - 1]) {
                increasing++;
                decreasing = 1;
            } else if (nums[i] < nums[i - 1]) {
                decreasing++;
                increasing = 1;
            } else {
                increasing = 1;
                decreasing = 1;
            }
            max = Math.max(max, increasing);
            max = Math.max(max, decreasing);
        }

        return max;
    }
}

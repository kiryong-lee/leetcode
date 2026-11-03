package leetcode.problems._3736_minimum_moves_to_equal_array_elements_iii;

class Solution {

    public int minMoves(int[] nums) {

        int max = 0;
        for (int num : nums) {
            max = Math.max(max, num);
        }
        int moves = 0;
        for (int num : nums) {
            moves += (max - num);
        }

        return moves;
    }
}

package leetcode.problems._1385_find_the_distance_value_between_two_arrays;

class Solution {

    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {

        int output = 0;
        for (int num : arr1) {
            if (isFarFromAll(arr2, num, d)) {
                output++;
            }
        }

        return output;
    }

    private boolean isFarFromAll(int[] arr, int target, int d) {
        for (int num : arr) {
            if (Math.abs(num - target) <= d) {
                return false;
            }
        }
        return true;
    }
}

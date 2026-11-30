package leetcode.problems._3411_maximum_subarray_with_equal_products;

class Solution {

    public int maxLength(int[] nums) {

        int maxLength = 2;
        for (int i = 0; i < nums.length; i++) {
            int prod = nums[i];
            int subGcd = nums[i];
            int subLcm = nums[i];
            for (int j = i + 1; j < nums.length; j++) {
                prod = prod * nums[j];
                if (prod > 25_200) {
                    break;
                }
                subGcd = gcd(subGcd, nums[j]);
                subLcm = lcm(subLcm, nums[j]);
                if (subGcd * subLcm == prod) {
                    maxLength = Math.max(maxLength, j - i + 1);
                }
            }
        }

        return maxLength;
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    private static int lcm(int a, int b) {
        return a / gcd(a, b) * b;
    }
}

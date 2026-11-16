package leetcode.problems._2243_calculate_digit_sum_of_a_string;

class Solution {

    public String digitSum(String s, int k) {

        while (s.length() > k) {
            StringBuilder nextS = new StringBuilder();
            for (int i = 0; i < s.length(); i += k) {
                int groupSum = 0;
                for (int j = 0; j < k && i + j < s.length(); j++) {
                    groupSum += s.charAt(i + j) - '0';
                }
                nextS.append(groupSum);
            }
            s = nextS.toString();
        }

        return s;
    }
}

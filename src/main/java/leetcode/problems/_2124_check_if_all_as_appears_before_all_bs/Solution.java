package leetcode.problems._2124_check_if_all_as_appears_before_all_bs;

class Solution {

    public boolean checkString(String s) {
        boolean seenB = false;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'b') {
                seenB = true;
            }else if (seenB && s.charAt(i) == 'a') {
                return false;
            }
        }

        return true;
    }
}

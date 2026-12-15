package leetcode.problems._3884_first_matching_character_from_both_ends;

class Solution {

    public int firstMatchingIndex(String s) {

        int n = s.length();
        int last = n / 2;
        for (int i = 0; i <= last; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }

        return -1;
    }
}

package leetcode.problems._1844_replace_all_digits_with_characters;

class Solution {

    public String replaceDigits(String s) {

        int n = s.length();
        StringBuilder sb = new StringBuilder(n);
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                sb.append(s.charAt(i));
            } else {
                char c = s.charAt(i - 1);
                int x = s.charAt(i) - '0';
                sb.append(shift(c, x));
            }
        }
        return sb.toString();
    }

    public char shift(char c, int x) {

        return (char) (c + x);
    }
}

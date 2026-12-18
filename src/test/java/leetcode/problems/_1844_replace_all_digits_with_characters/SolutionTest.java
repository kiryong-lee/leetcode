package leetcode.problems._1844_replace_all_digits_with_characters;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void sampleCase1() {
        assertEquals("abcdef", solution.replaceDigits("a1c1e1"));
    }

    @Test
    void sampleCase2() {
        assertEquals("abbdcfdhe", solution.replaceDigits("a1b2c3d4e"));
    }
}

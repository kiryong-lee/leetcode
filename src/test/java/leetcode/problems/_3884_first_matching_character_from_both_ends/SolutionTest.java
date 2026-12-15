package leetcode.problems._3884_first_matching_character_from_both_ends;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void sampleCase1() {
        assertEquals(1, solution.firstMatchingIndex("abcacbd"));
    }

    @Test
    void sampleCase2() {
        assertEquals(1, solution.firstMatchingIndex("abc"));
    }

    @Test
    void sampleCase3() {
        assertEquals(-1, solution.firstMatchingIndex("abcdab"));
    }
}

package leetcode.problems._2124_check_if_all_as_appears_before_all_bs;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void sampleCase1() {
        assertTrue(solution.checkString("aaabbb"));
    }

    @Test
    void sampleCase2() {
        assertFalse(solution.checkString("abab"));
    }

    @Test
    void sampleCase3() {
        assertTrue(solution.checkString("bbb"));
    }
}

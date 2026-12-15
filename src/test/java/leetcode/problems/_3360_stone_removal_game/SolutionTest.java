package leetcode.problems._3360_stone_removal_game;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void sampleCase1() {
        assertTrue(solution.canAliceWin(12));
    }

    @Test
    void sampleCase2() {
        assertFalse(solution.canAliceWin(1));
    }
}

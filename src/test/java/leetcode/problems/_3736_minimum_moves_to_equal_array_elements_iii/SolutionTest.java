package leetcode.problems._3736_minimum_moves_to_equal_array_elements_iii;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void sampleCase1() {
        assertEquals(3, solution.minMoves(new int[]{2, 1, 3}));
    }

    @Test
    void sampleCase2() {
        assertEquals(2, solution.minMoves(new int[]{4, 4, 5}));
    }
}

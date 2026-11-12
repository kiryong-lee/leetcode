package leetcode.problems._3105_longest_strictly_increasing_or_strictly_decreasing_subarray;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void sampleCase1() {
        assertEquals(2, solution.longestMonotonicSubarray(new int[]{1, 4, 3, 3, 2}));
    }

    @Test
    void sampleCase2() {
        assertEquals(1, solution.longestMonotonicSubarray(new int[]{3, 3, 3, 3}));
    }

    @Test
    void sampleCase3() {
        assertEquals(3, solution.longestMonotonicSubarray(new int[]{3, 2, 1}));
    }
}

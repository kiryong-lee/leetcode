package leetcode.problems._3411_maximum_subarray_with_equal_products;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void sampleCase1() {
        assertEquals(5, solution.maxLength(new int[]{1, 2, 1, 2, 1, 1, 1}));
    }

    @Test
    void sampleCase2() {
        assertEquals(3, solution.maxLength(new int[]{2, 3, 4, 5, 6}));
    }

    @Test
    void sampleCase3() {
        assertEquals(5, solution.maxLength(new int[]{1, 2, 3, 1, 4, 5, 1}));
    }
}

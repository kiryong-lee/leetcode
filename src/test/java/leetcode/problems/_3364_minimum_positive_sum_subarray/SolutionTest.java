package leetcode.problems._3364_minimum_positive_sum_subarray;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void sampleCase1() {
        assertEquals(1, solution.minimumSumSubarray(List.of(3, -2, 1, 4), 2, 3));
    }

    @Test
    void sampleCase2() {
        assertEquals(-1, solution.minimumSumSubarray(List.of(-2, 2, -3, 1), 2, 3));
    }

    @Test
    void sampleCase3() {
        assertEquals(3, solution.minimumSumSubarray(List.of(1, 2, 3, 4), 2, 4));
    }
}

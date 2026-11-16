package leetcode.problems._2243_calculate_digit_sum_of_a_string;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void sampleCase1() {
        assertEquals("135", solution.digitSum("11111222223", 3));
    }

    @Test
    void sampleCase2() {
        assertEquals("000", solution.digitSum("00000000", 3));
    }
}

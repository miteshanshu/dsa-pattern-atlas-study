package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Checks the two practice solutions the row carries. */
class WeightedIntervalSchedulingPracticeTest {

    @Test
    void q354NestsFourEnvelopes() {
        assertEquals(3, Q354.maxEnvelopes(new int[][] {{5, 4}, {6, 4}, {6, 7}, {2, 3}}));
    }

    @Test
    void q354RejectsEqualWidths() {
        assertEquals(1, Q354.maxEnvelopes(new int[][] {{1, 1}, {1, 1}, {1, 1}}));
        assertEquals(1, Q354.maxEnvelopes(new int[][] {{2, 3}, {2, 9}, {2, 5}}));
    }

    @Test
    void q354HandlesEmptyAndSingle() {
        assertEquals(0, Q354.maxEnvelopes(new int[][] {}));
        assertEquals(1, Q354.maxEnvelopes(new int[][] {{4, 5}}));
    }

    @Test
    void q33FindsTheTargetInARotatedArray() {
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        assertEquals(4, Q33.search(nums, 0));
        assertEquals(0, Q33.search(nums, 4));
        assertEquals(6, Q33.search(nums, 2));
        assertEquals(-1, Q33.search(nums, 3));
    }

    @Test
    void q33HandlesOneElementAndNoRotation() {
        assertEquals(0, Q33.search(new int[] {1}, 1));
        assertEquals(-1, Q33.search(new int[] {1}, 0));
        assertEquals(2, Q33.search(new int[] {1, 2, 3}, 3));
        assertEquals(-1, Q33.search(new int[] {}, 1));
    }
}

package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class AssignCookiesPracticeTest {

    @Test
    void theFirstBoatExampleTakesOne() {
        assertEquals(1, Q881.numRescueBoats(new int[] {1, 2}, 3));
        assertEquals(1, Q881.brute(new int[] {1, 2}, 3));
    }

    @Test
    void theSecondBoatExampleTakesThree() {
        assertEquals(3, Q881.numRescueBoats(new int[] {3, 2, 2, 1}, 3));
        assertEquals(3, Q881.brute(new int[] {3, 2, 2, 1}, 3));
    }

    @Test
    void theThirdBoatExampleTakesFour() {
        assertEquals(4, Q881.numRescueBoats(new int[] {3, 5, 3, 4}, 5));
        assertEquals(4, Q881.brute(new int[] {3, 5, 3, 4}, 5));
    }

    @Test
    void aPersonAtTheLimitTravelsAlone() {
        assertEquals(2, Q881.numRescueBoats(new int[] {5, 1}, 5));
        assertEquals(2, Q881.brute(new int[] {5, 1}, 5));
    }

    @Test
    void everyPairFits() {
        assertEquals(3, Q881.numRescueBoats(new int[] {2, 2, 2, 2, 2, 2}, 4));
        assertEquals(3, Q881.brute(new int[] {2, 2, 2, 2, 2, 2}, 4));
    }

    @Test
    void theBoatsAgreeWithTheBruteOnSmallRows() {
        Random random = new Random(2113);
        for (int trial = 0; trial < 150; trial++) {
            int size = random.nextInt(7) + 1;
            int limit = random.nextInt(9) + 1;
            int[] people = new int[size];
            for (int i = 0; i < size; i++) {
                people[i] = random.nextInt(limit) + 1;
            }
            assertEquals(Q881.brute(people, limit), Q881.numRescueBoats(people, limit),
                    "size " + size + " limit " + limit);
        }
    }

    @Test
    void theFirstPairExampleTakesFour() {
        assertEquals(4, Q561.arrayPairSum(new int[] {1, 4, 3, 2}));
        assertEquals(4, Q561.brute(new int[] {1, 4, 3, 2}));
    }

    @Test
    void theSecondPairExampleTakesNine() {
        assertEquals(9, Q561.arrayPairSum(new int[] {6, 2, 6, 5, 1, 2}));
        assertEquals(9, Q561.brute(new int[] {6, 2, 6, 5, 1, 2}));
    }

    @Test
    void negativeValuesAreAllowed() {
        assertEquals(-6, Q561.arrayPairSum(new int[] {-1, -2, -3, -4}));
        assertEquals(-6, Q561.brute(new int[] {-1, -2, -3, -4}));
    }

    @Test
    void aSinglePairTakesItsSmallerValue() {
        assertEquals(3, Q561.arrayPairSum(new int[] {7, 3}));
        assertEquals(3, Q561.brute(new int[] {7, 3}));
    }

    @Test
    void thePairsAgreeWithTheBruteOnSmallRows() {
        Random random = new Random(2114);
        for (int trial = 0; trial < 150; trial++) {
            int pairs = random.nextInt(3) + 1;
            int[] nums = new int[pairs * 2];
            for (int i = 0; i < nums.length; i++) {
                nums[i] = random.nextInt(21) - 10;
            }
            assertEquals(Q561.brute(nums), Q561.arrayPairSum(nums), "pairs " + pairs);
        }
    }
}

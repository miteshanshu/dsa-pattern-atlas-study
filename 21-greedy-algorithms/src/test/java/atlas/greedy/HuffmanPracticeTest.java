package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class HuffmanPracticeTest {

    @Test
    void theFirstHalvingExampleTakesThree() {
        assertEquals(3, Q2208.halveArray(new int[] {5, 19, 8, 1}));
        assertEquals(3, Q2208.brute(new int[] {5, 19, 8, 1}));
    }

    @Test
    void theSecondHalvingExampleTakesThree() {
        assertEquals(3, Q2208.halveArray(new int[] {3, 8, 20}));
        assertEquals(3, Q2208.brute(new int[] {3, 8, 20}));
    }

    @Test
    void oneNumberIsHalvedOnce() {
        assertEquals(1, Q2208.halveArray(new int[] {1}));
        assertEquals(1, Q2208.brute(new int[] {1}));
    }

    @Test
    void twoEqualNumbersTakeTwoSteps() {
        assertEquals(2, Q2208.halveArray(new int[] {2, 2}));
        assertEquals(2, Q2208.brute(new int[] {2, 2}));
    }

    @Test
    void theHalvingAgreesWithTheSearchOnSmallRows() {
        Random random = new Random(2116);
        for (int trial = 0; trial < 60; trial++) {
            int size = random.nextInt(3) + 1;
            int[] nums = new int[size];
            for (int i = 0; i < size; i++) {
                nums[i] = random.nextInt(8) + 1;
            }
            assertEquals(Q2208.brute(nums), Q2208.halveArray(nums), "size " + size);
        }
    }

    @Test
    void theFirstGiftExampleLeavesTwentyNine() {
        assertEquals(29, Q2558.pickGifts(new int[] {25, 64, 9, 4, 100}, 4));
        assertEquals(29, Q2558.simulate(new int[] {25, 64, 9, 4, 100}, 4));
    }

    @Test
    void theSecondGiftExampleLeavesFour() {
        assertEquals(4, Q2558.pickGifts(new int[] {1, 1, 1, 1}, 4));
        assertEquals(4, Q2558.simulate(new int[] {1, 1, 1, 1}, 4));
    }

    @Test
    void noSecondsLeaveThePilesAlone() {
        assertEquals(30, Q2558.pickGifts(new int[] {10, 20}, 0));
        assertEquals(30, Q2558.simulate(new int[] {10, 20}, 0));
    }

    @Test
    void aSinglePileTakesTheRootEachSecond() {
        assertEquals(4, Q2558.pickGifts(new int[] {16}, 1));
        assertEquals(4, Q2558.simulate(new int[] {16}, 1));
        assertEquals(2, Q2558.pickGifts(new int[] {16}, 2));
    }

    @Test
    void theGiftsAgreeWithTheRescanOnRandomRows() {
        Random random = new Random(2117);
        for (int trial = 0; trial < 100; trial++) {
            int size = random.nextInt(5) + 1;
            int[] gifts = new int[size];
            for (int i = 0; i < size; i++) {
                gifts[i] = random.nextInt(50) + 1;
            }
            int seconds = random.nextInt(6);
            assertEquals(Q2558.simulate(gifts, seconds), Q2558.pickGifts(gifts, seconds), "seconds " + seconds);
        }
    }

    @Test
    void aHalvingThatFallsShortNeedsASecondStep() {
        assertEquals(2, Q2208.halveArray(new int[] {8, 8}));
        assertEquals(2, Q2208.halveArray(new int[] {8, 1}));
    }
}

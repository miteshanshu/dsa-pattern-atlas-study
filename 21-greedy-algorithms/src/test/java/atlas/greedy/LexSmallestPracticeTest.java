package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class LexSmallestPracticeTest {

    @Test
    void theOwnProblemMatchesItsStatementExamples() {
        assertEquals("aay", Q1663.getSmallestString(3, 27));
        assertEquals("aaszz", Q1663.getSmallestString(5, 73));
    }

    @Test
    void theOwnProblemIsTheSmallestOfItsLengthAndSum() {
        assertEquals("aay", Q1663.byFeasibility(3, 27));
        assertEquals("aay", Q1663.brute(3, 27));
        assertEquals("aaszz", Q1663.byFeasibility(5, 73));
    }

    @Test
    void theOwnProblemAgreesWithTheSearchOnShortCases() {
        for (int n = 1; n <= 3; n++) {
            for (int k = n; k <= n * 26; k++) {
                assertEquals(Q1663.brute(n, k), Q1663.getSmallestString(n, k), n + "/" + k);
            }
        }
    }

    @Test
    void theSwapExampleTakesThePreviousPermutation() {
        assertArrayEquals(new int[] {3, 1, 2}, Q1053.prevPermOpt1(new int[] {3, 2, 1}));
        assertArrayEquals(new int[] {3, 1, 2}, Q1053.brute(new int[] {3, 2, 1}));
    }

    @Test
    void equalValuesCannotBeImproved() {
        assertArrayEquals(new int[] {1, 1, 1}, Q1053.prevPermOpt1(new int[] {1, 1, 1}));
        assertArrayEquals(new int[] {1, 1, 1}, Q1053.brute(new int[] {1, 1, 1}));
    }

    @Test
    void aMixedArraySwapsItsFirstValueDown() {
        assertArrayEquals(new int[] {1, 3, 1, 3}, Q1053.prevPermOpt1(new int[] {3, 1, 1, 3}));
        assertArrayEquals(new int[] {1, 3, 1, 3}, Q1053.brute(new int[] {3, 1, 1, 3}));
    }

    @Test
    void theSwapAgreesWithEverySingleSwap() {
        Random random = new Random(2122);
        for (int trial = 0; trial < 100; trial++) {
            int count = 1 + random.nextInt(6);
            int[] arr = new int[count];
            for (int i = 0; i < count; i++) {
                arr[i] = 1 + random.nextInt(4);
            }
            assertArrayEquals(Q1053.brute(arr), Q1053.prevPermOpt1(arr), java.util.Arrays.toString(arr));
        }
    }

    @Test
    void theRemovalExampleScoresNineteen() {
        assertEquals(19, Q1717.maximumGain("cdbcbbaaabab", 4, 5));
        assertEquals(19, Q1717.brute("cdbcbbaaabab", 4, 5));
    }

    @Test
    void theSecondRemovalExampleScoresTwenty() {
        assertEquals(20, Q1717.maximumGain("aabbaaxybbaabb", 5, 4));
        assertEquals(20, Q1717.brute("aabbaaxybbaabb", 5, 4));
    }

    @Test
    void aStringWithNoPairsScoresNothing() {
        assertEquals(0, Q1717.maximumGain("xyz", 4, 5));
        assertEquals(0, Q1717.brute("xyz", 4, 5));
    }

    @Test
    void theRemovalScoreAgreesWithTryingBothOrders() {
        Random random = new Random(2122);
        for (int trial = 0; trial < 100; trial++) {
            int count = 1 + random.nextInt(10);
            StringBuilder built = new StringBuilder();
            for (int i = 0; i < count; i++) {
                built.append("abc".charAt(random.nextInt(3)));
            }
            String s = built.toString();
            int x = 1 + random.nextInt(9);
            int y = 1 + random.nextInt(9);
            assertEquals(Q1717.brute(s, x, y), Q1717.maximumGain(s, x, y), s + " " + x + " " + y);
        }
    }
}

package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class BestCandidateTest {

    @Test
    void theLessonTakesTheBestAffordableTask() {
        int[] need = {0, 1, 2};
        int[] gain = {1, 2, 3};
        assertEquals(3L, BestCandidate.maxBudget(2, 0, need, gain));
        assertEquals(3L, BestCandidate.maxBudgetByScan(2, 0, need, gain));
        assertEquals(3L, BestCandidate.brute(2, 0, need, gain));
    }

    @Test
    void nothingAffordableLeavesTheBudgetAlone() {
        int[] need = {5, 6};
        int[] gain = {7, 8};
        assertEquals(0L, BestCandidate.maxBudget(3, 0, need, gain));
        assertEquals(0L, BestCandidate.maxBudgetByScan(3, 0, need, gain));
        assertEquals(0L, BestCandidate.brute(3, 0, need, gain));
    }

    @Test
    void oneRoundTakesTheLargestAffordableGain() {
        int[] need = {0, 0, 0};
        int[] gain = {1, 5, 2};
        assertEquals(5L, BestCandidate.maxBudget(1, 0, need, gain));
        assertEquals(5L, BestCandidate.maxBudgetByScan(1, 0, need, gain));
        assertEquals(5L, BestCandidate.brute(1, 0, need, gain));
    }

    @Test
    void equalGainsGiveTheSameBudget() {
        int[] need = {0, 0};
        int[] gain = {4, 4};
        assertEquals(18L, BestCandidate.maxBudget(2, 10, need, gain));
        assertEquals(18L, BestCandidate.maxBudgetByScan(2, 10, need, gain));
        assertEquals(18L, BestCandidate.brute(2, 10, need, gain));
    }

    @Test
    void aTaskIsNeverTakenTwice() {
        int[] need = {0};
        int[] gain = {9};
        assertEquals(9L, BestCandidate.maxBudget(5, 0, need, gain));
    }

    @Test
    void noTasksLeavesTheStartBudget() {
        assertEquals(7L, BestCandidate.maxBudget(5, 7, new int[0], new int[0]));
        assertEquals(7L, BestCandidate.brute(5, 7, new int[0], new int[0]));
    }

    @Test
    void zeroRoundsLeavesTheStartBudget() {
        int[] need = {0, 0};
        int[] gain = {5, 5};
        assertEquals(4L, BestCandidate.maxBudget(0, 4, need, gain));
    }

    @Test
    void theStartBudgetMayAlreadyCoverEverything() {
        int[] need = {0, 1};
        int[] gain = {1, 1};
        assertEquals(102L, BestCandidate.maxBudget(2, 100, need, gain));
        assertEquals(102L, BestCandidate.maxBudgetByScan(2, 100, need, gain));
    }

    @Test
    void aLargeGainUnlocksALaterTask() {
        int[] need = {0, 3, 4};
        int[] gain = {3, 5, 5};
        assertEquals(8L, BestCandidate.maxBudget(2, 0, need, gain));
        assertEquals(8L, BestCandidate.maxBudgetByScan(2, 0, need, gain));
        assertEquals(8L, BestCandidate.brute(2, 0, need, gain));
    }

    @Test
    void theBudgetNeverFalls() {
        int[] need = {0, 0, 1};
        int[] gain = {2, 3, 4};
        long before = 1;
        for (int rounds = 0; rounds <= 3; rounds++) {
            long after = BestCandidate.maxBudget(rounds, 1, need, gain);
            assertTrue(after >= before);
            before = after;
        }
    }

    @Test
    void everySmallCaseAgreesWithTheSearch() {
        for (int n = 0; n <= 3; n++) {
            int[] need = new int[n];
            int[] gain = new int[n];
            for (int mask = 0; mask < 100; mask++) {
                int seed = mask * 31 + n;
                Random random = new Random(seed);
                for (int i = 0; i < n; i++) {
                    need[i] = random.nextInt(3);
                    gain[i] = 1 + random.nextInt(3);
                }
                for (long start = 0; start <= 2; start++) {
                    for (int rounds = 0; rounds <= 3; rounds++) {
                        long heap = BestCandidate.maxBudget(rounds, start, need, gain);
                        assertEquals(heap, BestCandidate.maxBudgetByScan(rounds, start, need, gain));
                        assertEquals(heap, BestCandidate.brute(rounds, start, need, gain));
                    }
                }
            }
        }
    }

    @Test
    void randomCasesAgreeWithTheSearch() {
        Random random = new Random(2123);
        for (int trial = 0; trial < 200; trial++) {
            int n = 1 + random.nextInt(6);
            int[] need = new int[n];
            int[] gain = new int[n];
            for (int i = 0; i < n; i++) {
                need[i] = random.nextInt(6);
                gain[i] = 1 + random.nextInt(5);
            }
            long start = random.nextInt(4);
            long heap = BestCandidate.maxBudget(3, start, need, gain);
            assertEquals(heap, BestCandidate.maxBudgetByScan(3, start, need, gain));
            assertEquals(heap, BestCandidate.brute(3, start, need, gain));
        }
    }
}

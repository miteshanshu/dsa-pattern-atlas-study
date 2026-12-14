package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import java.util.TreeSet;
import org.junit.jupiter.api.Test;

/** The two practice readings: a set that keeps a heap of what came back, and piles that lose half. */
class HeapPracticeTest {

    @Test
    void q2336AnswersTheOfficialSequence() {
        Q2336 set = new Q2336();
        assertEquals(1, set.popSmallest());
        assertEquals(2, set.popSmallest());
        set.addBack(1);
        assertEquals(1, set.popSmallest());
    }

    @Test
    void q2336SkipsAValueTheSetStillHolds() {
        Q2336 set = new Q2336();
        set.addBack(5);
        for (int expected = 1; expected <= 5; expected++) {
            assertEquals(expected, set.popSmallest());
        }
    }

    @Test
    void q2336NeverRepeatsAValue() {
        Q2336 set = new Q2336();
        TreeSet<Integer> model = new TreeSet<>();
        int next = 1;
        Random random = new Random(23362336L);
        for (int round = 0; round < 400; round++) {
            if (random.nextBoolean()) {
                int popped = set.popSmallest();
                int wanted = model.isEmpty() ? next++ : model.pollFirst();
                assertEquals(wanted, popped, "round " + round);
            } else {
                int value = 1 + random.nextInt(40);
                set.addBack(value);
                if (value < next) {
                    model.add(value);
                }
            }
        }
    }

    @Test
    void q1962AnswersTheOfficialExamples() {
        assertEquals(12, Q1962.minStoneSum(new int[] {5, 4, 9}, 2));
        assertEquals(12, Q1962.minStoneSum(new int[] {4, 3, 6, 7}, 3));
    }

    @Test
    void q1962LeavesASinglePileHalved() {
        assertEquals(5, Q1962.minStoneSum(new int[] {10}, 1));
    }

    @Test
    void q1962WithNoRoundsLeavesTheTotalAlone() {
        assertEquals(17, Q1962.minStoneSum(new int[] {5, 4, 8}, 0));
    }

    @Test
    void q1962NeverIncreasesTheTotal() {
        Random random = new Random(19621962L);
        for (int round = 0; round < 200; round++) {
            int[] piles = new int[1 + random.nextInt(6)];
            int total = 0;
            for (int i = 0; i < piles.length; i++) {
                piles[i] = 1 + random.nextInt(50);
                total += piles[i];
            }
            int k = random.nextInt(6);
            int left = Q1962.minStoneSum(piles, k);
            assertTrue(left <= total, "round " + round);
        }
    }

    @Test
    void q1962AgreesWithEveryChoice() {
        Random random = new Random(1962L);
        for (int round = 0; round < 120; round++) {
            int[] piles = new int[1 + random.nextInt(4)];
            for (int i = 0; i < piles.length; i++) {
                piles[i] = 1 + random.nextInt(20);
            }
            int k = random.nextInt(4);
            assertEquals(best(piles.clone(), k), Q1962.minStoneSum(piles, k), "round " + round);
        }
    }

    private static int best(int[] piles, int rounds) {
        if (rounds == 0) {
            int total = 0;
            for (int pile : piles) {
                total += pile;
            }
            return total;
        }
        int answer = Integer.MAX_VALUE;
        for (int i = 0; i < piles.length; i++) {
            int held = piles[i];
            piles[i] = held - held / 2;
            answer = Math.min(answer, best(piles, rounds - 1));
            piles[i] = held;
        }
        return answer;
    }
}

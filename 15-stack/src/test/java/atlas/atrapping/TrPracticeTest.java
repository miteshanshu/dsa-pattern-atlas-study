package atlas.atrapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class TrPracticeTest {
    @Test
    void pattern132OfficialExamples() {
        assertEquals(false, Q456.find132pattern(new int[] {1, 2, 3, 4}));
        assertEquals(true, Q456.find132pattern(new int[] {3, 1, 4, 2}));
        assertEquals(true, Q456.find132pattern(new int[] {-1, 3, 2, 0}));
    }

    @Test
    void pattern132MatchesEveryTriple() {
        Random random = new Random(456);
        for (int t = 0; t < 150; t++) {
            int n = 1 + random.nextInt(7);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) {
                nums[i] = random.nextInt(7) - 3;
            }
            assertEquals(TrapOracle.has132(nums), Q456.find132pattern(nums));
        }
    }

    @Test
    void pattern132OnShortArrays() {
        assertEquals(false, Q456.find132pattern(new int[] {1}));
        assertEquals(false, Q456.find132pattern(new int[] {1, 2}));
        assertEquals(true, Q456.find132pattern(new int[] {1, 3, 2}));
        assertEquals(false, Q456.find132pattern(new int[] {2, 1, 3}));
    }

    @Test
    void bagOfTokensOfficialExamples() {
        assertEquals(0, Q948.bagOfTokensScore(new int[] {100}, 50));
        assertEquals(1, Q948.bagOfTokensScore(new int[] {200, 100}, 150));
    }

    @Test
    void bagOfTokensMatchesEveryOrder() {
        Random random = new Random(948);
        for (int t = 0; t < 80; t++) {
            int n = 1 + random.nextInt(4);
            int[] tokens = new int[n];
            for (int i = 0; i < n; i++) {
                tokens[i] = 1 + random.nextInt(8);
            }
            int power = random.nextInt(12);
            assertEquals(TrapOracle.bestScore(tokens, power), Q948.bagOfTokensScore(tokens, power));
        }
    }

    @Test
    void bagOfTokensOnOneToken() {
        assertEquals(1, Q948.bagOfTokensScore(new int[] {50}, 100));
        assertEquals(0, Q948.bagOfTokensScore(new int[] {50}, 49));
    }

    @Test
    void bagOfTokensWithNoPower() {
        assertEquals(0, Q948.bagOfTokensScore(new int[] {1, 1, 1}, 0));
        assertEquals(3, Q948.bagOfTokensScore(new int[] {1, 1, 1}, 3));
    }
}

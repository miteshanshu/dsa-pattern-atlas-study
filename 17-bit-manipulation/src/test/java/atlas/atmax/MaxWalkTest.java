package atlas.atmax;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class MaxWalkTest {

    @Test
    void theLessonAnswersTwentyEight() {
        assertEquals(28, MaxWalk.greedy(new int[] {3, 10, 5, 25, 2, 8}).best());
        assertEquals(28, MaxWalk.trie(new int[] {3, 10, 5, 25, 2, 8}).best());
    }

    @Test
    void bothRoutesAgreeOnFiveHundredRandomArrays() {
        Random random = new Random(1715);
        for (int i = 0; i < 500; i++) {
            int length = random.nextInt(20) + 1;
            int[] values = new int[length];
            for (int j = 0; j < length; j++) {
                values[j] = random.nextInt(1 << 12);
            }
            int greedy = MaxWalk.greedy(values).best();
            assertEquals(greedy, MaxWalk.trie(values).best(), "array " + i);
            assertEquals(greedy, MaxOracle.best(values), "array " + i);
        }
    }

    @Test
    void aSingleValueHasNoPartner() {
        assertEquals(0, MaxWalk.greedy(new int[] {7}).best());
        assertEquals(0, MaxWalk.trie(new int[] {7}).best());
    }

    @Test
    void zerosAnswerZero() {
        assertEquals(0, MaxWalk.greedy(new int[] {0, 0, 0}).best());
        assertEquals(0, MaxWalk.trie(new int[] {0, 0, 0}).best());
    }

    @Test
    void equalValuesAnswerZero() {
        assertEquals(0, MaxWalk.greedy(new int[] {9, 9}).best());
        assertEquals(0, MaxWalk.trie(new int[] {9, 9}).best());
    }

    @Test
    void theWidestPairIsAllOnes() {
        assertEquals((1 << 12) - 1, MaxWalk.trie(new int[] {0, (1 << 12) - 1}).best());
        assertEquals((1 << 12) - 1, MaxWalk.greedy(new int[] {0, (1 << 12) - 1}).best());
    }

    @Test
    void theCountersReportTheBitsWalked() {
        assertEquals(31, MaxWalk.greedy(new int[] {1, 2}).bits());
        assertEquals(31, MaxWalk.trie(new int[] {1, 2}).bits());
        assertEquals(62, MaxWalk.greedy(new int[] {1, 2}).steps());
        assertEquals(124, MaxWalk.trie(new int[] {1, 2}).steps());
    }

    @Test
    void theOracleAgreesWithItself() {
        assertTrue(MaxOracle.best(new int[] {3, 10, 5, 25, 2, 8}) == 28);
        assertEquals(7, MaxOracle.best(new int[] {0, 7}));
    }

    @Test
    void missingEmptyAndNegativeValuesAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> MaxWalk.greedy(null));
        assertThrows(IllegalArgumentException.class, () -> MaxWalk.trie(null));
        assertThrows(IllegalArgumentException.class, () -> MaxWalk.greedy(new int[0]));
        assertThrows(IllegalArgumentException.class, () -> MaxWalk.trie(new int[] {-1}));
        assertThrows(IllegalArgumentException.class, () -> MaxOracle.best(new int[0]));
    }
}

package atlas.hanoi;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class HanoiPracticeTest {
    @Test
    void firstGameExamplesAndTheBuildingOracle() {
        KthCharacterOne one = new KthCharacterOne();
        assertEquals('b', one.kthCharacter(5));
        assertEquals('c', one.kthCharacter(10));
        assertEquals('a', one.kthCharacter(1));
        for (int k = 1; k <= 500; k++) assertEquals(HanoiOracle.kthByBuilding(k, new int[] {1, 1, 1, 1, 1, 1, 1, 1, 1}), one.kthCharacter(k), "k=" + k);
        assertEquals(1, one.calls(1));
        assertEquals(2, one.calls(5));
    }

    @Test
    void secondGameExamplesTheBuildingOracleAndTheLargestInput() {
        KthCharacterTwo two = new KthCharacterTwo();
        assertEquals('a', two.kthCharacter(5, new int[] {0, 0, 0}));
        assertEquals('b', two.kthCharacter(10, new int[] {0, 1, 0, 1}));
        Random r = new Random(3307);
        for (int rep = 0; rep < 400; rep++) {
            int m = 1 + r.nextInt(10);
            int[] ops = new int[m];
            for (int i = 0; i < m; i++) ops[i] = r.nextInt(2);
            for (int k = 1; k <= 1 << m; k++) assertEquals(HanoiOracle.kthByBuilding(k, ops), two.kthCharacter(k, ops), "k=" + k);
        }
        int[] big = new int[100];
        for (int i = 0; i < 100; i++) big[i] = r.nextInt(2);
        long k = 100_000_000_000_000L;
        assertEquals(HanoiOracle.kthByBits(k, big), two.kthCharacter(k, big));
        int[] ones = new int[100];
        java.util.Arrays.fill(ones, 1);
        assertEquals(HanoiOracle.kthByBits(k, ones), two.kthCharacter(k, ones));
        assertEquals(HanoiOracle.kthByBits(k - 1, ones), two.kthCharacter(k - 1, ones));
    }

    @Test
    void eliminationGameExamplesAndTwoOracles() {
        EliminationGame e = new EliminationGame();
        assertEquals(6, e.lastRemaining(9));
        assertEquals(1, e.lastRemaining(1));
        for (int n = 1; n <= 3000; n++) assertEquals(HanoiOracle.eliminationByList(n), e.lastRemaining(n), "n=" + n);
        Random r = new Random(390);
        for (int rep = 0; rep < 3000; rep++) {
            int n = 1 + r.nextInt(1_000_000_000);
            assertEquals(HanoiOracle.eliminationByHeadStep(n), e.lastRemaining(n), "n=" + n);
        }
        assertEquals(HanoiOracle.eliminationByHeadStep(1_000_000_000), e.lastRemaining(1_000_000_000));
        assertEquals(4, e.calls(9));
    }
}

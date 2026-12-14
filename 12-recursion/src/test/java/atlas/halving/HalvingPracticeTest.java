package atlas.halving;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class HalvingPracticeTest {
    @Test
    void arrangingCoinsExamplesAndTheLoopOracle() {
        ArrangingCoins a = new ArrangingCoins();
        assertEquals(2, a.arrangeCoins(5));
        assertEquals(3, a.arrangeCoins(8));
        assertEquals(1, a.arrangeCoins(1));
        for (int n = 1; n <= 5000; n++) assertEquals(HalvingOracle.rowsByLoop(n), a.arrangeCoins(n), "n=" + n);
        assertEquals(65_535, a.arrangeCoins(Integer.MAX_VALUE));
        assertEquals(65_535, a.arrangeCoins(2_147_450_880));
        assertEquals(65_534, a.arrangeCoins(2_147_450_879));
        Random r = new Random(441);
        for (int rep = 0; rep < 300; rep++) {
            int n = 1 + r.nextInt(Integer.MAX_VALUE - 1);
            assertEquals(HalvingOracle.rowsByLoop(n), a.arrangeCoins(n), "n=" + n);
        }
    }

    @Test
    void singleElementExamplesAndTheXorOracle() {
        SingleSortedElement s = new SingleSortedElement();
        assertEquals(2, s.singleNonDuplicate(new int[] {1, 1, 2, 3, 3, 4, 4, 8, 8}));
        assertEquals(10, s.singleNonDuplicate(new int[] {3, 3, 7, 7, 10, 11, 11}));
        assertEquals(5, s.singleNonDuplicate(new int[] {5}));
        Random r = new Random(540);
        for (int rep = 0; rep < 3000; rep++) {
            int pairs = r.nextInt(40);
            int[] values = new int[2 * pairs + 1];
            int single = r.nextInt(pairs + 1);
            int next = r.nextInt(3), at = 0;
            for (int p = 0; p <= pairs; p++) {
                values[at++] = next;
                if (p != single) values[at++] = next;
                next += 1 + r.nextInt(3);
            }
            assertEquals(HalvingOracle.singleByXor(values), s.singleNonDuplicate(values), Arrays.toString(values));
        }
        int[] big = new int[99_999];
        for (int i = 0; i < big.length; i++) big[i] = i / 2;
        assertEquals(49_999, s.singleNonDuplicate(big));
        for (int i = 0; i < big.length; i++) big[i] = (i + 1) / 2;
        assertEquals(0, s.singleNonDuplicate(big));
    }

    @Test
    void factorialZeroesExamplesAndTheScanOracle() {
        FactorialZeroes f = new FactorialZeroes();
        assertEquals(5, f.preimageSizeFZF(0));
        assertEquals(0, f.preimageSizeFZF(5));
        assertEquals(5, f.preimageSizeFZF(3));
        for (int k = 0; k <= 400; k++) assertEquals(HalvingOracle.preimageByScan(k), f.preimageSizeFZF(k), "k=" + k);
    }

    @Test
    void factorialZeroesAtTheLargestK() {
        FactorialZeroes f = new FactorialZeroes();
        int low = 999_999_000;
        boolean[] attained = new boolean[1001];
        long zeros = 0;
        for (long j = 1; zeros <= 1_000_000_000L; j++) {
            zeros++;
            for (long y = j; y % 5 == 0; y /= 5) zeros++;
            if (zeros >= low && zeros <= 1_000_000_000L) attained[(int) (zeros - low)] = true;
        }
        for (int k = low; k <= 1_000_000_000; k++) assertEquals(attained[k - low] ? 5 : 0, f.preimageSizeFZF(k), "k=" + k);
    }
}

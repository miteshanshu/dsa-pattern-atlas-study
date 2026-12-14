package atlas.hashing;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CountPairsTest {
    private static long oracle(int[] values, int target) {
        long count = 0;
        for (int i = 0; i < values.length; i++) {
            for (int j = i + 1; j < values.length; j++) {
                BigInteger sum = BigInteger.valueOf(values[i]).add(BigInteger.valueOf(values[j]));
                if (sum.equals(BigInteger.valueOf(target))) count++;
            }
        }
        return count;
    }

    private static void check(int[] values, int target) {
        int[] before = values.clone();
        long expected = oracle(values, target);
        assertEquals(expected, CountPairs.enumerate(values, target));
        assertEquals(expected, CountPairs.prefixFrequencies(values, target));
        assertEquals(expected, CountPairs.sortedRuns(values, target));
        assertArrayEquals(before, values);
    }

    @Test void exhaustiveSmallWordsAndTargets() {
        for (int length = 0; length <= 7; length++) {
            int words = (int) Math.pow(3, length);
            for (int word = 0; word < words; word++) {
                int[] values = new int[length];
                int rest = word;
                for (int i = 0; i < length; i++) {
                    values[i] = rest % 3 - 1;
                    rest /= 3;
                }
                for (int target = -3; target <= 3; target++) check(values, target);
            }
        }
    }

    @Test void arbitraryFullIntsAndOverflowTraps() {
        Random random = new Random(806);
        for (int trial = 0; trial < 3000; trial++) {
            int[] values = new int[random.nextInt(15)];
            for (int i = 0; i < values.length; i++) values[i] = random.nextInt();
            int target = random.nextInt();
            if (trial % 2 == 0 && values.length >= 2) values[1] = target - values[0];
            check(values, target);
        }
        for (int target : new int[]{Integer.MIN_VALUE, -1, 0, 1, Integer.MAX_VALUE}) {
            check(new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE,
                    Integer.MAX_VALUE, -1, 0, 1}, target);
        }
        assertEquals(0, CountPairs.prefixFrequencies(new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE}, 0));
    }

    @Test void multiplicityExceedsIntButDoesNotMutateInput() {
        int[] values = new int[100000];
        assertEquals(4999950000L, CountPairs.prefixFrequencies(values, 0));
        assertEquals(4999950000L, CountPairs.sortedRuns(values, 0));
        Arrays.fill(values, 4);
        Arrays.fill(values, 0, 50000, 2);
        assertEquals(2500000000L, CountPairs.prefixFrequencies(values, 6));
        assertEquals(2500000000L, CountPairs.sortedRuns(values, 6));
        assertEquals(2, values[0]);
        assertEquals(4, values[99999]);
    }

    @Test void nullEmptySingletonAndPermutationContracts() {
        assertThrows(NullPointerException.class, () -> CountPairs.enumerate(null, 0));
        assertThrows(NullPointerException.class, () -> CountPairs.prefixFrequencies(null, 0));
        assertThrows(NullPointerException.class, () -> CountPairs.sortedRuns(null, 0));
        check(new int[0], 0);
        check(new int[]{3}, 6);
        check(new int[]{2, 4, 2, 4, 4}, 6);
        check(new int[]{4, 2, 4, 4, 2}, 6);
        check(new int[]{3, 3, 3, 3}, 6);
        assertEquals(6, CountPairs.prefixFrequencies(new int[]{2, 4, 2, 4, 4}, 6));
    }
}

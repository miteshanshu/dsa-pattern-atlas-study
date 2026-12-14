package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Random;
import java.util.Set;
import org.junit.jupiter.api.Test;

/** The two practice readings of the eleventh row. */
class MergeKPracticeTest {

    @Test
    void twoListsInterleave() {
        assertArrayEquals(new int[] {1, 1, 2, 3, 4, 4},
                Q21.toArray(Q21.mergeTwoLists(Q21.of(1, 2, 4), Q21.of(1, 3, 4))));
    }

    @Test
    void twoEmptyListsGiveNothing() {
        assertArrayEquals(new int[0], Q21.toArray(Q21.mergeTwoLists(Q21.of(), Q21.of())));
        assertArrayEquals(new int[] {0}, Q21.toArray(Q21.mergeTwoLists(Q21.of(), Q21.of(0))));
    }

    @Test
    void oneListAloneIsReturnedWhole() {
        assertArrayEquals(new int[] {1, 2, 3}, Q21.toArray(Q21.mergeTwoLists(Q21.of(1, 2, 3), Q21.of())));
    }

    @Test
    void theLinkedMergeKeepsEveryValueOnRandomInput() {
        Random random = new Random(21);
        for (int trial = 0; trial < 200; trial++) {
            int[] first = sortedRandom(random, 1 + random.nextInt(6));
            int[] second = sortedRandom(random, 1 + random.nextInt(6));
            int[] got = Q21.toArray(Q21.mergeTwoLists(Q21.of(first), Q21.of(second)));
            int[] expected = MergeK.mergeTwo(first, second);
            assertArrayEquals(expected, got);
        }
    }

    private static int[] sortedRandom(Random random, int length) {
        int[] values = new int[length];
        for (int i = 0; i < length; i++) {
            values[i] = random.nextInt(20);
        }
        Arrays.sort(values);
        return values;
    }

    @Test
    void theTwelfthSuperUglyNumber() {
        assertEquals(32, Q313.nthSuperUglyNumber(12, new int[] {2, 7, 13, 19}));
        assertEquals(1, Q313.nthSuperUglyNumber(1, new int[] {2, 3, 5}));
    }

    @Test
    void theSuperUglyNumbersAreTheUglyNumbersWhenThePrimesAreTwoThreeFive() {
        assertEquals(12, Q313.nthSuperUglyNumber(10, new int[] {2, 3, 5}));
        assertEquals(15, Q313.nthSuperUglyNumber(11, new int[] {2, 3, 5}));
    }

    @Test
    void everyNumberProducedHasOnlyTheGivenPrimes() {
        Random random = new Random(313);
        int[] primes = {2, 3, 5, 7};
        List<Integer> seen = new ArrayList<>();
        PriorityQueue<Long> heap = new PriorityQueue<>();
        Set<Long> known = new HashSet<>();
        heap.add(1L);
        known.add(1L);
        while (seen.size() < 60) {
            long value = heap.poll();
            seen.add((int) value);
            for (int prime : primes) {
                long next = value * prime;
                if (known.add(next)) {
                    heap.add(next);
                }
            }
        }
        for (int index = 0; index < 40; index++) {
            assertEquals(seen.get(index), Q313.nthSuperUglyNumber(index + 1, primes));
        }
        for (int index = 0; index < 60; index++) {
            int value = seen.get(index);
            int rest = value;
            for (int prime : primes) {
                while (rest % prime == 0) {
                    rest /= prime;
                }
            }
            assertEquals(1, rest);
        }
    }
}

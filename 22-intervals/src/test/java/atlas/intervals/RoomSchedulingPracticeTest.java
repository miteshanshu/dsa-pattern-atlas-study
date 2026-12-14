package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class RoomSchedulingPracticeTest {

    @Test
    void q373FirstExample() {
        assertEquals(List.of(List.of(1, 2), List.of(1, 4), List.of(1, 6)),
                Q373.kSmallestPairs(new int[] {1, 7, 11}, new int[] {2, 4, 6}, 3));
    }

    @Test
    void q373SecondExample() {
        assertEquals(List.of(List.of(1, 1), List.of(1, 1)),
                Q373.kSmallestPairs(new int[] {1, 1, 2}, new int[] {1, 2, 3}, 2));
    }

    @Test
    void q373WithAnEmptyInputOrNoPairsWanted() {
        assertTrue(Q373.kSmallestPairs(new int[0], new int[] {1}, 3).isEmpty());
        assertTrue(Q373.kSmallestPairs(new int[] {1}, new int[0], 3).isEmpty());
        assertTrue(Q373.kSmallestPairs(new int[] {1}, new int[] {1}, 0).isEmpty());
    }

    @Test
    void q373StopsAtEveryPairWhenKIsLarger() {
        assertEquals(4, Q373.kSmallestPairs(new int[] {1, 2}, new int[] {3, 4}, 10).size());
    }

    @Test
    void q373MatchesABruteForceOnRandomCases() {
        Random random = new Random(373);
        for (int i = 0; i < 150; i++) {
            int[] nums1 = sortedArray(random, 1 + random.nextInt(4));
            int[] nums2 = sortedArray(random, 1 + random.nextInt(4));
            int k = 1 + random.nextInt(nums1.length * nums2.length + 1);
            assertEquals(bruteForcePairs(nums1, nums2, k), Q373.kSmallestPairs(nums1, nums2, k),
                    Arrays.toString(nums1) + " " + Arrays.toString(nums2) + " k " + k);
        }
    }

    @Test
    void q502FirstExample() {
        assertEquals(4, Q502.findMaximizedCapital(2, 0, new int[] {1, 2, 3}, new int[] {0, 1, 1}));
    }

    @Test
    void q502SecondExample() {
        assertEquals(6, Q502.findMaximizedCapital(3, 0, new int[] {1, 2, 3}, new int[] {0, 1, 2}));
    }

    @Test
    void q502WithNothingAffordable() {
        assertEquals(0, Q502.findMaximizedCapital(3, 0, new int[] {5, 6}, new int[] {4, 5}));
    }

    @Test
    void q502StopsWhenTheProjectsRunOut() {
        assertEquals(11, Q502.findMaximizedCapital(10, 1, new int[] {10}, new int[] {1}));
    }

    @Test
    void q502MatchesABruteForceOnRandomCases() {
        Random random = new Random(502);
        for (int i = 0; i < 150; i++) {
            int n = 1 + random.nextInt(5);
            int[] profits = new int[n];
            int[] capital = new int[n];
            for (int j = 0; j < n; j++) {
                profits[j] = 1 + random.nextInt(9);
                capital[j] = random.nextInt(8);
            }
            int k = 1 + random.nextInt(5);
            int w = random.nextInt(4);
            assertEquals(bruteForceCapital(k, w, profits, capital), Q502.findMaximizedCapital(k, w, profits, capital),
                    Arrays.toString(profits) + " " + Arrays.toString(capital) + " k " + k + " w " + w);
        }
    }

    private static int[] sortedArray(Random random, int size) {
        int[] values = new int[size];
        int current = random.nextInt(3);
        for (int i = 0; i < size; i++) {
            current += random.nextInt(3);
            values[i] = current;
        }
        return values;
    }

    private static List<List<Integer>> bruteForcePairs(int[] nums1, int[] nums2, int k) {
        List<int[]> pairs = new ArrayList<>();
        for (int i = 0; i < nums1.length; i++) {
            for (int j = 0; j < nums2.length; j++) {
                pairs.add(new int[] {nums1[i] + nums2[j], i, j});
            }
        }
        pairs.sort((a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0])
                : a[1] != b[1] ? Integer.compare(a[1], b[1]) : Integer.compare(a[2], b[2]));
        List<List<Integer>> out = new ArrayList<>();
        for (int i = 0; i < Math.min(k, pairs.size()); i++) {
            int[] pair = pairs.get(i);
            out.add(List.of(nums1[pair[1]], nums2[pair[2]]));
        }
        return out;
    }

    private static int bruteForceCapital(int k, int w, int[] profits, int[] capital) {
        boolean[] used = new boolean[profits.length];
        int capitalNow = w;
        for (int round = 0; round < k; round++) {
            int best = -1;
            for (int i = 0; i < profits.length; i++) {
                if (!used[i] && capital[i] <= capitalNow && (best < 0 || profits[i] > profits[best])) {
                    best = i;
                }
            }
            if (best < 0) {
                break;
            }
            used[best] = true;
            capitalNow += profits[best];
        }
        return capitalNow;
    }
}

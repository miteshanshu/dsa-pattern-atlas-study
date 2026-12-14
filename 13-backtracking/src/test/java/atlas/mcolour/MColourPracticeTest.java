package atlas.mcolour;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class MColourPracticeTest {
    @Test
    void splitFibonacciOfficialCases() {
        assertEquals(Arrays.asList(11, 0, 11, 11), SplitFibonacci.splitIntoFibonacci("1101111"));
        assertEquals(new ArrayList<Integer>(), SplitFibonacci.splitIntoFibonacci("112358130"));
        assertEquals(new ArrayList<Integer>(), SplitFibonacci.splitIntoFibonacci("0123"));
        assertEquals(Arrays.asList(123, 456, 579), SplitFibonacci.splitIntoFibonacci("123456579"));
    }

    @Test
    void splitFibonacciIsAFibonacciSplit() {
        Random random = new Random(4097);
        for (int round = 0; round < 200; round++) {
            List<Integer> pieces = new ArrayList<>();
            pieces.add(1 + random.nextInt(20));
            pieces.add(1 + random.nextInt(20));
            StringBuilder digits = new StringBuilder();
            boolean overflow = false;
            while (pieces.size() < 6) {
                long next = (long) pieces.get(pieces.size() - 1) + pieces.get(pieces.size() - 2);
                if (next > 5000) {
                    overflow = true;
                    break;
                }
                pieces.add((int) next);
            }
            if (overflow || pieces.size() < 3) {
                continue;
            }
            for (int value : pieces) {
                digits.append(value);
            }
            List<Integer> answer = SplitFibonacci.splitIntoFibonacci(digits.toString());
            assertEquals(pieces.size(), answer.size(), digits.toString());
            long a = answer.get(0);
            long b = answer.get(1);
            for (int i = 2; i < answer.size(); i++) {
                assertEquals(a + b, (long) answer.get(i), digits.toString());
                a = b;
                b = answer.get(i);
            }
        }
    }

    @Test
    void distanceSequenceOfficialCases() {
        assertEquals("[3, 1, 2, 3, 2]", Arrays.toString(DistanceSequence.constructDistancedSequence(3)));
        assertEquals("[5, 3, 1, 4, 3, 5, 2, 4, 2]", Arrays.toString(DistanceSequence.constructDistancedSequence(5)));
        assertEquals("[1]", Arrays.toString(DistanceSequence.constructDistancedSequence(1)));
    }

    @Test
    void distanceSequenceFollowsTheRule() {
        for (int n = 1; n <= 9; n++) {
            int[] answer = DistanceSequence.constructDistancedSequence(n);
            assertEquals(2 * n - 1, answer.length, "n " + n);
            boolean[] used = new boolean[n + 1];
            boolean[] filled = new boolean[answer.length];
            for (int at = 0; at < answer.length; at++) {
                if (filled[at]) {
                    continue;
                }
                int value = answer[at];
                assertTrue(value >= 1 && value <= n, "n " + n + " at " + at);
                assertTrue(!used[value], "one copy of " + value);
                used[value] = true;
                filled[at] = true;
                if (value == 1) {
                    continue;
                }
                assertTrue(at + value < answer.length && answer[at + value] == value, "pair at " + at);
                filled[at + value] = true;
            }
            for (int value = 1; value <= n; value++) {
                assertTrue(used[value], "value " + value);
            }
        }
    }

    @Test
    void visibleSticksOfficialCases() {
        assertEquals(3, VisibleSticks.rearrangeSticks(3, 2));
        assertEquals(1, VisibleSticks.rearrangeSticks(5, 5));
        assertEquals(647427950, VisibleSticks.rearrangeSticks(20, 11));
        assertEquals(0, VisibleSticks.rearrangeSticks(3, 0));
        assertEquals(0, VisibleSticks.rearrangeSticks(3, 4));
    }

    @Test
    void visibleSticksAgreesWithACount() {
        for (int n = 1; n <= 7; n++) {
            int[] wanted = slowCounts(n);
            for (int k = 1; k <= n; k++) {
                assertEquals(wanted[k], VisibleSticks.rearrangeSticks(n, k), "n " + n + " k " + k);
            }
        }
    }

    private static int[] slowCounts(int n) {
        int[] counts = new int[n + 1];
        int[] order = new int[n];
        for (int i = 0; i < n; i++) {
            order[i] = i + 1;
        }
        permute(order, 0, counts);
        return counts;
    }

    private static void permute(int[] order, int at, int[] counts) {
        if (at == order.length) {
            int visible = 0;
            int tallest = 0;
            for (int stick : order) {
                if (stick > tallest) {
                    tallest = stick;
                    visible++;
                }
            }
            counts[visible]++;
            return;
        }
        for (int i = at; i < order.length; i++) {
            int swap = order[at];
            order[at] = order[i];
            order[i] = swap;
            permute(order, at + 1, counts);
            order[i] = order[at];
            order[at] = swap;
        }
    }
}

package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The seventeenth reading: the two shortest ropes joined each round. */
class RopeMergeTest {

    @Test
    void theFourRopeLessonCaseCostsTwentyNine() {
        RopeMerge.Run heap = RopeMerge.byHeap(new int[] {4, 3, 2, 6});
        assertEquals(29, heap.cost());
        assertEquals("2+3=5; 4+5=9; 6+9=15", heap.plan());
        assertEquals(29, RopeMerge.byTwoQueues(new int[] {4, 3, 2, 6}).cost());
    }

    @Test
    void theReadingsAgreeOnEverySmallMultiset() {
        eachMultiset(new int[4], 0, 6, ropes -> {
            long heap = RopeMerge.byHeap(ropes).cost();
            long queues = RopeMerge.byTwoQueues(ropes).cost();
            long best = cheapest(ropes);
            assertEquals(best, heap, Arrays.toString(ropes));
            assertEquals(best, queues, Arrays.toString(ropes));
        });
    }

    @Test
    void theCountersDescribeTheJoinsTheyMade() {
        RopeMerge.Run run = RopeMerge.byHeap(new int[] {1, 2, 3, 4, 5});
        assertEquals(33, run.cost());
        assertEquals(4, run.merges());
        assertEquals(8, run.pops());
        assertEquals(3, run.pushes());
        assertEquals(4, run.plan().split("; ").length);
    }

    @Test
    void oneRopeAndNoRopesCostNothing() {
        assertEquals(0, RopeMerge.byHeap(new int[] {10}).cost());
        assertEquals(0, RopeMerge.byHeap(new int[0]).cost());
        assertEquals(0, RopeMerge.byTwoQueues(new int[] {10}).cost());
        assertEquals(0, RopeMerge.byTwoQueues(new int[0]).cost());
    }

    @Test
    void twoRopesCostTheirSum() {
        assertEquals(10, RopeMerge.byHeap(new int[] {5, 5}).cost());
        assertEquals(10, RopeMerge.byTwoQueues(new int[] {5, 5}).cost());
    }

    @Test
    void theUnevenCaseJoinsInOrderOfLength() {
        RopeMerge.Run run = RopeMerge.byHeap(new int[] {8, 4, 6, 12});
        assertEquals(58, run.cost());
        assertEquals("4+6=10; 8+10=18; 12+18=30", run.plan());
    }

    @Test
    void randomArraysAgreeBetweenTheTwoReadings() {
        Random random = new Random(2017);
        for (int trial = 0; trial < 300; trial++) {
            int[] ropes = new int[1 + random.nextInt(40)];
            for (int i = 0; i < ropes.length; i++) {
                ropes[i] = 1 + random.nextInt(1000);
            }
            assertEquals(RopeMerge.byHeap(ropes).cost(), RopeMerge.byTwoQueues(ropes).cost(),
                    Arrays.toString(ropes));
        }
    }

    @Test
    void theCostIsNeverBelowTheRopeTotal() {
        Random random = new Random(17);
        for (int trial = 0; trial < 100; trial++) {
            int[] ropes = new int[2 + random.nextInt(30)];
            long total = 0;
            for (int i = 0; i < ropes.length; i++) {
                ropes[i] = 1 + random.nextInt(100);
                total += ropes[i];
            }
            long cost = RopeMerge.byHeap(ropes).cost();
            assertTrue(cost >= total, Arrays.toString(ropes));
            assertTrue(cost <= total * (ropes.length - 1), Arrays.toString(ropes));
        }
    }

    @Test
    void aThousandRopesJoinInNineHundredNinetyNineRounds() {
        Random random = new Random(2017);
        int[] ropes = new int[1000];
        for (int i = 0; i < ropes.length; i++) {
            ropes[i] = 1 + random.nextInt(100);
        }
        RopeMerge.Run run = RopeMerge.byHeap(ropes);
        assertEquals(999, run.merges());
        assertEquals(1998, run.pops());
        assertEquals(998, run.pushes());
        assertEquals(run.cost(), RopeMerge.byTwoQueues(ropes).cost());
    }

    private interface Sink {
        void accept(int[] ropes);
    }

    private static void eachMultiset(int[] ropes, int at, int max, Sink sink) {
        if (at == ropes.length) {
            sink.accept(ropes.clone());
            return;
        }
        for (int value = 0; value <= max; value++) {
            ropes[at] = value;
            eachMultiset(ropes, at + 1, max, sink);
        }
        ropes[at] = 0;
    }

    private static long cheapest(int[] ropes) {
        List<Long> live = new ArrayList<>();
        for (int rope : ropes) {
            live.add((long) rope);
        }
        return cheapest(live, new HashMap<>());
    }

    private static long cheapest(List<Long> ropes, Map<String, Long> memo) {
        if (ropes.size() < 2) {
            return 0;
        }
        List<Long> sorted = new ArrayList<>(ropes);
        sorted.sort(null);
        String key = sorted.toString();
        Long seen = memo.get(key);
        if (seen != null) {
            return seen;
        }
        long best = Long.MAX_VALUE;
        for (int i = 0; i < sorted.size(); i++) {
            for (int j = i + 1; j < sorted.size(); j++) {
                List<Long> next = new ArrayList<>(sorted);
                long joined = sorted.get(i) + sorted.get(j);
                next.remove(j);
                next.remove(i);
                next.add(joined);
                best = Math.min(best, joined + cheapest(next, memo));
            }
        }
        memo.put(key, best);
        return best;
    }
}

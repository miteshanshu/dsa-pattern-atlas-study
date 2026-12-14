package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The nineteenth row's practice: 2462 and 1942, both a heap at the frontier. */
class RangeCoverPracticeTest {

    @Test
    void hiringExamplesCostElevenAndFour() {
        assertEquals(11, Q2462.totalCost(new int[] {17, 12, 10, 2, 7, 2, 11, 20, 8}, 3, 4));
        assertEquals(4, Q2462.totalCost(new int[] {1, 2, 4, 1}, 3, 3));
    }

    @Test
    void hiringMatchesThePlainSimulation() {
        Random random = new Random(2462);
        for (int trial = 0; trial < 200; trial++) {
            int size = 1 + random.nextInt(8);
            int[] costs = new int[size];
            for (int i = 0; i < size; i++) {
                costs[i] = 1 + random.nextInt(9);
            }
            int k = 1 + random.nextInt(size);
            int candidates = 1 + random.nextInt(size);
            assertEquals(plainCost(costs, k, candidates), Q2462.totalCost(costs, k, candidates),
                    Arrays.toString(costs) + " k=" + k + " c=" + candidates);
        }
    }

    @Test
    void hiringEveryoneCostsTheWholeArray() {
        int[] costs = {5, 1, 4, 2};
        assertEquals(12, Q2462.totalCost(costs, 4, 2));
    }

    @Test
    void chairExamplesGiveOneAndTwo() {
        assertEquals(1, Q1942.smallestChair(new int[][] {{1, 4}, {2, 3}, {4, 6}}, 1));
        assertEquals(2, Q1942.smallestChair(new int[][] {{3, 10}, {1, 5}, {2, 6}}, 0));
    }

    @Test
    void chairsMatchThePlainSimulation() {
        Random random = new Random(1942);
        for (int trial = 0; trial < 200; trial++) {
            int size = 1 + random.nextInt(5);
            int[][] times = new int[size][2];
            int clock = 1;
            for (int i = 0; i < size; i++) {
                clock += 1 + random.nextInt(3);
                times[i][0] = clock;
                times[i][1] = clock + 1 + random.nextInt(5);
            }
            int target = random.nextInt(size);
            assertEquals(plainChair(times, target), Q1942.smallestChair(times, target),
                    Arrays.deepToString(times) + " target=" + target);
        }
    }

    @Test
    void theFirstFriendAlwaysTakesChairZero() {
        assertEquals(0, Q1942.smallestChair(new int[][] {{1, 100}}, 0));
        assertEquals(0, Q1942.smallestChair(new int[][] {{5, 9}, {1, 2}}, 1));
    }

    private static long plainCost(int[] costs, int k, int candidates) {
        List<Integer> live = new ArrayList<>();
        for (int i = 0; i < costs.length; i++) {
            live.add(i);
        }
        long total = 0;
        for (int hired = 0; hired < k && !live.isEmpty(); hired++) {
            int best = -1;
            for (int at = 0; at < live.size(); at++) {
                boolean inFront = at < candidates;
                boolean inBack = at >= live.size() - candidates;
                if (!inFront && !inBack) {
                    continue;
                }
                if (best < 0) {
                    best = at;
                    continue;
                }
                int index = live.get(at);
                int held = live.get(best);
                if (costs[index] < costs[held] || (costs[index] == costs[held] && index < held)) {
                    best = at;
                }
            }
            total += costs[live.get(best)];
            live.remove(best);
        }
        return total;
    }

    private static int plainChair(int[][] times, int targetFriend) {
        int size = times.length;
        int[] chair = new int[size];
        int[] state = new int[size];
        boolean[] occupied = new boolean[64];
        int seated = 0;
        while (seated < size) {
            int next = -1;
            for (int i = 0; i < size; i++) {
                if (state[i] == 0 && (next < 0 || times[i][0] < times[next][0])) {
                    next = i;
                }
            }
            if (next < 0) {
                break;
            }
            int clock = times[next][0];
            for (int i = 0; i < size; i++) {
                if (state[i] == 1 && times[i][1] <= clock) {
                    occupied[chair[i]] = false;
                    state[i] = 2;
                }
            }
            int free = 0;
            while (occupied[free]) {
                free++;
            }
            occupied[free] = true;
            chair[next] = free;
            state[next] = 1;
            seated++;
            if (next == targetFriend) {
                return free;
            }
        }
        return -1;
    }
}

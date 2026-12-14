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

/** The sixteenth row's practice: 621 Task Scheduler and 1953 Maximum Number of Weeks. */
class CooldownPlannerPracticeTest {

    @Test
    void taskSchedulerExamplesGiveEightSixAndTen() {
        assertEquals(8, Q621.leastInterval(new char[] {'A', 'A', 'A', 'B', 'B', 'B'}, 2));
        assertEquals(6, Q621.leastInterval(new char[] {'A', 'C', 'A', 'B', 'D', 'B'}, 1));
        assertEquals(10, Q621.leastInterval(new char[] {'A', 'A', 'A', 'B', 'B', 'B'}, 3));
    }

    @Test
    void taskSchedulerMatchesTheShortestScheduleOnEverySmallInput() {
        for (int labels = 1; labels <= 3; labels++) {
            for (int n = 0; n <= 3; n++) {
                final int cooldown = n;
                multisets(new int[labels], 0, 3, counts -> {
                    char[] tasks = tasks(counts);
                    int shortest = shortest(tasks, cooldown);
                    assertEquals(shortest, Q621.leastInterval(tasks, cooldown), Arrays.toString(counts) + " n=" + cooldown);
                    assertTrue(Q621.leastInterval(tasks, cooldown) >= tasks.length);
                });
            }
        }
    }

    @Test
    void taskSchedulerHandlesTheLargestAllowedCooldown() {
        char[] tasks = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        assertEquals(26, Q621.leastInterval(tasks, 100));
        assertEquals(1, Q621.leastInterval(new char[] {'A'}, 100));
    }

    @Test
    void taskSchedulerRandomInputsAgreeWithTheFormula() {
        Random random = new Random(621);
        for (int trial = 0; trial < 300; trial++) {
            int size = 1 + random.nextInt(30);
            char[] tasks = new char[size];
            for (int i = 0; i < size; i++) {
                tasks[i] = (char) ('A' + random.nextInt(6));
            }
            int n = random.nextInt(8);
            assertEquals(CooldownPlanner.byFormula(tasks, n), Q621.leastInterval(tasks, n),
                    new String(tasks) + " n=" + n);
        }
    }

    @Test
    void weeksExamplesGiveSixSevenFifteenAndOne() {
        assertEquals(6, Q1953.numberOfWeeks(new int[] {1, 2, 3}));
        assertEquals(7, Q1953.numberOfWeeks(new int[] {5, 2, 1}));
        assertEquals(15, Q1953.numberOfWeeks(new int[] {5, 5, 5}));
        assertEquals(1, Q1953.numberOfWeeks(new int[] {1}));
    }

    @Test
    void weeksMatchTheLongestRunOnEverySmallInput() {
        for (int labels = 1; labels <= 3; labels++) {
            multisets(new int[labels], 0, 4, counts -> {
                int[] milestones = counts.clone();
                assertEquals(weeksLongest(milestones), Q1953.numberOfWeeks(milestones), Arrays.toString(counts));
            });
        }
    }

    @Test
    void aRunawayProjectLeavesMilestonesUnfinished() {
        int[] milestones = {1000, 1, 1};
        assertEquals(5, Q1953.numberOfWeeks(milestones));
        assertEquals(2000, Q1953.numberOfWeeks(new int[] {1000, 1000}));
    }

    @Test
    void noMilestonesMeansNoWeeks() {
        assertEquals(0, Q1953.numberOfWeeks(new int[] {0}));
        assertEquals(0, Q1953.numberOfWeeks(new int[0]));
    }

    private interface Sink {
        void accept(int[] counts);
    }

    private static void multisets(int[] counts, int at, int max, Sink sink) {
        if (at == counts.length) {
            sink.accept(counts.clone());
            return;
        }
        for (int value = 0; value <= max; value++) {
            counts[at] = value;
            multisets(counts, at + 1, max, sink);
        }
        counts[at] = 0;
    }

    private static char[] tasks(int[] counts) {
        StringBuilder text = new StringBuilder();
        for (int label = 0; label < counts.length; label++) {
            for (int i = 0; i < counts[label]; i++) {
                text.append((char) ('A' + label));
            }
        }
        return text.toString().toCharArray();
    }

    private static int shortest(char[] tasks, int n) {
        int[] counts = new int[26];
        for (char task : tasks) {
            counts[task - 'A']++;
        }
        int used = 0;
        for (int count : counts) {
            if (count > 0) {
                used++;
            }
        }
        int[] compact = new int[used];
        int at = 0;
        for (int count : counts) {
            if (count > 0) {
                compact[at++] = count;
            }
        }
        return shortestSearch(compact, new ArrayList<>(), n, new HashMap<>());
    }

    private static int shortestSearch(int[] counts, List<Integer> recent, int n, Map<String, Integer> memo) {
        boolean finished = true;
        for (int count : counts) {
            if (count > 0) {
                finished = false;
                break;
            }
        }
        if (finished) {
            return 0;
        }
        String key = Arrays.toString(counts) + recent;
        Integer seen = memo.get(key);
        if (seen != null) {
            return seen;
        }
        int best = Integer.MAX_VALUE;
        for (int label = 0; label < counts.length; label++) {
            if (counts[label] == 0 || recent.contains(label)) {
                continue;
            }
            counts[label]--;
            List<Integer> next = new ArrayList<>(recent);
            next.add(label);
            if (next.size() > n) {
                next.remove(0);
            }
            int rest = shortestSearch(counts, next, n, memo);
            counts[label]++;
            best = Math.min(best, 1 + rest);
        }
        if (best == Integer.MAX_VALUE) {
            List<Integer> next = new ArrayList<>(recent);
            next.add(-1);
            if (next.size() > n) {
                next.remove(0);
            }
            best = 1 + shortestSearch(counts, next, n, memo);
        }
        memo.put(key, best);
        return best;
    }

    private static int weeksLongest(int[] milestones) {
        return weeksSearch(milestones, -1, new HashMap<>());
    }

    private static int weeksSearch(int[] milestones, int last, Map<String, Integer> memo) {
        String key = Arrays.toString(milestones) + "|" + last;
        Integer seen = memo.get(key);
        if (seen != null) {
            return seen;
        }
        int best = 0;
        for (int project = 0; project < milestones.length; project++) {
            if (project == last || milestones[project] == 0) {
                continue;
            }
            milestones[project]--;
            best = Math.max(best, 1 + weeksSearch(milestones, project, memo));
            milestones[project]++;
        }
        memo.put(key, best);
        return best;
    }
}

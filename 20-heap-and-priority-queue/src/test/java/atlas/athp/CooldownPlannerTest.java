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

/** The sixteenth reading: the most frequent allowed task now, cooling down in a queue. */
class CooldownPlannerTest {

    @Test
    void theThreeLessonCasesTakeEightSixAndTenIntervals() {
        assertEquals(8, CooldownPlanner.byFormula("AAABBB".toCharArray(), 2));
        assertEquals(6, CooldownPlanner.byFormula("ACABDB".toCharArray(), 1));
        assertEquals(10, CooldownPlanner.byFormula("AAABBB".toCharArray(), 3));
        assertEquals(8, CooldownPlanner.byHeap("AAABBB".toCharArray(), 2).intervals());
        assertEquals(6, CooldownPlanner.byHeap("ACABDB".toCharArray(), 1).intervals());
        assertEquals(10, CooldownPlanner.byHeap("AAABBB".toCharArray(), 3).intervals());
    }

    @Test
    void theFormulaMatchesTheShortestScheduleOnEverySmallMultiset() {
        for (int labels = 1; labels <= 3; labels++) {
            for (int n = 0; n <= 3; n++) {
                final int cooldown = n;
                eachMultiset(new int[labels], 0, 3, counts -> {
                    char[] tasks = tasks(counts);
                    int shortest = shortest(tasks, cooldown);
                    assertEquals(shortest, CooldownPlanner.byFormula(tasks, cooldown), Arrays.toString(counts) + " n=" + cooldown);
                    assertEquals(shortest, CooldownPlanner.byHeap(tasks, cooldown).intervals(), Arrays.toString(counts) + " n=" + cooldown);
                }, cooldown);
            }
        }
    }

    @Test
    void everyPlanRespectsTheCooldownAndRunsEveryTask() {
        for (int n = 0; n <= 4; n++) {
            final int cooldown = n;
            eachMultiset(new int[3], 0, 3, counts -> {
                char[] tasks = tasks(counts);
                CooldownPlanner.Run run = CooldownPlanner.byHeap(tasks, cooldown);
                assertEquals(tasks.length, placements(run.plan()), Arrays.toString(counts));
                assertEquals(run.intervals(), run.plan().length());
                assertEquals(run.intervals() - tasks.length, run.idles());
                assertTrue(gapRespected(run.plan(), cooldown), run.plan() + " n=" + cooldown);
                assertEquals(Arrays.toString(counts), Arrays.toString(Arrays.copyOf(countsOf(run.plan()), counts.length)), run.plan());
            }, cooldown);
        }
    }

    @Test
    void theCountersMatchTheScheduleTheyDescribe() {
        CooldownPlanner.Run run = CooldownPlanner.byHeap("AAABBB".toCharArray(), 2);
        assertEquals(6, run.pops());
        assertEquals(run.waits(), run.releases());
        assertEquals(2, run.idles());
        assertEquals(8, run.intervals());
    }

    @Test
    void randomCasesAgreeBetweenTheTwoReadings() {
        Random random = new Random(2016);
        for (int trial = 0; trial < 400; trial++) {
            int labels = 1 + random.nextInt(4);
            int size = 1 + random.nextInt(12);
            char[] tasks = new char[size];
            for (int i = 0; i < size; i++) {
                tasks[i] = (char) ('A' + random.nextInt(labels));
            }
            int n = random.nextInt(6);
            assertEquals(CooldownPlanner.byFormula(tasks, n), CooldownPlanner.byHeap(tasks, n).intervals(),
                    new String(tasks) + " n=" + n);
        }
    }

    @Test
    void anEmptyScheduleTakesNoIntervals() {
        assertEquals(0, CooldownPlanner.byHeap(new char[0], 3).intervals());
        assertEquals(0, CooldownPlanner.byFormula(new char[0], 3));
    }

    @Test
    void oneTaskRunsOnce() {
        CooldownPlanner.Run run = CooldownPlanner.byHeap("A".toCharArray(), 100);
        assertEquals(1, run.intervals());
        assertEquals(0, run.idles());
        assertEquals(0, run.waits());
    }

    @Test
    void enoughVarietyNeedsNoIdle() {
        char[] tasks = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        CooldownPlanner.Run run = CooldownPlanner.byHeap(tasks, 5);
        assertEquals(26, run.intervals());
        assertEquals(0, run.idles());
    }

    @Test
    void oneHeavyTaskPaysTheFullCooldownBetweenCopies() {
        char[] tasks = "AAAAAAA".toCharArray();
        int formula = CooldownPlanner.byFormula(tasks, 3);
        assertEquals(formula, CooldownPlanner.byHeap(tasks, 3).intervals());
        assertEquals(shortest(tasks, 3), formula);
    }

    @Test
    void weeksMatchTheLongestRunWithoutTwoOfTheSameProject() {
        for (int labels = 1; labels <= 3; labels++) {
            eachMultiset(new int[labels], 0, 4, counts -> {
                int[] milestones = counts.clone();
                assertEquals(weeksLongest(milestones), Q1953.numberOfWeeks(milestones), Arrays.toString(counts));
            }, 0);
        }
    }

    @Test
    void theFourWeekLessonCasesHold() {
        assertEquals(6, Q1953.numberOfWeeks(new int[] {1, 2, 3}));
        assertEquals(7, Q1953.numberOfWeeks(new int[] {5, 2, 1}));
        assertEquals(15, Q1953.numberOfWeeks(new int[] {5, 5, 5}));
        assertEquals(1, Q1953.numberOfWeeks(new int[] {1}));
    }

    @Test
    void aSingleProjectWithManyMilestonesStopsAfterOneWeek() {
        assertEquals(1, Q1953.numberOfWeeks(new int[] {9}));
        assertEquals(0, Q1953.numberOfWeeks(new int[] {0, 0}));
    }

    private interface Sink {
        void accept(int[] counts);
    }

    private static void eachMultiset(int[] counts, int at, int max, Sink sink, int n) {
        if (at == counts.length) {
            sink.accept(counts.clone());
            return;
        }
        for (int value = 0; value <= max; value++) {
            counts[at] = value;
            eachMultiset(counts, at + 1, max, sink, n);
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

    private static int placements(String plan) {
        int placed = 0;
        for (int i = 0; i < plan.length(); i++) {
            if (plan.charAt(i) != '-') {
                placed++;
            }
        }
        return placed;
    }

    private static int[] countsOf(String plan) {
        int[] counts = new int[26];
        for (int i = 0; i < plan.length(); i++) {
            if (plan.charAt(i) != '-') {
                counts[plan.charAt(i) - 'A']++;
            }
        }
        return counts;
    }

    private static boolean gapRespected(String plan, int n) {
        for (int i = 0; i < plan.length(); i++) {
            if (plan.charAt(i) == '-') {
                continue;
            }
            for (int j = i + 1; j <= Math.min(i + n, plan.length() - 1); j++) {
                if (plan.charAt(j) == plan.charAt(i)) {
                    return false;
                }
            }
        }
        return true;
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

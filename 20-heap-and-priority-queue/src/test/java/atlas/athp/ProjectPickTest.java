package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The twentieth reading: sort by what a project needs, then take the largest profit. */
class ProjectPickTest {

    @Test
    void theLessonCasesReachTheirCapital() {
        assertEquals(4, ProjectPick.bySortAndHeap(2, 0, new int[] {1, 2, 3}, new int[] {0, 1, 1}).capital());
        assertEquals(6, ProjectPick.bySortAndHeap(3, 0, new int[] {1, 2, 3}, new int[] {0, 1, 2}).capital());
        assertEquals(0, ProjectPick.bySortAndHeap(1, 0, new int[] {1, 2, 3}, new int[] {1, 1, 2}).capital());
        assertEquals(6, ProjectPick.bySortAndHeap(2, 1, new int[] {1, 2, 3}, new int[] {1, 1, 2}).capital());
        assertEquals(5, ProjectPick.bySortAndHeap(1, 0, new int[] {5, 4, 3}, new int[] {0, 0, 0}).capital());
    }

    @Test
    void bothReadingsReachTheSameCapital() {
        Random random = new Random(2020);
        for (int trial = 0; trial < 300; trial++) {
            int n = 1 + random.nextInt(8);
            int[] profits = new int[n];
            int[] required = new int[n];
            for (int i = 0; i < n; i++) {
                profits[i] = 1 + random.nextInt(9);
                required[i] = random.nextInt(12);
            }
            int k = 1 + random.nextInt(4);
            int capital = random.nextInt(6);
            assertEquals(ProjectPick.byScan(k, capital, profits, required).capital(),
                    ProjectPick.bySortAndHeap(k, capital, profits, required).capital(),
                    "n=" + n + " k=" + k + " capital=" + capital);
        }
    }

    @Test
    void theHeapReadingMatchesTheBestChoiceOfProjects() {
        for (int trial = 0; trial < 100; trial++) {
            Random random = new Random(trial * 13 + 7);
            int n = 1 + random.nextInt(5);
            int[] profits = new int[n];
            int[] required = new int[n];
            for (int i = 0; i < n; i++) {
                profits[i] = 1 + random.nextInt(6);
                required[i] = random.nextInt(8);
            }
            int k = 1 + random.nextInt(3);
            int capital = random.nextInt(4);
            assertEquals(best(k, capital, profits, required), ProjectPick.bySortAndHeap(k, capital, profits, required).capital(),
                    "n=" + n + " k=" + k + " capital=" + capital);
        }
    }

    @Test
    void theCountersDescribeTheRounds() {
        ProjectPick.Run run = ProjectPick.bySortAndHeap(2, 0, new int[] {1, 2, 3}, new int[] {0, 1, 1});
        assertEquals(2, run.rounds());
        assertEquals(2, run.pops());
        assertEquals(3, run.pushes());
        ProjectPick.Run scan = ProjectPick.byScan(2, 0, new int[] {1, 2, 3}, new int[] {0, 1, 1});
        assertEquals(6, scan.scans());
    }

    @Test
    void noRoundsLeavesTheCapitalAlone() {
        assertEquals(5, ProjectPick.bySortAndHeap(0, 5, new int[] {1, 2}, new int[] {0, 0}).capital());
        assertEquals(5, ProjectPick.byScan(0, 5, new int[] {1, 2}, new int[] {0, 0}).capital());
    }

    @Test
    void anAffordableProjectThatIsNeverChosenStillEntersTheHeap() {
        ProjectPick.Run run = ProjectPick.bySortAndHeap(1, 0, new int[] {1, 2, 3}, new int[] {0, 0, 0});
        assertEquals(3, run.pushes());
        assertEquals(1, run.pops());
        assertEquals(3, run.capital());
    }

    @Test
    void aThousandProjectsAgreeBetweenTheReadings() {
        Random random = new Random(2020);
        int n = 1000;
        int[] profits = new int[n];
        int[] required = new int[n];
        for (int i = 0; i < n; i++) {
            profits[i] = 1 + random.nextInt(50);
            required[i] = random.nextInt(500);
        }
        ProjectPick.Run heap = ProjectPick.bySortAndHeap(200, 0, profits, required);
        assertEquals(200, heap.rounds());
        assertEquals(1000, heap.pushes());
        assertEquals(heap.capital(), ProjectPick.byScan(200, 0, profits, required).capital());
    }

    private static int best(int k, int capital, int[] profits, int[] required) {
        return search(k, capital, profits, required, new boolean[profits.length], new HashMap<>());
    }

    private static int search(int k, int capital, int[] profits, int[] required, boolean[] taken, Map<String, Integer> memo) {
        if (k == 0) {
            return capital;
        }
        String key = k + "|" + capital + "|" + java.util.Arrays.toString(taken);
        Integer seen = memo.get(key);
        if (seen != null) {
            return seen;
        }
        int best = capital;
        for (int i = 0; i < profits.length; i++) {
            if (taken[i] || required[i] > capital) {
                continue;
            }
            taken[i] = true;
            best = Math.max(best, search(k - 1, capital + profits[i], profits, required, taken, memo));
            taken[i] = false;
        }
        memo.put(key, best);
        return best;
    }
}

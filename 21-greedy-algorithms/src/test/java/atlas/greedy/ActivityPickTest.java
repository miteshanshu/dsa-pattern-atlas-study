package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class ActivityPickTest {

    private static final int[][] LESSON = {{1, 4}, {3, 5}, {0, 6}, {5, 7}, {3, 9}, {5, 9}, {6, 10},
            {8, 11}, {8, 12}, {2, 14}, {12, 16}};

    @Test
    void theLessonActivitiesTakeFour() {
        assertEquals(4, ActivityPick.byEnd(LESSON).value());
        assertEquals(11, ActivityPick.byEnd(LESSON).steps());
    }

    @Test
    void twoActivitiesInARowCanBothBeTaken() {
        assertEquals(2, ActivityPick.byEnd(new int[][] {{1, 2}, {2, 3}}).value());
    }

    @Test
    void anOverlappingPairTakesOne() {
        assertEquals(1, ActivityPick.byEnd(new int[][] {{1, 5}, {2, 6}}).value());
    }

    @Test
    void oneActivityIsTakenAndNoneIsNone() {
        assertEquals(1, ActivityPick.byEnd(new int[][] {{1, 2}}).value());
        assertEquals(0, ActivityPick.byEnd(new int[][] {}).value());
    }

    @Test
    void theGreedyCountMatchesTheTableWhenEveryWeightIsOne() {
        Random random = new Random(2102);
        for (int trial = 0; trial < 100; trial++) {
            int n = 1 + random.nextInt(9);
            int[][] activities = new int[n][2];
            int[] weights = new int[n];
            for (int i = 0; i < n; i++) {
                int start = random.nextInt(12);
                activities[i] = new int[] {start, start + 1 + random.nextInt(5)};
                weights[i] = 1;
            }
            assertEquals(ActivityPick.byEnd(activities).value(), ActivityPick.byTable(activities, weights).value(),
                    "n=" + n);
        }
    }

    @Test
    void theWeightedCaseBeatsTheGreedyCount() {
        int[][] activities = {{1, 3}, {2, 4}, {3, 5}};
        int[] weights = {1, 100, 1};
        assertEquals(2, ActivityPick.byEnd(activities).value());
        assertEquals(100, ActivityPick.byTable(activities, weights).value());
    }

    @Test
    void theGreedyCountMatchesTheBestCount() {
        Random random = new Random(646);
        for (int trial = 0; trial < 60; trial++) {
            int n = 1 + random.nextInt(7);
            int[][] activities = new int[n][2];
            for (int i = 0; i < n; i++) {
                int start = random.nextInt(10);
                activities[i] = new int[] {start, start + 1 + random.nextInt(4)};
            }
            assertEquals(bestCount(activities), ActivityPick.byEnd(activities).value(), "n=" + n);
        }
    }

    private static int bestCount(int[][] activities) {
        int best = 0;
        for (int mask = 0; mask < (1 << activities.length); mask++) {
            boolean ok = true;
            int count = 0;
            for (int i = 0; i < activities.length && ok; i++) {
                if ((mask & (1 << i)) == 0) {
                    continue;
                }
                count++;
                for (int j = i + 1; j < activities.length && ok; j++) {
                    if ((mask & (1 << j)) == 0) {
                        continue;
                    }
                    if (activities[i][0] < activities[j][1] && activities[j][0] < activities[i][1]) {
                        ok = false;
                    }
                }
            }
            if (ok) {
                best = Math.max(best, count);
            }
        }
        return best;
    }
}

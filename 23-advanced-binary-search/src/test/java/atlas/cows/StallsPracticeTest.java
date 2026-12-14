package atlas.cows;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.Random;
import org.junit.jupiter.api.Test;

class StallsPracticeTest {
    @Test
    void maxDistanceOnTheOfficialExamples() {
        assertEquals(3, Q1552.maxDistance(new int[] {1, 2, 3, 4, 7}, 3));
        assertEquals(999999999, Q1552.maxDistance(new int[] {5, 4, 3, 2, 1, 1000000000}, 2));
    }

    @Test
    void maxDistanceOnTheEdges() {
        assertEquals(1, Q1552.maxDistance(new int[] {1, 2}, 2));
        assertEquals(0, Q1552.maxDistance(new int[] {1, 1}, 2));
    }

    @Test
    void maxTastinessOnTheOfficialExamples() {
        assertEquals(8, Q2517.maxTastiness(new int[] {13, 5, 1, 8, 21, 2}, 3));
        assertEquals(2, Q2517.maxTastiness(new int[] {1, 3, 1}, 2));
        assertEquals(0, Q2517.maxTastiness(new int[] {7, 7, 7, 7}, 2));
    }

    @Test
    void maxTastinessOnTheEdges() {
        assertEquals(4, Q2517.maxTastiness(new int[] {1, 5}, 2));
        assertEquals(0, Q2517.maxTastiness(new int[] {1, 1, 1}, 2));
    }

    @Test
    void bothAnswersMatchAScanOverEveryGap() {
        Random random = new Random(2305);
        for (int trial = 0; trial < 200; trial++) {
            int n = 2 + random.nextInt(6);
            int[] stalls = new int[n];
            for (int i = 0; i < n; i++) {
                stalls[i] = random.nextInt(30);
            }
            int cows = 2 + random.nextInt(n - 1);
            int expected = 0;
            for (int gap = 0; gap <= 29; gap++) {
                if (Q1552.placed(sortedCopy(stalls), gap) >= cows) {
                    expected = gap;
                }
            }
            assertEquals(expected, Stalls.maximiseGap(stalls, cows));
            assertEquals(expected, Q1552.maxDistance(stalls, cows));
        }
    }

    private static int[] sortedCopy(int[] values) {
        int[] copy = values.clone();
        java.util.Arrays.sort(copy);
        return copy;
    }
}

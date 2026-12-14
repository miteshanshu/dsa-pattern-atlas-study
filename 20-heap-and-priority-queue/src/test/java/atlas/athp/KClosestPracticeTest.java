package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The two practice readings of the tenth row. */
class KClosestPracticeTest {

    @Test
    void oneLadderAndFiveBricksReachTheFourthBuilding() {
        assertEquals(4, Q1642.furthestBuilding(new int[] {4, 2, 7, 6, 9, 14, 12}, 5, 1));
    }

    @Test
    void twoLaddersAndTenBricksReachTheSeventh() {
        assertEquals(7, Q1642.furthestBuilding(new int[] {4, 12, 2, 7, 3, 18, 20, 3, 19}, 10, 2));
    }

    @Test
    void noLaddersMeansOnlyBricks() {
        assertEquals(3, Q1642.furthestBuilding(new int[] {14, 3, 19, 3}, 17, 0));
    }

    @Test
    void theFurthestBuildingMatchesEveryLadderPlacementOnRandomInput() {
        Random random = new Random(1642);
        for (int trial = 0; trial < 60; trial++) {
            int[] heights = new int[2 + random.nextInt(9)];
            for (int i = 0; i < heights.length; i++) {
                heights[i] = random.nextInt(20);
            }
            int bricks = random.nextInt(15);
            int ladders = random.nextInt(3);
            int expected = furthestByTryingEveryPlacement(heights, bricks, ladders);
            assertEquals(expected, Q1642.furthestBuilding(heights, bricks, ladders));
        }
    }

    private static int furthestByTryingEveryPlacement(int[] heights, int bricks, int ladders) {
        int climbs = heights.length - 1;
        int best = 0;
        for (int mask = 0; mask < (1 << climbs); mask++) {
            if (Integer.bitCount(mask) > ladders) {
                continue;
            }
            int budget = bricks;
            int reached = 0;
            for (int i = 0; i < climbs; i++) {
                int climb = heights[i + 1] - heights[i];
                if (climb > 0 && (mask & (1 << i)) == 0) {
                    if (budget < climb) {
                        break;
                    }
                    budget -= climb;
                }
                reached = i + 1;
            }
            best = Math.max(best, reached);
        }
        return best;
    }

    @Test
    void threeCoursesFitByTheirLastDay() {
        assertEquals(3, Q630.scheduleCourse(new int[][] {{100, 200}, {200, 1300}, {1000, 1250}, {2000, 3200}}));
    }

    @Test
    void aSingleCourseAndAnImpossiblePair() {
        assertEquals(1, Q630.scheduleCourse(new int[][] {{1, 2}}));
        assertEquals(0, Q630.scheduleCourse(new int[][] {{3, 2}, {4, 3}}));
    }

    @Test
    void theLongestCourseIsDroppedWhenTheTotalPassesTheLastDay() {
        Random random = new Random(630);
        for (int trial = 0; trial < 100; trial++) {
            int n = 1 + random.nextInt(8);
            int[][] courses = new int[n][2];
            for (int i = 0; i < n; i++) {
                courses[i][0] = 1 + random.nextInt(10);
                courses[i][1] = 1 + random.nextInt(30);
            }
            int[][] sorted = new int[n][2];
            for (int i = 0; i < n; i++) {
                sorted[i][0] = courses[i][0];
                sorted[i][1] = courses[i][1];
            }
            Arrays.sort(sorted, (x, y) -> Integer.compare(x[1], y[1]));
            PriorityQueue<Integer> chosen = new PriorityQueue<>((x, y) -> Integer.compare(y, x));
            int total = 0;
            for (int[] course : sorted) {
                total += course[0];
                chosen.add(course[0]);
                if (total > course[1]) {
                    total -= chosen.poll();
                }
            }
            assertEquals(chosen.size(), Q630.scheduleCourse(courses));
        }
    }
}

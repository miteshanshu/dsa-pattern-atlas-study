package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ArrowsTest {

    private static final int[][] LESSON = {{10, 16}, {2, 8}, {1, 6}, {7, 12}};

    @Test
    void theLessonBurstsInTwo() {
        assertEquals(2, Arrows.minArrows(LESSON));
        assertEquals(2, Arrows.minArrowsByChain(LESSON));
        assertEquals(2, Arrows.brute(LESSON));
    }

    @Test
    void balloonsThatTouchShareAnArrow() {
        int[][] touching = {{1, 2}, {2, 3}, {3, 4}};
        assertEquals(2, Arrows.minArrows(touching));
        assertEquals(2, Arrows.minArrowsByChain(touching));
        assertEquals(2, Arrows.brute(touching));
    }

    @Test
    void nestedBalloonsDoNotShareOne() {
        int[][] nested = {{1, 10}, {2, 3}, {4, 5}};
        assertEquals(2, Arrows.minArrows(nested));
        assertEquals(2, Arrows.brute(nested));
    }

    @Test
    void balloonsApartNeedOneEach() {
        int[][] apart = {{1, 2}, {3, 4}, {5, 6}};
        assertEquals(3, Arrows.minArrows(apart));
        assertEquals(3, Arrows.brute(apart));
    }

    @Test
    void oneBalloonNeedsOneArrow() {
        assertEquals(1, Arrows.minArrows(new int[][] {{7, 9}}));
    }

    @Test
    void threeCopiesShareOneArrow() {
        int[][] same = {{2, 5}, {2, 5}, {2, 5}};
        assertEquals(1, Arrows.minArrows(same));
        assertEquals(1, Arrows.minArrowsByChain(same));
    }

    @Test
    void theShotsBurstEveryBalloon() {
        List<Integer> shots = Arrows.shotPoints(LESSON);
        assertEquals(Arrows.minArrows(LESSON), shots.size());
        for (int[] balloon : LESSON) {
            boolean hit = false;
            for (int x : shots) {
                if (balloon[0] <= x && x <= balloon[1]) {
                    hit = true;
                }
            }
            assertTrue(hit, "balloon not hit");
        }
    }

    @Test
    void noBalloonsNeedNoArrows() {
        assertEquals(0, Arrows.minArrows(new int[0][]));
        assertEquals(0, Arrows.brute(new int[0][]));
        assertTrue(Arrows.shotPoints(new int[0][]).isEmpty());
    }

    @Test
    void singlePointBalloonsCountSeparately() {
        int[][] points = {{1, 1}, {2, 2}, {2, 2}, {3, 3}};
        assertEquals(3, Arrows.minArrows(points));
        assertEquals(3, Arrows.brute(points));
    }

    @Test
    void negativeCoordinatesAreAllowed() {
        int[][] points = {{-5, -3}, {-4, -1}, {0, 2}};
        assertEquals(2, Arrows.minArrows(points));
        assertEquals(2, Arrows.brute(points));
    }

    @Test
    void theInputIsNotReordered() {
        int[][] points = {{10, 16}, {2, 8}, {1, 6}, {7, 12}};
        int[][] before = {{10, 16}, {2, 8}, {1, 6}, {7, 12}};
        Arrows.minArrows(points);
        for (int i = 0; i < points.length; i++) {
            assertArrayEquals(before[i], points[i]);
        }
    }

    @Test
    void theTwoReadingsAgreeOnRandomSets() {
        Random random = new Random(2120);
        for (int trial = 0; trial < 200; trial++) {
            int[][] points = randomSet(random);
            int scan = Arrows.minArrows(points);
            assertEquals(scan, Arrows.minArrowsByChain(points));
            assertEquals(scan, Arrows.brute(points));
        }
    }

    @Test
    void everySmallSetOfBalloonsAgreesWithTheSearch() {
        int[][] all = intervals();
        for (int i = 0; i < all.length; i++) {
            assertEquals(Arrows.brute(new int[][] {all[i]}), Arrows.minArrows(new int[][] {all[i]}));
            for (int j = i; j < all.length; j++) {
                int[][] pair = {all[i], all[j]};
                assertEquals(Arrows.brute(pair), Arrows.minArrows(pair));
            }
        }
    }

    @Test
    void aLongChainOfOverlapsNeedsOneArrow() {
        int[][] points = new int[20][2];
        for (int i = 0; i < 20; i++) {
            points[i] = new int[] {i, i + 19};
        }
        assertEquals(1, Arrows.minArrows(points));
        assertEquals(1, Arrows.brute(points));
    }

    private static int[][] randomSet(Random random) {
        int count = 1 + random.nextInt(5);
        int[][] points = new int[count][2];
        for (int i = 0; i < count; i++) {
            int a = random.nextInt(9);
            points[i] = new int[] {a, a + random.nextInt(4)};
        }
        return points;
    }

    private static int[][] intervals() {
        int[][] out = new int[15][];
        int at = 0;
        for (int a = 0; a <= 4; a++) {
            for (int b = a; b <= 4; b++) {
                out[at++] = new int[] {a, b};
            }
        }
        return out;
    }
}

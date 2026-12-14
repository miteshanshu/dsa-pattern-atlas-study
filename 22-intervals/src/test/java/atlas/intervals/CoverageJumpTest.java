package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** Checks the row's own class against hand cases and against searches that try everything. */
class CoverageJumpTest {

    @Test
    void minJumpsCountsTheRounds() {
        assertEquals(2, CoverageJump.minJumps(new int[] {2, 3, 1, 1, 4}));
        assertEquals(2, CoverageJump.minJumps(new int[] {2, 3, 0, 1, 4}));
        assertEquals(0, CoverageJump.minJumps(new int[] {0}));
        assertEquals(-1, CoverageJump.minJumps(new int[] {1, 0, 0}));
        assertEquals(-1, CoverageJump.minJumps(new int[] {3, 2, 1, 0, 4}));
        assertEquals(1, CoverageJump.minJumps(new int[] {1, 0}));
    }

    @Test
    void levelEndsAgreeWithTheCount() {
        assertArrayEqualsInts(new int[] {0, 2, 4}, CoverageJump.levelEnds(new int[] {2, 3, 1, 1, 4}));
        assertArrayEqualsInts(new int[] {0, 3}, CoverageJump.levelEnds(new int[] {3, 2, 1, 0, 4}));
        assertArrayEqualsInts(new int[] {0, 1}, CoverageJump.levelEnds(new int[] {1, 0, 0}));
        assertArrayEqualsInts(new int[] {0}, CoverageJump.levelEnds(new int[] {0}));
        Random random = new Random(2217L);
        for (int trial = 0; trial < 200; trial++) {
            int[] jumps = randomJumps(random);
            int[] ends = CoverageJump.levelEnds(jumps);
            int rounds = ends.length - 1;
            int count = CoverageJump.minJumps(jumps);
            if (count == -1) {
                assertTrue(ends[ends.length - 1] < jumps.length - 1, Arrays.toString(jumps) + " " + Arrays.toString(ends));
            } else {
                assertEquals(count, rounds, Arrays.toString(jumps));
                assertEquals(jumps.length - 1, ends[ends.length - 1], Arrays.toString(jumps));
            }
        }
    }

    @Test
    void furthestReachAnswersOnlyReachability() {
        assertEquals(4, CoverageJump.furthestReach(new int[] {2, 3, 1, 1, 4}));
        assertEquals(3, CoverageJump.furthestReach(new int[] {3, 2, 1, 0, 4}));
        assertEquals(0, CoverageJump.furthestReach(new int[] {0}));
        assertEquals(1, CoverageJump.furthestReach(new int[] {1, 0, 0}));
        Random random = new Random(2218L);
        for (int trial = 0; trial < 200; trial++) {
            int[] jumps = randomJumps(random);
            boolean reachable = CoverageJump.minJumps(jumps) != -1;
            assertEquals(reachable, CoverageJump.furthestReach(jumps) >= jumps.length - 1, Arrays.toString(jumps));
        }
    }

    @Test
    void minClipsCoversTheTarget() {
        int[][] lesson = {{0, 2}, {4, 6}, {8, 10}, {1, 9}, {1, 5}, {5, 9}};
        assertEquals(3, CoverageJump.minClips(lesson, 10));
        assertEquals(-1, CoverageJump.minClips(new int[][] {{0, 1}, {1, 2}}, 5));
        assertEquals(2, CoverageJump.minClips(new int[][] {{0, 5}, {5, 10}}, 10));
        assertEquals(1, CoverageJump.minClips(new int[][] {{0, 10}}, 10));
        assertEquals(-1, CoverageJump.minClips(new int[][] {}, 4));
        assertEquals(0, CoverageJump.minClips(lesson, 0));
    }

    @Test
    void minClipsAgreesWithEverySubset() {
        Random random = new Random(2219L);
        for (int trial = 0; trial < 150; trial++) {
            int count = 1 + random.nextInt(6);
            int[][] ranges = new int[count][];
            for (int i = 0; i < count; i++) {
                int start = random.nextInt(6);
                int end = start + 1 + random.nextInt(4);
                ranges[i] = new int[] {start, end};
            }
            int target = 1 + random.nextInt(6);
            assertEquals(bySubsets(ranges, target), CoverageJump.minClips(ranges, target), Arrays.deepToString(ranges) + " " + target);
        }
    }

    @Test
    void coveredLengthAddsTheUnion() {
        assertEquals(6, CoverageJump.coveredLength(new int[][] {{1, 4}, {2, 6}, {8, 9}}));
        assertEquals(2, CoverageJump.coveredLength(new int[][] {{1, 2}, {4, 5}}));
        assertEquals(0, CoverageJump.coveredLength(new int[][] {}));
        assertEquals(5, CoverageJump.coveredLength(new int[][] {{0, 5}, {1, 2}}));
        Random random = new Random(2220L);
        for (int trial = 0; trial < 150; trial++) {
            int count = random.nextInt(5);
            int[][] ranges = new int[count][];
            for (int i = 0; i < count; i++) {
                int start = random.nextInt(10);
                int end = start + random.nextInt(5);
                ranges[i] = new int[] {start, end};
            }
            assertEquals(byCells(ranges), CoverageJump.coveredLength(ranges), Arrays.deepToString(ranges));
        }
    }

    private static void assertArrayEqualsInts(int[] expected, int[] actual) {
        assertEquals(Arrays.toString(expected), Arrays.toString(actual));
    }

    private static int[] randomJumps(Random random) {
        int length = 1 + random.nextInt(7);
        int[] jumps = new int[length];
        for (int i = 0; i < length; i++) {
            jumps[i] = random.nextInt(4);
        }
        return jumps;
    }

    /** Breadth-first search over the indexes, so the count does not repeat the walk's reasoning. */
    private static int bySubsets(int[][] ranges, int target) {
        int best = Integer.MAX_VALUE;
        for (int mask = 0; mask < (1 << ranges.length); mask++) {
            boolean[] covered = new boolean[target];
            int used = 0;
            for (int i = 0; i < ranges.length; i++) {
                if ((mask & (1 << i)) == 0) {
                    continue;
                }
                used++;
                for (int x = Math.max(0, ranges[i][0]); x < Math.min(target, ranges[i][1]); x++) {
                    covered[x] = true;
                }
            }
            boolean all = true;
            for (boolean cell : covered) {
                if (!cell) {
                    all = false;
                    break;
                }
            }
            if (all) {
                best = Math.min(best, used);
            }
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }

    private static int byCells(int[][] ranges) {
        int limit = 0;
        for (int[] range : ranges) {
            limit = Math.max(limit, range[1]);
        }
        boolean[] cells = new boolean[Math.max(limit, 0)];
        for (int[] range : ranges) {
            for (int x = Math.max(0, range[0]); x < range[1]; x++) {
                cells[x] = true;
            }
        }
        int total = 0;
        for (boolean cell : cells) {
            if (cell) {
                total++;
            }
        }
        return total;
    }
}

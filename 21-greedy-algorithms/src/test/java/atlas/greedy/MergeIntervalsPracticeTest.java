package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class MergeIntervalsPracticeTest {

    @Test
    void mergeOfficialFirst() {
        int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        assertArrayEquals(new int[][] {{1, 6}, {8, 10}, {15, 18}}, Q56.merge(intervals));
    }

    @Test
    void mergeOfficialSecond() {
        int[][] intervals = {{1, 4}, {4, 5}};
        assertArrayEquals(new int[][] {{1, 5}}, Q56.merge(intervals));
    }

    @Test
    void mergeSingle() {
        assertArrayEquals(new int[][] {{1, 4}}, Q56.merge(new int[][] {{1, 4}}));
    }

    @Test
    void mergeAgreesWithTheSearch() {
        Random random = new Random(2118);
        for (int trial = 0; trial < 200; trial++) {
            int size = random.nextInt(6) + 1;
            int[][] intervals = new int[size][2];
            for (int i = 0; i < size; i++) {
                int start = random.nextInt(12);
                intervals[i][0] = start;
                intervals[i][1] = start + random.nextInt(4) + 1;
            }
            assertArrayEquals(Q56.brute(intervals), Q56.merge(intervals));
        }
    }

    @Test
    void insertOfficialFirst() {
        int[][] intervals = {{1, 3}, {6, 9}};
        assertArrayEquals(new int[][] {{1, 5}, {6, 9}}, Q57.insert(intervals, new int[] {2, 5}));
    }

    @Test
    void insertOfficialSecond() {
        int[][] intervals = {{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}};
        assertArrayEquals(new int[][] {{1, 2}, {3, 10}, {12, 16}}, Q57.insert(intervals, new int[] {4, 8}));
    }

    @Test
    void insertIntoAnEmptyList() {
        assertArrayEquals(new int[][] {{5, 7}}, Q57.insert(new int[0][], new int[] {5, 7}));
    }

    @Test
    void insertSwallowingEverything() {
        int[][] intervals = {{2, 3}, {4, 5}};
        assertArrayEquals(new int[][] {{1, 6}}, Q57.insert(intervals, new int[] {1, 6}));
    }

    @Test
    void insertAtTheFront() {
        int[][] intervals = {{4, 6}};
        assertArrayEquals(new int[][] {{1, 2}, {4, 6}}, Q57.insert(intervals, new int[] {1, 2}));
    }

    @Test
    void insertAtTheBack() {
        int[][] intervals = {{1, 2}};
        assertArrayEquals(new int[][] {{1, 2}, {8, 9}}, Q57.insert(intervals, new int[] {8, 9}));
    }

    @Test
    void insertAgreesWithTheMergeReading() {
        Random random = new Random(2119);
        for (int trial = 0; trial < 200; trial++) {
            int size = random.nextInt(5);
            int[][] intervals = new int[size][2];
            int cursor = 0;
            for (int i = 0; i < size; i++) {
                cursor += random.nextInt(3) + 2;
                intervals[i][0] = cursor;
                intervals[i][1] = cursor + random.nextInt(2);
                cursor = intervals[i][1] + 1;
            }
            int start = random.nextInt(14);
            int[] added = {start, start + random.nextInt(4) + 1};
            assertArrayEquals(Q57.insertByMerge(intervals, added), Q57.insert(intervals, added));
        }
    }
}

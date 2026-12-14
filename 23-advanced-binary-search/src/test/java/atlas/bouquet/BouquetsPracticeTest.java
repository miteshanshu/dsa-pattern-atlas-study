package atlas.bouquet;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BouquetsPracticeTest {

    @Test
    void q1482FirstOfficialExample() {
        assertEquals(3, Q1482.minDays(new int[] {1, 10, 3, 10, 2}, 3, 1));
    }

    @Test
    void q1482SecondOfficialExample() {
        assertEquals(-1, Q1482.minDays(new int[] {1, 10, 3, 10, 2}, 3, 2));
    }

    @Test
    void q1482ThirdOfficialExample() {
        assertEquals(12, Q1482.minDays(new int[] {7, 7, 7, 7, 12, 7, 7}, 2, 3));
    }

    @Test
    void q1631FirstOfficialExample() {
        assertEquals(2, Q1631.minimumEffortPath(new int[][] {{1, 2, 2}, {3, 8, 2}, {5, 3, 5}}));
    }

    @Test
    void q1631SecondOfficialExample() {
        assertEquals(1, Q1631.minimumEffortPath(new int[][] {{1, 2, 3}, {3, 8, 4}, {5, 3, 5}}));
    }

    @Test
    void q1631ThirdOfficialExample() {
        assertEquals(0, Q1631.minimumEffortPath(new int[][] {
            {1, 2, 1, 1, 1}, {1, 2, 1, 2, 1}, {1, 2, 1, 2, 1}, {1, 2, 1, 2, 1}, {1, 1, 1, 2, 1}}));
    }
}

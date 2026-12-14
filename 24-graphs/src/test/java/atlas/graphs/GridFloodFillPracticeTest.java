package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class GridFloodFillPracticeTest {
    @Test
    void islandsCountsOneForTheOfficialFirstGrid() {
        assertEquals(1, Q200.numIslands(new char[][] {
            {'1', '1', '1', '1', '0'},
            {'1', '1', '0', '1', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '0', '0', '0'}}));
    }

    @Test
    void islandsCountsThreeForTheOfficialSecondGrid() {
        assertEquals(3, Q200.numIslands(new char[][] {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}}));
    }

    @Test
    void islandsCountsALoneCellAndNoneForWater() {
        assertEquals(1, Q200.numIslands(new char[][] {{'1'}}));
        assertEquals(0, Q200.numIslands(new char[][] {{'0'}}));
    }

    @Test
    void islandsRefusesAMissingEmptyRaggedOrNonBinaryGrid() {
        assertThrows(IllegalArgumentException.class, () -> Q200.numIslands(null));
        assertThrows(IllegalArgumentException.class, () -> Q200.numIslands(new char[][] {}));
        assertThrows(IllegalArgumentException.class,
                () -> Q200.numIslands(new char[][] {{'1', '0'}, {'1'}}));
        assertThrows(IllegalArgumentException.class,
                () -> Q200.numIslands(new char[][] {{'1', 'x'}}));
    }

    @Test
    void areaAnswersSixForTheOfficialFirstGrid() {
        assertEquals(6, Q695.maxAreaOfIsland(new int[][] {
            {0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0},
            {0, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 1, 0, 0},
            {0, 1, 0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0}}));
    }

    @Test
    void areaAnswersZeroForTheOfficialSecondGrid() {
        assertEquals(0, Q695.maxAreaOfIsland(new int[][] {{0, 0, 0, 0, 0, 0, 0, 0}}));
    }

    @Test
    void areaJoinsOnlyCellsThatShareASideSoACornerIsOneCell() {
        assertEquals(1, Q695.maxAreaOfIsland(new int[][] {{1, 0}, {0, 1}}));
        assertEquals(2, Q695.maxAreaOfIsland(new int[][] {{1, 1}, {0, 0}}));
    }

    @Test
    void areaRefusesAMissingEmptyRaggedOrNonBinaryGrid() {
        assertThrows(IllegalArgumentException.class, () -> Q695.maxAreaOfIsland(null));
        assertThrows(IllegalArgumentException.class, () -> Q695.maxAreaOfIsland(new int[][] {}));
        assertThrows(IllegalArgumentException.class,
                () -> Q695.maxAreaOfIsland(new int[][] {{1, 0}, {1}}));
        assertThrows(IllegalArgumentException.class,
                () -> Q695.maxAreaOfIsland(new int[][] {{1, 2}}));
    }
}

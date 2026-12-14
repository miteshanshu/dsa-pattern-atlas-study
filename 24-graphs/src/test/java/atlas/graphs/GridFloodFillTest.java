package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class GridFloodFillTest {
    private static char[][] lesson() {
        return new char[][] {
            {'1', '1', '0', '0'},
            {'1', '1', '0', '1'},
            {'0', '0', '1', '0'},
            {'0', '0', '0', '0'}};
    }

    @Test
    void theScanCountsOneRegionPerLandCellItStartsFrom() {
        assertEquals(3, GridFloodFill.count(lesson()));
    }

    @Test
    void theSizesAreListedInTheOrderTheScanFindsThem() {
        assertEquals(List.of(4, 1, 1), GridFloodFill.sizes(lesson()));
        assertEquals(4, GridFloodFill.largest(lesson()));
    }

    @Test
    void theQueueAndTheRecursionAgreeOnTheSameGrid() {
        assertEquals(GridFloodFill.count(lesson()), GridFloodFill.countRecursive(lesson()));
        assertEquals(1, GridFloodFill.countRecursive(new char[][] {
            {'1', '1', '1'},
            {'1', '1', '1'}}));
    }

    @Test
    void theCountLeavesTheCallersGridUntouched() {
        char[][] grid = lesson();
        GridFloodFill.count(grid);
        assertEquals('1', grid[0][0]);
        assertEquals(3, GridFloodFill.countInPlace(grid));
        assertEquals('0', grid[0][0]);
        assertEquals(0, GridFloodFill.count(grid));
    }

    @Test
    void aGridWithNoLandHasNoRegionAndALargestOfZero() {
        assertEquals(0, GridFloodFill.count(new char[][] {{'0', '0'}, {'0', '0'}}));
        assertEquals(0, GridFloodFill.largest(new char[][] {{'0', '0'}, {'0', '0'}}));
    }

    @Test
    void oneFullRowIsOneRegionOfItsWidth() {
        assertEquals(List.of(3), GridFloodFill.sizes(new char[][] {{'1', '1', '1'}}));
    }

    @Test
    void landThatTouchesOnlyAtACornerIsTwoRegions() {
        assertEquals(2, GridFloodFill.count(new char[][] {
            {'1', '0'},
            {'0', '1'}}));
    }

    @Test
    void aMissingEmptyRaggedOrNonBinaryGridIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> GridFloodFill.count(null));
        assertThrows(IllegalArgumentException.class, () -> GridFloodFill.count(new char[][] {}));
        assertThrows(IllegalArgumentException.class, () -> GridFloodFill.count(new char[][] {{}}));
        assertThrows(IllegalArgumentException.class,
                () -> GridFloodFill.count(new char[][] {{'1', '0'}, {'1'}}));
        assertThrows(IllegalArgumentException.class,
                () -> GridFloodFill.count(new char[][] {{'1', '2'}}));
    }
}

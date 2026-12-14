package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class FloodFillTest {
    private static char[][] lesson() {
        return new char[][] {
            {'X', 'X', 'X', 'X', 'X'},
            {'X', 'O', 'O', 'X', 'X'},
            {'X', 'X', 'O', 'X', 'X'},
            {'X', 'X', 'X', 'O', 'O'},
            {'X', 'X', 'X', 'X', 'X'}};
    }

    @Test
    void aFillRecoloursTheWholeRegionAndAnswersItsSize() {
        char[][] grid = lesson();
        assertEquals(3, FloodFill.fill(grid, 1, 1, 'X'));
        assertEquals('X', grid[2][2]);
        assertEquals('O', grid[3][3]);
    }

    @Test
    void aFillStopsAtTheColourBoundary() {
        char[][] grid = lesson();
        FloodFill.fill(grid, 3, 3, '#');
        assertEquals('#', grid[3][4]);
        assertEquals('O', grid[1][1]);
    }

    @Test
    void aFillToTheSameColourChangesNothing() {
        char[][] grid = lesson();
        assertEquals(0, FloodFill.fill(grid, 1, 1, 'O'));
        assertEquals('O', grid[1][1]);
        assertEquals(0, FloodFill.fillRecursive(grid, 3, 3, 'O'));
    }

    @Test
    void theRecursionAnswersTheSameCountAsTheQueue() {
        char[][] first = lesson();
        char[][] second = lesson();
        assertEquals(FloodFill.fill(first, 1, 1, 'X'), FloodFill.fillRecursive(second, 1, 1, 'X'));
        assertEquals(0, FloodFill.fillRecursive(second, 1, 1, 'X'));
    }

    @Test
    void aStartOutsideTheGridIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> FloodFill.fill(lesson(), -1, 0, 'X'));
        assertThrows(IllegalArgumentException.class, () -> FloodFill.fill(lesson(), 0, 5, 'X'));
    }

    @Test
    void aMissingEmptyOrRaggedGridIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> FloodFill.fill(null, 0, 0, 'X'));
        assertThrows(IllegalArgumentException.class,
                () -> FloodFill.fill(new char[][] {}, 0, 0, 'X'));
        assertThrows(IllegalArgumentException.class,
                () -> FloodFill.fill(new char[][] {{'O', 'O'}, {'O'}}, 0, 0, 'X'));
    }

    @Test
    void theBorderWalkMarksWhatTheEdgeReachesAndLeavesTheEnclosedAlone() {
        char[][] grid = lesson();
        assertEquals(2, FloodFill.markReachableFromBorder(grid, 'O', '#'));
        assertEquals('#', grid[3][4]);
        assertEquals('O', grid[1][1]);
        assertEquals('O', grid[2][2]);
    }

    @Test
    void aGridThatIsAllOpenIsMarkedWholeInBothShapes() {
        char[][] letters = new char[][] {{'O', 'O'}, {'O', 'O'}};
        assertEquals(4, FloodFill.markReachableFromBorder(letters, 'O', '#'));
        int[][] numbers = new int[][] {{1, 1, 1}, {1, 1, 1}, {1, 1, 1}};
        assertEquals(9, FloodFill.markReachableFromBorder(numbers, 1, 2));
    }
}

package atlas.maze;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class MazeTest {
    static int[][] lessonMaze() {
        return new int[][] {
            {0, 0, 0, 0},
            {0, 0, 1, 0},
            {0, 0, 0, 0}
        };
    }

    @Test
    void theLessonMazeHasSevenPaths() {
        RatInMaze.Result all = RatInMaze.allPaths(lessonMaze());
        assertEquals(7, all.paths().size());
        assertEquals(MazeOracle.sortedText(MazeOracle.paths(lessonMaze())), MazeOracle.sortedText(all.paths()));
        assertEquals(7, RatInMaze.countPaths(lessonMaze()));
    }

    @Test
    void theSearchShapeIsReported() {
        RatInMaze.Result all = RatInMaze.allPaths(lessonMaze());
        assertEquals(38, all.calls());
        assertEquals(10, all.depth());
        assertEquals(37L, all.work());
    }

    @Test
    void everyPathWalksTheMazeLegally() {
        for (String path : RatInMaze.allPaths(lessonMaze()).paths()) {
            assertTrue(RatInMaze.isValidPath(lessonMaze(), path), path);
        }
        assertFalse(RatInMaze.isValidPath(lessonMaze(), "DDDD"));
        assertFalse(RatInMaze.isValidPath(lessonMaze(), "X"));
        assertFalse(RatInMaze.isValidPath(lessonMaze(), "RRRR"));
    }

    @Test
    void theShortestPathIsTheShortestOfThemAll() {
        String shortest = RatInMaze.shortest(lessonMaze());
        assertEquals("DDRRR", shortest);
        assertTrue(RatInMaze.isValidPath(lessonMaze(), shortest));
        int fewest = Integer.MAX_VALUE;
        for (String path : RatInMaze.allPaths(lessonMaze()).paths()) {
            fewest = Math.min(fewest, path.length());
        }
        assertEquals(fewest, shortest.length());
    }

    @Test
    void aMazeWithNoPathAnswersNothing() {
        int[][] walled = {
            {0, 0, 1, 0},
            {0, 0, 1, 0},
            {0, 0, 1, 0}
        };
        assertEquals(0, RatInMaze.allPaths(walled).paths().size());
        assertEquals(0, RatInMaze.countPaths(walled));
        assertNull(RatInMaze.shortest(walled));
    }

    @Test
    void aSingleCellMazeHasOneEmptyPath() {
        int[][] one = {{0}};
        assertEquals(List.of(""), RatInMaze.allPaths(one).paths());
        assertEquals("", RatInMaze.shortest(one));
        assertTrue(RatInMaze.isValidPath(one, ""));
        assertEquals(1, RatInMaze.countPaths(one));
    }

    @Test
    void theDrawingAndTheLimits() {
        assertEquals(List.of("....", "..#.", "...."), RatInMaze.draw(lessonMaze()));
        assertThrows(IllegalArgumentException.class, () -> RatInMaze.allPaths(null));
        assertThrows(IllegalArgumentException.class, () -> RatInMaze.allPaths(new int[0][0]));
        assertThrows(IllegalArgumentException.class, () -> RatInMaze.allPaths(new int[][] {{0, 0}, {0}}));
        assertThrows(IllegalArgumentException.class, () -> RatInMaze.allPaths(new int[][] {{0, 2}}));
        assertThrows(IllegalArgumentException.class, () -> RatInMaze.allPaths(new int[][] {{1, 0}}));
        assertNotNull(RatInMaze.allPaths(new int[][] {{0, 0}}).paths());
    }
}

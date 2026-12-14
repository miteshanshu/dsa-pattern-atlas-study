package atlas.wordgrid;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class WordSearchTest {
    private static char[][] board() {
        return new char[][] {
            {'A', 'B', 'C', 'E'},
            {'S', 'F', 'C', 'S'},
            {'A', 'D', 'E', 'E'}
        };
    }

    @Test
    void lessonWordsAndCounters() {
        WordSearch.Result abcced = WordSearch.walk(board(), "ABCCED");
        assertTrue(abcced.found());
        assertEquals(1, abcced.paths());
        assertEquals(7, abcced.calls());
        assertEquals(6, abcced.depth());
        assertEquals(5, abcced.work());
        WordSearch.Result see = WordSearch.walk(board(), "SEE");
        assertTrue(see.found());
        assertEquals(1, see.paths());
        assertEquals(5, see.calls());
        assertEquals(3, see.depth());
        WordSearch.Result abcb = WordSearch.walk(board(), "ABCB");
        assertFalse(abcb.found());
        assertEquals(0, abcb.paths());
        assertEquals(4, abcb.calls());
        assertTrue(WordSearch.exists(board(), "ABCCED"));
        assertFalse(WordSearch.exists(board(), "ABCB"));
        assertEquals(1, WordSearch.countMatches(board(), "SEE"));
    }

    @Test
    void boardIsUnchangedAndDrawn() {
        char[][] grid = board();
        WordSearch.walk(grid, "ABCCED");
        assertEquals(List.of("ABCE", "SFCS", "ADEE"), WordSearch.draw(grid));
        assertEquals('A', grid[0][0]);
    }

    @Test
    void walkAgreesWithTheMaskOracle() {
        Random random = new Random(4080);
        for (int round = 0; round < 200; round++) {
            int rows = 1 + random.nextInt(3);
            int columns = 1 + random.nextInt(3);
            char[][] grid = new char[rows][columns];
            for (int row = 0; row < rows; row++) {
                for (int column = 0; column < columns; column++) {
                    grid[row][column] = (char) ('A' + random.nextInt(2));
                }
            }
            int length = 1 + random.nextInt(4);
            StringBuilder word = new StringBuilder();
            for (int i = 0; i < length; i++) {
                word.append((char) ('A' + random.nextInt(2)));
            }
            String target = word.toString();
            assertEquals(WordSearchOracle.countMatches(grid, target), WordSearch.countMatches(grid, target),
                    WordSearch.draw(grid) + " " + target);
        }
    }

    @Test
    void pathsAgreeWithTheOracleOrder() {
        assertEquals(WordSearchOracle.paths(board(), "SEE").size(), WordSearch.countMatches(board(), "SEE"));
        assertEquals(WordSearchOracle.paths(board(), "ABCCED").size(), WordSearch.countMatches(board(), "ABCCED"));
    }

    @Test
    void limits() {
        assertThrows(IllegalArgumentException.class, () -> WordSearch.walk(null, "A"));
        assertThrows(IllegalArgumentException.class, () -> WordSearch.walk(new char[0][], "A"));
        assertThrows(IllegalArgumentException.class, () -> WordSearch.walk(new char[][] {{'A'}}, ""));
        assertThrows(IllegalArgumentException.class, () -> WordSearch.walk(new char[][] {{'A'}, {'A', 'B'}}, "A"));
        assertThrows(IllegalArgumentException.class, () -> WordSearchOracle.countMatches(new char[5][5], "A"));
    }
}

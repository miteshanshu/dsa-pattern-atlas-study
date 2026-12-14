package atlas.knight;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class KnightPracticeTest {
    @Test
    void rookOfficialCases() {
        assertEquals(3, RookCaptures.numRookCaptures(board(
                "........", "...p....", "...R...p", "........", "........", "...p....", "........", "........")));
        assertEquals(0, RookCaptures.numRookCaptures(board(
                "........", ".ppppp..", ".ppBpp..", ".pBRBp..", ".ppBpp..", ".ppppp..", "........", "........")));
        assertEquals(3, RookCaptures.numRookCaptures(board(
                "........", "...p....", "...p....", "pp.R.pB.", "........", "...B....", "...p....", "........")));
    }

    @Test
    void theRookStopsAtTheFirstPiece() {
        assertEquals(0, RookCaptures.numRookCaptures(board(
                "........", "...p....", "........", "...B....", "...R....", "........", "........", "........")));
        assertEquals(1, RookCaptures.numRookCaptures(board(
                "........", "...p....", "........", "........", "...R....", "........", "........", "........")));
        assertEquals(4, RookCaptures.numRookCaptures(board(
                "........", "........", "...p....", "..pR.p..", "........", "...p....", "........", "........")));
    }

    @Test
    void tourCheckOfficialCases() {
        assertTrue(KnightTourCheck.checkValidGrid(new int[][] {
                {0, 11, 16, 5, 20}, {17, 4, 19, 10, 15}, {12, 1, 8, 21, 6}, {3, 18, 23, 14, 9}, {24, 13, 2, 7, 22}}));
        assertFalse(KnightTourCheck.checkValidGrid(new int[][] {{0, 3, 6}, {5, 8, 1}, {2, 7, 4}}));
    }

    @Test
    void tourCheckAgreesWithTheTourWalk() {
        Random random = new Random(4091);
        for (int round = 0; round < 40; round++) {
            int size = 5 + random.nextInt(3);
            int[] order = KnightTour.tour(size, 0, 0);
            if (order == null) {
                continue;
            }
            int[][] grid = new int[size][size];
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    grid[r][c] = order[r * size + c] - 1;
                }
            }
            assertTrue(KnightTourCheck.checkValidGrid(grid), "size " + size);
            int a = random.nextInt(size);
            int b = random.nextInt(size);
            int x = random.nextInt(size);
            int y = random.nextInt(size);
            int swap = grid[a][b];
            grid[a][b] = grid[x][y];
            grid[x][y] = swap;
            if (a != x || b != y) {
                assertFalse(KnightTourCheck.checkValidGrid(grid), "swapped " + size);
            }
        }
    }

    @Test
    void combinationsOfficialCases() {
        assertEquals(15, MoveCombinations.countCombinations(new String[] {"rook"}, new int[][] {{1, 1}}));
        assertEquals(22, MoveCombinations.countCombinations(new String[] {"queen"}, new int[][] {{1, 1}}));
        assertEquals(12, MoveCombinations.countCombinations(new String[] {"bishop"}, new int[][] {{4, 3}}));
        assertEquals(223, MoveCombinations.countCombinations(new String[] {"rook", "rook"}, new int[][] {{1, 1}, {8, 8}}));
    }

    @Test
    void combinationsAgreesWithTheSlowCount() {
        Random random = new Random(4092);
        for (int round = 0; round < 12; round++) {
            int pieces = 2;
            String[] kinds = new String[pieces];
            int[][] places = new int[pieces][];
            for (int i = 0; i < pieces; i++) {
                kinds[i] = new String[] {"rook", "bishop", "queen"}[random.nextInt(3)];
                places[i] = new int[] {1 + random.nextInt(8), 1 + random.nextInt(8)};
            }
            if (places[0][0] == places[1][0] && places[0][1] == places[1][1]) {
                continue;
            }
            assertEquals(slowCount(kinds, places), MoveCombinations.countCombinations(kinds, places), kinds[0] + kinds[1]);
        }
    }

    private static int slowCount(String[] kinds, int[][] places) {
        int total = 0;
        int[][] first = trajectories(kinds[0], places[0]);
        int[][] second = trajectories(kinds[1], places[1]);
        for (int[] a : first) {
            for (int[] b : second) {
                if (!overlaps(places[0], a, places[1], b)) {
                    total++;
                }
            }
        }
        return total;
    }

    private static boolean overlaps(int[] startA, int[] moveA, int[] startB, int[] moveB) {
        int longest = Math.max(moveA[2], moveB[2]);
        for (int second = 0; second <= longest; second++) {
            int travelledA = Math.min(second, moveA[2]);
            int travelledB = Math.min(second, moveB[2]);
            if (startA[0] + moveA[0] * travelledA == startB[0] + moveB[0] * travelledB
                    && startA[1] + moveA[1] * travelledA == startB[1] + moveB[1] * travelledB) {
                return true;
            }
        }
        return false;
    }

    private static int[][] trajectories(String kind, int[] start) {
        int[][] directions;
        if (kind.equals("rook")) {
            directions = new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        } else if (kind.equals("bishop")) {
            directions = new int[][] {{1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
        } else {
            directions = new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
        }
        int[][] out = new int[64][];
        int size = 0;
        out[size++] = new int[] {0, 0, 0};
        for (int[] direction : directions) {
            int row = start[0];
            int col = start[1];
            int steps = 0;
            while (true) {
                row += direction[0];
                col += direction[1];
                if (row < 1 || row > 8 || col < 1 || col > 8) {
                    break;
                }
                steps++;
                out[size++] = new int[] {direction[0], direction[1], steps};
            }
        }
        int[][] trimmed = new int[size][];
        System.arraycopy(out, 0, trimmed, 0, size);
        return trimmed;
    }

    private static char[][] board(String... rows) {
        char[][] board = new char[8][];
        for (int r = 0; r < 8; r++) {
            board[r] = rows[r].toCharArray();
        }
        return board;
    }
}

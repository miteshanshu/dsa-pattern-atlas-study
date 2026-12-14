package atlas.rotatelist;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RotatePracticeTest {
    @Test
    @DisplayName("2946 example one is not similar after four shifts")
    void similarOne() {
        assertFalse(new Similarity2946().areSimilar(new int[][] {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}, 4));
    }

    @Test
    @DisplayName("2946 example two is similar after two shifts")
    void similarTwo() {
        assertTrue(new Similarity2946().areSimilar(new int[][] {{1, 2, 1, 2}, {5, 5, 5, 5}, {6, 3, 6, 3}}, 2));
    }

    @Test
    @DisplayName("2946 example three is similar because every row holds one value")
    void similarThree() {
        assertTrue(new Similarity2946().areSimilar(new int[][] {{2, 2}, {2, 2}}, 3));
    }

    @Test
    @DisplayName("2946 with a shift that is a multiple of the row length is always similar")
    void similarWholeTurns() {
        int[][] mat = {{1, 2, 3, 4}, {5, 6, 7, 8}};
        assertTrue(new Similarity2946().areSimilar(mat, 8));
        assertTrue(new Similarity2946().areSimilar(mat, 0));
    }

    @Test
    @DisplayName("2946 agrees with a rebuild of the shifted matrix on two hundred random shapes")
    void similarAgreement() {
        Random random = new Random(2946);
        for (int round = 0; round < 200; round++) {
            int rows = 1 + random.nextInt(4);
            int columns = 1 + random.nextInt(4);
            int k = 1 + random.nextInt(50);
            int[][] mat = new int[rows][columns];
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < columns; c++) {
                    mat[r][c] = random.nextInt(4);
                }
            }
            assertEquals(referenceSimilar(mat, k), new Similarity2946().areSimilar(mat, k));
        }
    }

    @Test
    @DisplayName("1560 example one answers the two sectors visited twice")
    void visitedOne() {
        assertEquals(List.of(1, 2), new VisitedSectors1560().mostVisited(4, new int[] {1, 3, 1, 2}));
    }

    @Test
    @DisplayName("1560 example two answers the single sector that is always visited")
    void visitedTwo() {
        assertEquals(List.of(2), new VisitedSectors1560().mostVisited(2, new int[] {2, 1, 2, 1, 2, 1, 2, 1, 2}));
    }

    @Test
    @DisplayName("1560 example three answers every sector once")
    void visitedThree() {
        assertEquals(List.of(1, 2, 3, 4, 5, 6, 7), new VisitedSectors1560().mostVisited(7, new int[] {1, 3, 5, 7}));
    }

    @Test
    @DisplayName("1560 on a single round answers the sectors between the two ends")
    void visitedOneRound() {
        assertEquals(List.of(1, 2, 3), new VisitedSectors1560().mostVisited(5, new int[] {1, 3}));
        assertEquals(List.of(1, 4, 5), new VisitedSectors1560().mostVisited(5, new int[] {4, 1}));
    }

    @Test
    @DisplayName("1560 agrees with the first and last shortcut on two hundred random marathons")
    void visitedAgreement() {
        Random random = new Random(1560);
        for (int round = 0; round < 200; round++) {
            int n = 2 + random.nextInt(9);
            int m = 1 + random.nextInt(8);
            int[] rounds = new int[m + 1];
            rounds[0] = 1 + random.nextInt(n);
            for (int i = 1; i <= m; i++) {
                int next = 1 + random.nextInt(n);
                while (next == rounds[i - 1]) {
                    next = 1 + random.nextInt(n);
                }
                rounds[i] = next;
            }
            assertEquals(referenceVisited(n, rounds), new VisitedSectors1560().mostVisited(n, rounds));
        }
    }

    private static boolean referenceSimilar(int[][] mat, int k) {
        for (int row = 0; row < mat.length; row++) {
            int n = mat[row].length;
            int shift = k % n;
            int[] shifted = new int[n];
            for (int j = 0; j < n; j++) {
                shifted[row % 2 == 0 ? (j - shift + n) % n : (j + shift) % n] = mat[row][j];
            }
            for (int j = 0; j < n; j++) {
                if (shifted[j] != mat[row][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    private static List<Integer> referenceVisited(int n, int[] rounds) {
        List<Integer> answer = new ArrayList<>();
        int first = rounds[0];
        int last = rounds[rounds.length - 1];
        if (first <= last) {
            for (int sector = first; sector <= last; sector++) {
                answer.add(sector);
            }
        } else {
            for (int sector = first; sector <= n; sector++) {
                answer.add(sector);
            }
            for (int sector = 1; sector <= last; sector++) {
                answer.add(sector);
            }
        }
        answer.sort(null);
        return answer;
    }
}

package atlas.fibonacci;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MultipleRecursionPracticeTest {
    private static final int MOD = 1_000_000_007;

    private static long diceBrute(int dice, int k, int left) {
        if (dice == 0) return left == 0 ? 1 : 0;
        long total = 0;
        for (int face = 1; face <= k; face++) total += diceBrute(dice - 1, k, left - face);
        return total;
    }

    private static long playlistBrute(int n, int goal, int k) {
        return place(n, goal, k, new int[n], 0, 0);
    }

    private static long place(int n, int goal, int k, int[] last, int pos, int used) {
        if (pos == goal) return used == n ? 1 : 0;
        long total = 0;
        for (int s = 0; s < n; s++) {
            if (last[s] != 0 && pos + 1 - last[s] - 1 < k) continue;
            int before = last[s];
            last[s] = pos + 1;
            total += place(n, goal, k, last, pos + 1, used + (before == 0 ? 1 : 0));
            last[s] = before;
        }
        return total;
    }

    @Test
    void divisorGameExamplesParityAndTheBottomUpTable() {
        assertTrue(new DivisorGame().divisorGame(2));
        assertFalse(new DivisorGame().divisorGame(3));
        boolean[] win = new boolean[1001];
        for (int n = 1; n <= 1000; n++) {
            for (int x = 1; x < n; x++) if (n % x == 0 && !win[n - x]) win[n] = true;
            assertEquals(win[n], new DivisorGame().divisorGame(n), "n=" + n);
            assertEquals(n % 2 == 0, win[n], "parity n=" + n);
        }
    }

    @Test
    void diceExamplesAndBruteForce() {
        assertEquals(1, new DiceRolls().numRollsToTarget(1, 6, 3));
        assertEquals(6, new DiceRolls().numRollsToTarget(2, 6, 7));
        assertEquals(222616187, new DiceRolls().numRollsToTarget(30, 30, 500));
        for (int n = 1; n <= 4; n++) {
            for (int k = 1; k <= 5; k++) {
                for (int target = 1; target <= 25; target++) {
                    assertEquals(diceBrute(n, k, target) % MOD, new DiceRolls().numRollsToTarget(n, k, target), n + " " + k + " " + target);
                }
            }
        }
        assertEquals(0, new DiceRolls().numRollsToTarget(30, 30, 1000));
    }

    @Test
    void playlistExamplesAndBruteForce() {
        assertEquals(6, new MusicPlaylists().numMusicPlaylists(3, 3, 1));
        assertEquals(6, new MusicPlaylists().numMusicPlaylists(2, 3, 0));
        assertEquals(2, new MusicPlaylists().numMusicPlaylists(2, 3, 1));
        for (int n = 1; n <= 4; n++) {
            for (int goal = n; goal <= 6; goal++) {
                for (int k = 0; k < n; k++) {
                    assertEquals(playlistBrute(n, goal, k) % MOD, new MusicPlaylists().numMusicPlaylists(n, goal, k), n + " " + goal + " " + k);
                }
            }
        }
    }

    @Test
    void largePlaylistsMatchAFactorialAndABottomUpTable() {
        long fact = 1;
        for (int i = 2; i <= 100; i++) fact = fact * i % MOD;
        assertEquals((int) fact, new MusicPlaylists().numMusicPlaylists(100, 100, 99));
        assertEquals((int) fact, new MusicPlaylists().numMusicPlaylists(100, 100, 0));
        int n = 50, goal = 100, k = 10;
        long[][] table = new long[goal + 1][n + 1];
        table[0][0] = 1;
        for (int i = 1; i <= goal; i++) {
            for (int j = 1; j <= n; j++) {
                table[i][j] = (table[i - 1][j - 1] * (n - (j - 1)) + table[i - 1][j] * Math.max(j - k, 0)) % MOD;
            }
        }
        assertEquals((int) table[goal][n], new MusicPlaylists().numMusicPlaylists(n, goal, k));
    }
}

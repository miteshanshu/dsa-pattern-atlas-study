package atlas.fibonacci;

/** Standalone solution: a playlist of a given length with a given number of different songs ends in a new song or in a repeat, so two calls on a shorter playlist are added and a table keeps each (length, songs) answer, modulo 10^9 + 7. */
public final class MusicPlaylists {
    private static final int MOD = 1_000_000_007;

    public int numMusicPlaylists(int n, int goal, int k) {
        long[][] memo = new long[goal + 1][n + 1];
        for (long[] row : memo) java.util.Arrays.fill(row, -1);
        return (int) lists(goal, n, n, k, memo);
    }

    private long lists(int length, int songs, int n, int k, long[][] memo) {
        if (length == 0) return songs == 0 ? 1 : 0;
        if (songs == 0 || songs > length) return 0;
        if (memo[length][songs] >= 0) return memo[length][songs];
        long fresh = lists(length - 1, songs - 1, n, k, memo) * (n - (songs - 1)) % MOD;
        long repeat = lists(length - 1, songs, n, k, memo) * Math.max(songs - k, 0) % MOD;
        memo[length][songs] = (fresh + repeat) % MOD;
        return memo[length][songs];
    }
}

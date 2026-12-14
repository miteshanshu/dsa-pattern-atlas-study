package atlas.permutations;

import java.util.Arrays;

/** Standalone solution: sort the tiles, then one call extends the path by each unused tile with a used array. A tile is skipped when it equals the one before it and that one is not used, so each distinct sequence is made once. Every path of one or more tiles counts. */
public final class LetterTiles {
    public int numTilePossibilities(String tiles) {
        char[] c = tiles.toCharArray();
        Arrays.sort(c);
        return count(c, new boolean[c.length], new int[1]);
    }

    /** The calls made for these tiles, counted by running the search. */
    public int calls(String tiles) {
        char[] c = tiles.toCharArray();
        Arrays.sort(c);
        int[] calls = new int[1];
        count(c, new boolean[c.length], calls);
        return calls[0];
    }

    private int count(char[] c, boolean[] used, int[] calls) {
        calls[0]++;
        int total = 0;
        for (int i = 0; i < c.length; i++) {
            if (used[i]) continue;
            if (i > 0 && c[i] == c[i - 1] && !used[i - 1]) continue;
            used[i] = true;
            total += 1 + count(c, used, calls);
            used[i] = false;
        }
        return total;
    }
}

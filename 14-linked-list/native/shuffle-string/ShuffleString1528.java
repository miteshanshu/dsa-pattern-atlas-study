package atlas.kgroup;

/**
 * Problem 1528. Every character names the position it belongs in, so the answer is written by
 * position, which is the row's rewiring done from a map instead of from a group boundary.
 */
public final class ShuffleString1528 {
    public String restoreString(String s, int[] indices) {
        char[] out = new char[s.length()];
        for (int i = 0; i < s.length(); i++) {
            out[indices[i]] = s.charAt(i);
        }
        return new String(out);
    }
}

package atlas.intersect;

/**
 * Problem 844. Both strings are read from their last character with one pointer each, and a
 * backspace is paid for by stepping over the character it deletes instead of building a new string.
 */
public final class BackspaceCompare844 {
    private int steps;

    public int steps() {
        return steps;
    }

    public boolean backspaceCompare(String s, String t) {
        steps = 0;
        int i = s.length() - 1;
        int j = t.length() - 1;
        while (true) {
            i = next(s, i);
            j = next(t, j);
            if (i < 0 || j < 0) {
                return i < 0 && j < 0;
            }
            if (s.charAt(i) != t.charAt(j)) {
                return false;
            }
            i--;
            j--;
            steps++;
        }
    }

    private int next(String text, int at) {
        int skips = 0;
        while (at >= 0) {
            if (text.charAt(at) == '#') {
                skips++;
            } else if (skips > 0) {
                skips--;
            } else {
                return at;
            }
            at--;
            steps++;
        }
        return -1;
    }
}

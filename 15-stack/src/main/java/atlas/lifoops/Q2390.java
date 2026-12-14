package atlas.lifoops;

/**
 * Problem 2390, Removing Stars From a String.
 * A star removes the closest letter to its left, which is the top of a stack of the letters kept so far,
 * so one left to right pass with a push and a pop answers it.
 */
public final class Q2390 {
    private Q2390() {
    }

    public static String removeStars(String s) {
        StringBuilder kept = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '*') {
                kept.deleteCharAt(kept.length() - 1);
            } else {
                kept.append(c);
            }
        }
        return kept.toString();
    }
}

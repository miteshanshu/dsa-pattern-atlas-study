package atlas.lifoops;

/**
 * Problem 1544, Make The String Great.
 * Two neighbours that are the same letter in different cases cancel, and a cancellation can bring two new
 * neighbours together, so the top of a stack is the only letter a new one has to be compared with.
 */
public final class Q1544 {
    private Q1544() {
    }

    public static String makeGood(String s) {
        StringBuilder kept = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (kept.length() > 0 && Math.abs(kept.charAt(kept.length() - 1) - c) == 32) {
                kept.deleteCharAt(kept.length() - 1);
            } else {
                kept.append(c);
            }
        }
        return kept.toString();
    }
}

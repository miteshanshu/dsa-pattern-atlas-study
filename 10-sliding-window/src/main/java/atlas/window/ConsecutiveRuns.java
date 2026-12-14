package atlas.window;

/** Standalone solution under the official nonempty English-letter contract. */
public final class ConsecutiveRuns {
    public int maxPower(String s) {
        int best = 0, run = 0;
        for (int i = 0; i < s.length(); i++) {
            run = i > 0 && s.charAt(i) == s.charAt(i - 1) ? run + 1 : 1;
            if (run > best) best = run;
        }
        return best;
    }
}

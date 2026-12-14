package atlas.greedy;

import java.util.HashSet;
import java.util.Set;

/**
 * Splits a string into the fewest parts so that each part has no repeated character.
 *
 * <p>The reading is the row's last-occurrence idea run forwards: a part can only take a character it has not
 * seen yet, so when a repeat appears the part is closed at once and the character starts the next one. Cutting
 * later is impossible, because the repeat would sit inside one part.</p>
 */
public final class Q2405 {

    private Q2405() {
    }

    /** The fewest parts with no repeated character inside any of them. */
    public static int partitionString(String s) {
        Set<Character> seen = new HashSet<>();
        int parts = 1;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (seen.contains(c)) {
                parts++;
                seen.clear();
            }
            seen.add(c);
        }
        return parts;
    }

    /** The same count by trying every set of cuts. Only for short strings. */
    public static int brute(String s) {
        int n = s.length();
        int best = Integer.MAX_VALUE;
        for (int mask = 0; mask < (1 << Math.max(0, n - 1)); mask++) {
            if (!clean(s, mask)) {
                continue;
            }
            best = Math.min(best, Integer.bitCount(mask) + 1);
        }
        return best;
    }

    private static boolean clean(String s, int mask) {
        Set<Character> seen = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            if (!seen.add(s.charAt(i))) {
                return false;
            }
            if (i < s.length() - 1 && (mask & (1 << i)) != 0) {
                seen.clear();
            }
        }
        return true;
    }
}

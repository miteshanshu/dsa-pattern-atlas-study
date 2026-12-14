package atlas.greedy;

/**
 * Returns the smallest subsequence of a string that contains every distinct character exactly once.
 *
 * <p>Two facts drive the stack reading. A character must appear, so it can only be dropped if another copy of it
 * comes later, which is the previous row's last-occurrence idea. And a smaller character later is worth reaching
 * for, so the stack pops while its top is larger and comes again later. A used table keeps each character in the
 * stack at most once.</p>
 */
public final class Q1081 {

    private Q1081() {
    }

    /** The smallest subsequence holding every distinct character once. */
    public static String smallestSubsequence(String s) {
        int[] last = new int[26];
        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }
        boolean[] used = new boolean[26];
        StringBuilder stack = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (used[c - 'a']) {
                continue;
            }
            while (stack.length() > 0 && stack.charAt(stack.length() - 1) > c
                    && last[stack.charAt(stack.length() - 1) - 'a'] > i) {
                used[stack.charAt(stack.length() - 1) - 'a'] = false;
                stack.setLength(stack.length() - 1);
            }
            stack.append(c);
            used[c - 'a'] = true;
        }
        return stack.toString();
    }

    /** The same answer by trying every subsequence. Only for short strings. */
    public static String brute(String s) {
        int distinct = 0;
        boolean[] seen = new boolean[26];
        for (int i = 0; i < s.length(); i++) {
            if (!seen[s.charAt(i) - 'a']) {
                seen[s.charAt(i) - 'a'] = true;
                distinct++;
            }
        }
        String best = null;
        for (int mask = 0; mask < (1 << s.length()); mask++) {
            if (Integer.bitCount(mask) != distinct) {
                continue;
            }
            StringBuilder candidate = new StringBuilder();
            for (int i = 0; i < s.length(); i++) {
                if ((mask & (1 << i)) != 0) {
                    candidate.append(s.charAt(i));
                }
            }
            if (!holdsEveryCharacter(candidate.toString(), distinct)) {
                continue;
            }
            if (best == null || candidate.toString().compareTo(best) < 0) {
                best = candidate.toString();
            }
        }
        return best;
    }

    private static boolean holdsEveryCharacter(String candidate, int distinct) {
        boolean[] seen = new boolean[26];
        int count = 0;
        for (int i = 0; i < candidate.length(); i++) {
            if (!seen[candidate.charAt(i) - 'a']) {
                seen[candidate.charAt(i) - 'a'] = true;
                count++;
            }
        }
        return count == distinct && candidate.length() == distinct;
    }
}

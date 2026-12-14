package atlas.stackmatch;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Matches openers with closers in one left to right pass.
 * The stack holds the index of every opener that has not been closed yet, so its top is always the opener
 * a closer has to match, and a pass that ends with an empty stack has matched everything.
 */
public final class Matcher {
    private Matcher() {
    }

    public static MatchResult match(String s) {
        Deque<Integer> open = new ArrayDeque<>();
        List<int[]> pairs = new ArrayList<>();
        int pushes = 0;
        int pops = 0;
        int maxDepth = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (BracketTable.isOpener(c)) {
                open.push(i);
                pushes++;
                maxDepth = Math.max(maxDepth, open.size());
            } else if (BracketTable.isCloser(c)) {
                if (open.isEmpty()) {
                    return new MatchResult(MatchResult.CLOSER_FIRST, i, c, 0, maxDepth, pushes, pops, toArray(pairs));
                }
                char top = s.charAt(open.peek());
                if (!BracketTable.matches(top, c)) {
                    return new MatchResult(MatchResult.WRONG_TYPE, i, c, open.size(), maxDepth, pushes, pops, toArray(pairs));
                }
                pairs.add(new int[] {open.pop(), i});
                pops++;
            }
        }
        if (!open.isEmpty()) {
            return new MatchResult(MatchResult.OPENERS_LEFT, s.length(), ' ', open.size(), maxDepth, pushes, pops, toArray(pairs));
        }
        return new MatchResult(MatchResult.BALANCED, s.length(), ' ', 0, maxDepth, pushes, pops, toArray(pairs));
    }

    private static int[][] toArray(List<int[]> pairs) {
        return pairs.toArray(new int[pairs.size()][]);
    }

    /** The deepest nesting reached by a string that balances, which is zero for one that does not. */
    public static int depth(String s) {
        MatchResult result = match(s);
        return result.balanced() ? result.maxDepth() : 0;
    }
}

package atlas.stackmatch;

import java.util.ArrayList;
import java.util.List;

/**
 * A reference for the matching pass that shares no code with it: the same question is answered by a
 * recursive descent over the grammar of a balanced string rather than by a stack of openers.
 */
public final class MatchOracle {
    private MatchOracle() {
    }

    /** Whether the string is a sequence of well matched groups, decided by parsing it. */
    public static boolean balanced(String s) {
        int[] at = new int[1];
        return parse(s, at) && at[0] == s.length();
    }

    private static boolean parse(String s, int[] at) {
        while (at[0] < s.length() && BracketTable.isOpener(s.charAt(at[0]))) {
            char opener = s.charAt(at[0]);
            at[0]++;
            if (!parse(s, at)) {
                return false;
            }
            if (at[0] >= s.length() || s.charAt(at[0]) != BracketTable.closerFor(opener)) {
                return false;
            }
            at[0]++;
        }
        return true;
    }

    /** The matched index pairs, collected by the parser rather than by a stack. */
    public static List<int[]> pairs(String s) {
        List<int[]> pairs = new ArrayList<>();
        int[] at = new int[1];
        parsePairs(s, at, pairs);
        return pairs;
    }

    private static boolean parsePairs(String s, int[] at, List<int[]> pairs) {
        while (at[0] < s.length() && BracketTable.isOpener(s.charAt(at[0]))) {
            int openAt = at[0];
            char opener = s.charAt(at[0]);
            at[0]++;
            if (!parsePairs(s, at, pairs)) {
                return false;
            }
            if (at[0] >= s.length() || s.charAt(at[0]) != BracketTable.closerFor(opener)) {
                return false;
            }
            pairs.add(new int[] {openAt, at[0]});
            at[0]++;
        }
        return true;
    }

    /** The deepest nesting of a balanced string, measured by the parser. */
    public static int depth(String s) {
        int[] at = new int[1];
        return parseDepth(s, at);
    }

    private static int parseDepth(String s, int[] at) {
        int best = 0;
        while (at[0] < s.length() && BracketTable.isOpener(s.charAt(at[0]))) {
            char opener = s.charAt(at[0]);
            at[0]++;
            int inner = parseDepth(s, at);
            best = Math.max(best, inner + 1);
            if (at[0] >= s.length() || s.charAt(at[0]) != BracketTable.closerFor(opener)) {
                return best;
            }
            at[0]++;
        }
        return best;
    }

    /** The score of a balanced string, computed from the grammar rather than from a stack. */
    public static int score(String s) {
        int[] at = new int[1];
        return parseScore(s, at);
    }

    private static int parseScore(String s, int[] at) {
        int total = 0;
        while (at[0] < s.length() && BracketTable.isOpener(s.charAt(at[0]))) {
            char opener = s.charAt(at[0]);
            at[0]++;
            int inner = parseScore(s, at);
            at[0]++;
            total += inner == 0 ? 1 : 2 * inner;
            if (opener != '(') {
                throw new IllegalArgumentException("the score is defined for round brackets only");
            }
        }
        return total;
    }

    /** Whether some choice of opener, closer or nothing for every star makes the string balanced. */
    public static boolean checkValid(String s) {
        return tryStars(new StringBuilder(s), 0);
    }

    private static boolean tryStars(StringBuilder s, int at) {
        if (at == s.length()) {
            return balanced(s.toString());
        }
        if (s.charAt(at) != '*') {
            return tryStars(s, at + 1);
        }
        s.setCharAt(at, '(');
        if (tryStars(s, at + 1)) {
            s.setCharAt(at, '*');
            return true;
        }
        s.setCharAt(at, ')');
        if (tryStars(s, at + 1)) {
            s.setCharAt(at, '*');
            return true;
        }
        s.deleteCharAt(at);
        boolean ok = tryStars(s, at);
        s.insert(at, '*');
        return ok;
    }
}

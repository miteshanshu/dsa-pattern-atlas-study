package atlas.greedy;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Decides whether a string of brackets and wildcards can be read as a valid parenthesis string.
 *
 * <p>Each wildcard may stand for an opening bracket, a closing bracket or nothing, so the question is whether
 * some reading balances. The reading that answers it keeps the smallest and the largest number of brackets that
 * could still be open after each character. A closing bracket lowers both ends, an opening bracket raises both,
 * and a wildcard lowers the low end and raises the high end, because it can close or open. If the high end ever
 * goes below zero no reading can be balanced, and at the end the string is valid exactly when the low end is
 * zero, since the reachable counts fill every value in between.</p>
 *
 * <p>The second reading keeps the reachable counts themselves as a set instead of a range, which is the same
 * answer without the assumption that the counts are unbroken. The two-pass counter reading reaches the same
 * verdict from both ends, and trying every reading of every wildcard is the check.</p>
 */
public final class ParenWildcards {

    private ParenWildcards() {
    }

    /** True when some reading of the wildcards makes the string valid, from the range of open counts. */
    public static boolean checkValid(String s) {
        int low = 0;
        int high = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                low++;
                high++;
            } else if (c == ')') {
                low = Math.max(0, low - 1);
                high--;
            } else {
                low = Math.max(0, low - 1);
                high++;
            }
            if (high < 0) {
                return false;
            }
        }
        return low == 0;
    }

    /** True when some reading makes the string valid, from the set of reachable open counts. */
    public static boolean checkValidReachable(String s) {
        Set<Integer> open = new HashSet<>();
        open.add(0);
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            Set<Integer> next = new HashSet<>();
            for (int count : open) {
                if (c == '(') {
                    next.add(count + 1);
                } else if (c == ')') {
                    if (count > 0) {
                        next.add(count - 1);
                    }
                } else {
                    next.add(count + 1);
                    next.add(count);
                    if (count > 0) {
                        next.add(count - 1);
                    }
                }
            }
            if (next.isEmpty()) {
                return false;
            }
            open = next;
        }
        return open.contains(0);
    }

    /** True when some reading makes the string valid, from a counter pass in each direction. */
    public static boolean checkValidTwoPass(String s) {
        int open = 0;
        for (int i = 0; i < s.length(); i++) {
            open += s.charAt(i) == ')' ? -1 : 1;
            if (open < 0) {
                return false;
            }
        }
        int close = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            close += s.charAt(i) == '(' ? -1 : 1;
            if (close < 0) {
                return false;
            }
        }
        return true;
    }

    /** True when some reading makes the string valid, by trying every reading of every wildcard. */
    public static boolean checkValidBrute(String s) {
        int stars = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '*') {
                stars++;
            }
        }
        if (stars > 12) {
            throw new IllegalArgumentException("too many wildcards to enumerate: " + stars);
        }
        long readings = 1;
        for (int i = 0; i < stars; i++) {
            readings *= 3;
        }
        for (long mask = 0; mask < readings; mask++) {
            StringBuilder built = new StringBuilder();
            long left = mask;
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (c != '*') {
                    built.append(c);
                    continue;
                }
                int pick = (int) (left % 3);
                left /= 3;
                if (pick == 0) {
                    built.append('(');
                } else if (pick == 1) {
                    built.append(')');
                }
            }
            if (isBalanced(built)) {
                return true;
            }
        }
        return false;
    }

    /** True when the string is balanced with no wildcards left in it. */
    static boolean isBalanced(CharSequence s) {
        int open = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                open++;
            } else if (c == ')') {
                open--;
                if (open < 0) {
                    return false;
                }
            }
        }
        return open == 0;
    }

    /** True when the string holds no wildcards and is balanced. */
    public static boolean isValid(String s) {
        return s.indexOf('*') < 0 && isBalanced(s);
    }

    /** Every distinct balanced string reachable from the wildcards, for the small cases the checks use. */
    public static List<String> readings(String s) {
        List<String> out = new ArrayList<>();
        int stars = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '*') {
                stars++;
            }
        }
        if (stars > 12) {
            throw new IllegalArgumentException("too many wildcards to enumerate: " + stars);
        }
        long total = 1;
        for (int i = 0; i < stars; i++) {
            total *= 3;
        }
        for (long mask = 0; mask < total; mask++) {
            StringBuilder built = new StringBuilder();
            long left = mask;
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (c != '*') {
                    built.append(c);
                    continue;
                }
                int pick = (int) (left % 3);
                left /= 3;
                if (pick == 0) {
                    built.append('(');
                } else if (pick == 1) {
                    built.append(')');
                }
            }
            if (isBalanced(built) && !out.contains(built.toString())) {
                out.add(built.toString());
            }
        }
        return out;
    }
}

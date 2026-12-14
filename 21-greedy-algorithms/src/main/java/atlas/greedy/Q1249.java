package atlas.greedy;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

/**
 * Removes the fewest brackets from a string of brackets and letters so that the brackets left are balanced.
 *
 * <p>A closing bracket that arrives with nothing open cannot be kept, so one pass marks it for removal. A
 * second pass from the right marks the opening brackets that are never closed. What is left keeps every
 * letter and every bracket that has a partner, which is the minimum because each removed bracket was
 * unpartnered at the moment it was judged.</p>
 *
 * <p>For the small strings the checks use, every set of brackets is tried in order of how many it removes, so
 * the fewest removals and every string that reaches them are known by search rather than by the two passes.</p>
 */
public final class Q1249 {

    private Q1249() {
    }

    /** Any valid string with the fewest brackets removed. */
    public static String minRemoveToMakeValid(String s) {
        boolean[] drop = new boolean[s.length()];
        int open = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                open++;
            } else if (c == ')') {
                if (open == 0) {
                    drop[i] = true;
                } else {
                    open--;
                }
            }
        }
        int close = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            if (drop[i]) {
                continue;
            }
            char c = s.charAt(i);
            if (c == ')') {
                close++;
            } else if (c == '(') {
                if (close == 0) {
                    drop[i] = true;
                } else {
                    close--;
                }
            }
        }
        StringBuilder kept = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (!drop[i]) {
                kept.append(s.charAt(i));
            }
        }
        return kept.toString();
    }

    /** How many brackets the removal takes out. */
    public static int removals(String s) {
        int brackets = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == ')') {
                brackets++;
            }
        }
        return brackets - brackets(minRemoveToMakeValid(s));
    }

    /** How many brackets a string holds. */
    static int brackets(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == ')') {
                count++;
            }
        }
        return count;
    }

    /** True when the brackets in the string are balanced, letters ignored. */
    static boolean balanced(String s) {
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

    /** Every distinct valid string that removes the fewest brackets, found by search. */
    public static List<String> bruteMinimal(String s) {
        List<Integer> spots = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == ')') {
                spots.add(i);
            }
        }
        TreeSet<String> found = new TreeSet<>();
        int size = spots.size();
        for (int remove = 0; remove <= size && found.isEmpty(); remove++) {
            for (int mask = 0; mask < (1 << size); mask++) {
                if (Integer.bitCount(mask) != remove) {
                    continue;
                }
                StringBuilder built = new StringBuilder();
                for (int i = 0; i < s.length(); i++) {
                    int spot = spots.indexOf(i);
                    if (spot >= 0 && (mask & (1 << spot)) != 0) {
                        continue;
                    }
                    built.append(s.charAt(i));
                }
                if (balanced(built.toString())) {
                    found.add(built.toString());
                }
            }
        }
        return new ArrayList<>(found);
    }
}

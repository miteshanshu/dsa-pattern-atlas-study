package atlas.combbound;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

/**
 * LeetCode 301 Remove Invalid Parentheses: every way to delete the fewest brackets that leaves a
 * valid string. One pass counts the brackets that have to go, and the search then either keeps or
 * deletes a bracket only while its budget lasts, so every branch spends exactly that many deletions.
 */
public final class InvalidParens {
    /** The longest text the search accepts. */
    public static final int MAX_LENGTH = 25;
    /** The most brackets the search accepts in one text. */
    public static final int MAX_BRACKETS = 20;

    private InvalidParens() { }

    /** Every valid string with the fewest deletions, in sorted order. */
    public static List<String> removeInvalidParentheses(String s) {
        if (s == null || s.isEmpty() || s.length() > MAX_LENGTH) {
            throw new IllegalArgumentException("the text is required and at most " + MAX_LENGTH + " characters are accepted");
        }
        int brackets = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == ')') {
                brackets++;
            } else if (c < 'a' || c > 'z') {
                throw new IllegalArgumentException("the text holds only lower case letters and brackets");
            }
        }
        if (brackets > MAX_BRACKETS) {
            throw new IllegalArgumentException("at most " + MAX_BRACKETS + " brackets are accepted");
        }
        int openLeft = 0;
        int closeLeft = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                openLeft++;
            } else if (c == ')') {
                if (openLeft > 0) {
                    openLeft--;
                } else {
                    closeLeft++;
                }
            }
        }
        TreeSet<String> out = new TreeSet<>();
        walk(s, 0, openLeft, closeLeft, 0, new StringBuilder(), out);
        return new ArrayList<>(out);
    }

    /** The fewest deletions that make the text valid. */
    public static int minimumRemovals(String s) {
        removeInvalidParentheses(s);
        int openLeft = 0;
        int closeLeft = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                openLeft++;
            } else if (c == ')') {
                if (openLeft > 0) {
                    openLeft--;
                } else {
                    closeLeft++;
                }
            }
        }
        return openLeft + closeLeft;
    }

    private static void walk(String s, int index, int openLeft, int closeLeft, int balance, StringBuilder current, TreeSet<String> out) {
        if (index == s.length()) {
            if (balance == 0) {
                out.add(current.toString());
            }
            return;
        }
        char c = s.charAt(index);
        if (c == '(') {
            if (openLeft > 0) {
                walk(s, index + 1, openLeft - 1, closeLeft, balance, current, out);
            }
            current.append(c);
            walk(s, index + 1, openLeft, closeLeft, balance + 1, current, out);
            current.setLength(current.length() - 1);
        } else if (c == ')') {
            if (closeLeft > 0) {
                walk(s, index + 1, openLeft, closeLeft - 1, balance, current, out);
            }
            if (balance > 0) {
                current.append(c);
                walk(s, index + 1, openLeft, closeLeft, balance - 1, current, out);
                current.setLength(current.length() - 1);
            }
        } else {
            current.append(c);
            walk(s, index + 1, openLeft, closeLeft, balance, current, out);
            current.setLength(current.length() - 1);
        }
    }
}

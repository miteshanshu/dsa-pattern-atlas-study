import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

/** Exact judge adapter for LeetCode 301. */
class Solution {
    public List<String> removeInvalidParentheses(String s) {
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

    private void walk(String s, int index, int openLeft, int closeLeft, int balance, StringBuilder current, TreeSet<String> out) {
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

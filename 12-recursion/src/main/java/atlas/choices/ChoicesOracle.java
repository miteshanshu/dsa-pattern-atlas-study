package atlas.choices;

import atlas.trees.TreeTraversal.TreeNode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/** Oracles that do not use recursion over choices: counting through all words like an odometer, a queue that grows the words one digit at a time, a stack of nodes with their paths, and a brute force over every way to put an operator or nothing between digits. */
public final class ChoicesOracle {
    private ChoicesOracle() { }

    /** Every word of length n in alphabet order, made by counting from 0 to k^n - 1 in base k and keeping the words that obey the rule. */
    public static List<String> wordsByCounting(String alphabet, int n, boolean noRepeat) {
        int k = alphabet.length();
        long total = 1;
        for (int i = 0; i < n; i++) total *= k;
        List<String> out = new ArrayList<>();
        for (long x = 0; x < total; x++) {
            char[] w = new char[n];
            long y = x;
            for (int i = n - 1; i >= 0; i--) {
                w[i] = alphabet.charAt((int) (y % k));
                y /= k;
            }
            boolean ok = true;
            if (noRepeat) for (int i = 1; i < n; i++) if (w[i] == w[i - 1]) ok = false;
            if (ok) out.add(new String(w));
        }
        return out;
    }

    private static final String[] KEYS = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    /** The letter combinations of a digit string, made by a queue that adds one digit at a time. */
    public static List<String> lettersByQueue(String digits) {
        Deque<String> queue = new ArrayDeque<>();
        if (digits.isEmpty()) return new ArrayList<>();
        queue.add("");
        for (int i = 0; i < digits.length(); i++) {
            String keys = KEYS[digits.charAt(i) - '0'];
            int size = queue.size();
            for (int s = 0; s < size; s++) {
                String prefix = queue.poll();
                for (int j = 0; j < keys.length(); j++) queue.add(prefix + keys.charAt(j));
            }
        }
        return new ArrayList<>(queue);
    }

    /** The root-to-leaf paths of a tree, made by a stack of nodes with the text of their path. Right children are pushed first, so the paths come out left to right. */
    public static List<String> pathsByStack(TreeNode root) {
        List<String> out = new ArrayList<>();
        if (root == null) return out;
        Deque<TreeNode> nodes = new ArrayDeque<>();
        Deque<String> texts = new ArrayDeque<>();
        nodes.push(root);
        texts.push(String.valueOf(root.val));
        while (!nodes.isEmpty()) {
            TreeNode n = nodes.pop();
            String t = texts.pop();
            if (n.left == null && n.right == null) {
                out.add(t);
                continue;
            }
            if (n.right != null) {
                nodes.push(n.right);
                texts.push(t + "->" + n.right.val);
            }
            if (n.left != null) {
                nodes.push(n.left);
                texts.push(t + "->" + n.left.val);
            }
        }
        return out;
    }

    /** The value of an expression of digits, plus, minus and times, with times first. A single pass with a running term. */
    public static long evaluate(String expr) {
        long total = 0, term = 0, number = 0;
        char op = '+';
        for (int i = 0; i <= expr.length(); i++) {
            char c = i < expr.length() ? expr.charAt(i) : '+';
            if (Character.isDigit(c)) {
                number = number * 10 + (c - '0');
                continue;
            }
            if (op == '*') term *= number;
            else if (op == '-') term = -number;
            else term = number;
            if (c == '+' || c == '-') {
                total += term;
                term = 0;
            }
            number = 0;
            op = c;
        }
        return total;
    }

    /** All expressions that reach the target, found by trying every one of the 4^(n-1) ways to put nothing, plus, minus or times in each gap, and keeping those with no number that has a leading zero. The result is sorted. */
    public static List<String> expressionsByBruteForce(String num, long target) {
        int gaps = num.length() - 1;
        List<String> out = new ArrayList<>();
        long total = 1;
        for (int i = 0; i < gaps; i++) total *= 4;
        for (long x = 0; x < total; x++) {
            StringBuilder sb = new StringBuilder();
            sb.append(num.charAt(0));
            long y = x;
            boolean ok = true;
            int start = 0;
            for (int g = 0; g < gaps; g++) {
                int choice = (int) (y % 4);
                y /= 4;
                if (choice == 0) {
                    sb.append(num.charAt(g + 1));
                } else {
                    if (num.charAt(start) == '0' && g + 1 - start > 1) ok = false;
                    start = g + 1;
                    sb.append("+-*".charAt(choice - 1)).append(num.charAt(g + 1));
                }
            }
            if (num.charAt(start) == '0' && num.length() - start > 1) ok = false;
            if (ok && evaluate(sb.toString()) == target) out.add(sb.toString());
        }
        java.util.Collections.sort(out);
        return out;
    }
}

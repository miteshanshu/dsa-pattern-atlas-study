package atlas.tails;

import atlas.trees.TreeTraversal.TreeNode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/** Other ways to get the same answers, used only by tests: a formula, a loop, text, a stack of paths and a scan from the right. */
public final class TailsOracle {
    private TailsOracle() { }

    /** n(n+1)/2 by the formula. */
    public static long sumClosed(int n) {
        return (long) n * (n + 1L) / 2;
    }

    public static long factorialLoop(int n) {
        long p = 1;
        for (int i = 2; i <= n; i++) p *= i;
        return p;
    }

    /** Reverses the text of the number. */
    public static long reverseDigitsByText(long n) {
        return Long.parseLong(new StringBuilder(Long.toString(n)).reverse().toString());
    }

    /** Joins the bits into text and reads it in base 2. */
    public static int decimalFromText(int[] bits) {
        StringBuilder b = new StringBuilder();
        for (int x : bits) b.append(x);
        return Integer.parseInt(b.toString(), 2);
    }

    /** Collects the text of every root-to-leaf path with a stack, reads each text as a number and adds them. */
    public static long sumRootToLeafByText(TreeNode root) {
        long sum = 0;
        Deque<TreeNode> nodes = new ArrayDeque<>();
        Deque<String> texts = new ArrayDeque<>();
        nodes.push(root);
        texts.push("" + root.val);
        while (!nodes.isEmpty()) {
            TreeNode n = nodes.pop();
            String t = texts.pop();
            if (n.left == null && n.right == null) { sum += Long.parseLong(t); continue; }
            if (n.right != null) { nodes.push(n.right); texts.push(t + n.right.val); }
            if (n.left != null) { nodes.push(n.left); texts.push(t + n.left.val); }
        }
        return sum;
    }

    /** Scans the formula from the right with a stack of multipliers and no recursion. */
    public static String atomsFromRight(String f) {
        Map<String, Long> total = new TreeMap<>();
        Deque<Long> mult = new ArrayDeque<>();
        mult.push(1L);
        long pendingGroup = 1;
        int i = f.length() - 1;
        while (i >= 0) {
            char c = f.charAt(i);
            if (c == ')') {
                mult.push(mult.peek() * pendingGroup);
                pendingGroup = 1;
                i--;
            } else if (c == '(') {
                mult.pop();
                i--;
            } else if (Character.isDigit(c)) {
                int j = i;
                while (j >= 0 && Character.isDigit(f.charAt(j))) j--;
                pendingGroup = Long.parseLong(f.substring(j + 1, i + 1));
                i = j;
            } else {
                int j = i;
                while (!Character.isUpperCase(f.charAt(j))) j--;
                String name = f.substring(j, i + 1);
                total.merge(name, mult.peek() * pendingGroup, Long::sum);
                pendingGroup = 1;
                i = j - 1;
            }
        }
        StringBuilder out = new StringBuilder();
        for (Map.Entry<String, Long> e : total.entrySet()) {
            out.append(e.getKey());
            if (e.getValue() > 1) out.append(e.getValue());
        }
        return out.toString();
    }
}

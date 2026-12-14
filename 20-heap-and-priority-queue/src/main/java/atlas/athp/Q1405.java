package atlas.athp;

import java.util.PriorityQueue;

/** LeetCode 1405. Longest Happy String. */
public final class Q1405 {

    private Q1405() {
    }

    /**
     * The longest string over a, b and c with no three of a letter in a row and no more of a letter
     * than it was given.
     *
     * <p>The letter with the most of itself left is the one worth spending, so the counts sit in a
     * max heap. When the top letter would make three in a row, the next letter is spent instead and
     * the top goes back untouched, which is the whole of the greedy rule.</p>
     */
    public static String longestDiverseString(int a, int b, int c) {
        PriorityQueue<int[]> counts = new PriorityQueue<>((x, y) -> y[0] - x[0]);
        if (a > 0) {
            counts.add(new int[] {a, 0});
        }
        if (b > 0) {
            counts.add(new int[] {b, 1});
        }
        if (c > 0) {
            counts.add(new int[] {c, 2});
        }
        StringBuilder out = new StringBuilder();
        while (!counts.isEmpty()) {
            int[] top = counts.poll();
            char letter = (char) ('a' + top[1]);
            int length = out.length();
            if (length >= 2 && out.charAt(length - 1) == letter && out.charAt(length - 2) == letter) {
                if (counts.isEmpty()) {
                    break;
                }
                int[] next = counts.poll();
                out.append((char) ('a' + next[1]));
                next[0]--;
                if (next[0] > 0) {
                    counts.add(next);
                }
                counts.add(top);
            } else {
                out.append(letter);
                top[0]--;
                if (top[0] > 0) {
                    counts.add(top);
                }
            }
        }
        return out.toString();
    }
}

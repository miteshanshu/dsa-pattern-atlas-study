package atlas.athp;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Rearranges a string so that no two neighbouring characters are the same.
 *
 * <p>Two readings answer it. The first keeps a max heap of the counts, takes the most frequent
 * character each round, and holds it back for one round so it cannot be placed twice in a row; that
 * hold is what makes the greedy safe. The second places the characters by count into the even places
 * first and the odd places after, which needs no heap at all. Both refuse the string when one
 * character appears more often than the places that can separate it.</p>
 */
public final class CharRefill {

    private CharRefill() {
    }

    /** The rearranged text together with what the reading counted. */
    public static final class Run {

        private final String text;
        private final int pops;
        private final int pushes;
        private final int holds;
        private final int rounds;

        Run(String text, int pops, int pushes, int holds, int rounds) {
            this.text = text;
            this.pops = pops;
            this.pushes = pushes;
            this.holds = holds;
            this.rounds = rounds;
        }

        /** The rearranged text, or the empty string when no arrangement exists. */
        public String text() {
            return text;
        }

        /** How many characters were taken from the heap. */
        public int pops() {
            return pops;
        }

        /** How many characters went back into the heap. */
        public int pushes() {
            return pushes;
        }

        /** How many times a character was held back for one round. */
        public int holds() {
            return holds;
        }

        /** How many characters were placed. */
        public int rounds() {
            return rounds;
        }
    }

    /** Rearranges by taking the most frequent character each round and holding it for one round. */
    public static Run byHeap(String s) {
        int[] counts = new int[26];
        for (int i = 0; i < s.length(); i++) {
            counts[s.charAt(i) - 'a']++;
        }
        if (!feasible(counts, s.length())) {
            return new Run("", 0, 0, 0, 0);
        }
        PriorityQueue<int[]> heap = new PriorityQueue<>((one, other) -> {
            if (one[0] != other[0]) {
                return Integer.compare(other[0], one[0]);
            }
            return Integer.compare(one[1], other[1]);
        });
        for (int c = 0; c < 26; c++) {
            if (counts[c] > 0) {
                heap.add(new int[] {counts[c], c});
            }
        }
        StringBuilder out = new StringBuilder(s.length());
        int pops = 0;
        int pushes = 0;
        int holds = 0;
        int[] held = null;
        while (!heap.isEmpty()) {
            int[] top = heap.poll();
            pops++;
            out.append((char) ('a' + top[1]));
            top[0]--;
            if (held != null && held[0] > 0) {
                heap.add(held);
                pushes++;
            }
            if (top[0] > 0) {
                held = top;
                holds++;
            } else {
                held = null;
            }
        }
        if (held != null && held[0] > 0) {
            return new Run("", pops, pushes, holds, out.length());
        }
        return new Run(out.toString(), pops, pushes, holds, out.length());
    }

    /** Rearranges by filling the even places first and the odd places after, in order of count. */
    public static Run bySlots(String s) {
        int[] counts = new int[26];
        for (int i = 0; i < s.length(); i++) {
            counts[s.charAt(i) - 'a']++;
        }
        if (!feasible(counts, s.length())) {
            return new Run("", 0, 0, 0, 0);
        }
        List<int[]> order = new ArrayList<>();
        for (int c = 0; c < 26; c++) {
            if (counts[c] > 0) {
                order.add(new int[] {counts[c], c});
            }
        }
        order.sort(Comparator.comparingInt((int[] entry) -> -entry[0]).thenComparingInt(entry -> entry[1]));
        char[] out = new char[s.length()];
        int at = 0;
        for (int[] entry : order) {
            for (int i = 0; i < entry[0]; i++) {
                if (at >= s.length()) {
                    at = 1;
                }
                out[at] = (char) ('a' + entry[1]);
                at += 2;
            }
        }
        return new Run(new String(out), s.length(), 0, 0, s.length());
    }

    /** Whether no character appears more often than the places that can separate it. */
    public static boolean feasible(int[] counts, int total) {
        int most = 0;
        for (int count : counts) {
            most = Math.max(most, count);
        }
        return most <= (total + 1) / 2;
    }
}

package atlas.greedy;

import java.util.ArrayList;
import java.util.List;

/**
 * Splits a string into the most parts so that no character appears in two of them, by tracking last occurrences.
 *
 * <p>A part can only end at a position where every character inside it has had its last occurrence. So one pass
 * records the last index of every character, and a second pass carries the furthest last index seen so far; the
 * part ends exactly when the current index reaches it. Cutting earlier would leave a character that reappears
 * later, and cutting later would only merge two parts, so the cut is forced.</p>
 *
 * <p>The row reads it two ways. The furthest-last-index scan is the reading the row is built around. The other
 * reading closes each part from its first character: it looks up where that character last occurs, then keeps
 * extending the end for every character it meets until nothing inside reaches past it.</p>
 */
public final class PartitionLabels {

    private PartitionLabels() {
    }

    /** The sizes of the parts, in order, from the furthest-last-index scan. */
    public static List<Integer> partition(String s) {
        int[] last = new int[26];
        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }
        List<Integer> sizes = new ArrayList<>();
        int start = 0;
        int end = 0;
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, last[s.charAt(i) - 'a']);
            if (i == end) {
                sizes.add(end - start + 1);
                start = end + 1;
            }
        }
        return sizes;
    }

    /** The same sizes by closing each part from its first character. */
    public static List<Integer> partitionByClosure(String s) {
        int[] last = new int[26];
        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }
        List<Integer> sizes = new ArrayList<>();
        int start = 0;
        while (start < s.length()) {
            int end = last[s.charAt(start) - 'a'];
            for (int i = start; i <= end; i++) {
                end = Math.max(end, last[s.charAt(i) - 'a']);
            }
            sizes.add(end - start + 1);
            start = end + 1;
        }
        return sizes;
    }

    /** The most parts possible, by trying every set of cuts. Only for short strings. */
    public static List<Integer> brute(String s) {
        int n = s.length();
        int bestMask = 0;
        int bestParts = 0;
        for (int mask = 0; mask < (1 << Math.max(0, n - 1)); mask++) {
            if (!valid(s, mask)) {
                continue;
            }
            int parts = Integer.bitCount(mask) + 1;
            if (parts > bestParts) {
                bestParts = parts;
                bestMask = mask;
            }
        }
        List<Integer> sizes = new ArrayList<>();
        int start = 0;
        for (int i = 0; i < n; i++) {
            if (i == n - 1 || (bestMask & (1 << i)) != 0) {
                sizes.add(i - start + 1);
                start = i + 1;
            }
        }
        return sizes;
    }

    private static boolean valid(String s, int mask) {
        int[] seen = new int[26];
        int part = 0;
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            if (seen[c] == 0) {
                seen[c] = part + 1;
            } else if (seen[c] != part + 1) {
                return false;
            }
            if (i < s.length() - 1 && (mask & (1 << i)) != 0) {
                part++;
            }
        }
        return true;
    }
}

package atlas.uniqperm;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;

/**
 * K-Similar Strings (LeetCode 854): the fewest swaps of two letters that turn one arrangement of a
 * word into another. The search walks the arrangements a swap away from the start, and at each one
 * it fixes the leftmost position that still differs, so no swap that leaves that position wrong is
 * ever tried.
 */
public final class KSimilar {
    private KSimilar() { }

    /** The fewest swaps that turn s1 into s2, or zero when they already agree. */
    public static int kSimilarity(String s1, String s2) {
        if (s1 == null || s2 == null || s1.length() != s2.length()) {
            throw new IllegalArgumentException("s1 and s2 must have the same length");
        }
        if (!sameLetters(s1, s2)) {
            throw new IllegalArgumentException("s1 and s2 must be anagrams");
        }
        if (s1.equals(s2)) {
            return 0;
        }
        Set<String> seen = new HashSet<>();
        ArrayDeque<String> open = new ArrayDeque<>();
        open.add(s1);
        seen.add(s1);
        int swaps = 0;
        while (!open.isEmpty()) {
            int width = open.size();
            swaps++;
            for (int round = 0; round < width; round++) {
                String state = open.poll();
                int first = 0;
                while (first < state.length() && state.charAt(first) == s2.charAt(first)) {
                    first++;
                }
                for (int other = first + 1; other < state.length(); other++) {
                    if (state.charAt(other) != s2.charAt(first) || state.charAt(other) == s2.charAt(other)) {
                        continue;
                    }
                    String next = swapped(state, first, other);
                    if (next.equals(s2)) {
                        return swaps;
                    }
                    if (seen.add(next)) {
                        open.add(next);
                    }
                }
            }
        }
        return -1;
    }

    /** The same count by walking every arrangement a swap away, with no fixing, for short words only. */
    public static int kSimilarityByBrute(String s1, String s2) {
        if (s1.equals(s2)) {
            return 0;
        }
        Set<String> seen = new HashSet<>();
        ArrayDeque<String> open = new ArrayDeque<>();
        open.add(s1);
        seen.add(s1);
        int swaps = 0;
        while (!open.isEmpty()) {
            int width = open.size();
            swaps++;
            for (int round = 0; round < width; round++) {
                String state = open.poll();
                for (int one = 0; one < state.length(); one++) {
                    for (int other = one + 1; other < state.length(); other++) {
                        String next = swapped(state, one, other);
                        if (next.equals(s2)) {
                            return swaps;
                        }
                        if (seen.add(next)) {
                            open.add(next);
                        }
                    }
                }
            }
        }
        return -1;
    }

    private static boolean sameLetters(String s1, String s2) {
        int[] counts = new int[26];
        for (int index = 0; index < s1.length(); index++) {
            counts[s1.charAt(index) - 'a']++;
            counts[s2.charAt(index) - 'a']--;
        }
        for (int count : counts) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }

    private static String swapped(String state, int one, int other) {
        char[] letters = state.toCharArray();
        char held = letters[one];
        letters[one] = letters[other];
        letters[other] = held;
        return new String(letters);
    }
}

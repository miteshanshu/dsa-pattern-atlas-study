package atlas.subsequences;

import java.util.ArrayList;
import java.util.List;

/** Bitmask and counting oracles for the pick or not pick class and the practice problems. None of them recurses. */
public final class PickOracle {
    private PickOracle() { }

    /** Every subsequence by counting a mask from 2^n - 1 down to 0, bit i set meaning item i is picked. */
    public static List<List<Integer>> allByMask(int[] items) {
        List<List<Integer>> found = new ArrayList<>();
        for (int mask = (1 << items.length) - 1; mask >= 0; mask--) {
            List<Integer> s = new ArrayList<>();
            for (int i = 0; i < items.length; i++) if ((mask >> (items.length - 1 - i) & 1) == 1) s.add(items[i]);
            found.add(s);
        }
        return found;
    }

    /** The calls of the plain pick or not pick recursion, counted by running a counter. */
    public static long countCalls(int n) {
        return n == 0 ? 1 : 1 + 2 * countCalls(n - 1);
    }

    /** Problem 401 by trying every hour and minute. */
    public static List<String> watchByClock(int turnedOn) {
        List<String> times = new ArrayList<>();
        for (int h = 0; h < 12; h++) for (int m = 0; m < 60; m++) if (Integer.bitCount(h) + Integer.bitCount(m) == turnedOn) times.add(h + ":" + (m < 10 ? "0" : "") + m);
        return times;
    }

    /** Problem 2044 by trying every mask. */
    public static int maxOrByMask(int[] nums) {
        int best = 0, count = 0;
        for (int mask = 1; mask < (1 << nums.length); mask++) {
            int or = 0;
            for (int i = 0; i < nums.length; i++) if ((mask >> i & 1) == 1) or |= nums[i];
            if (or > best) {
                best = or;
                count = 1;
            } else if (or == best) {
                count++;
            }
        }
        return count;
    }

    /** Problem 1255 by trying every mask of words and counting the letters. */
    public static int scoreByMask(String[] words, char[] letters, int[] score) {
        int[] have = new int[26];
        for (char c : letters) have[c - 'a']++;
        int best = 0;
        for (int mask = 0; mask < (1 << words.length); mask++) {
            int[] used = new int[26];
            int total = 0;
            for (int w = 0; w < words.length; w++) {
                if ((mask >> w & 1) == 0) continue;
                for (char c : words[w].toCharArray()) {
                    used[c - 'a']++;
                    total += score[c - 'a'];
                }
            }
            boolean ok = true;
            for (int c = 0; c < 26; c++) if (used[c] > have[c]) ok = false;
            if (ok) best = Math.max(best, total);
        }
        return best;
    }
}

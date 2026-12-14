package atlas.dupback;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Independent answers for the lesson and the three practice problems: distinct subsets from index masks, similar words from letter sets, doubled pairs from a search over matchings, and distributions from a search over every assignment. */
public final class DuplicateOracle {
    private DuplicateOracle() { }

    /** Every distinct subset of the values, by counting index masks and keeping one copy of each sorted value list. */
    public static List<List<Integer>> distinctByMask(int[] a) {
        if (a == null || a.length > 16) throw new IllegalArgumentException("array missing or too long");
        Set<List<Integer>> seen = new HashSet<>();
        List<List<Integer>> out = new ArrayList<>();
        for (int mask = 0; mask < (1 << a.length); mask++) {
            List<Integer> one = new ArrayList<>();
            for (int i = 0; i < a.length; i++) if ((mask & (1 << i)) != 0) one.add(a[i]);
            one.sort(null);
            if (seen.add(one)) out.add(one);
        }
        return out;
    }

    /** The number of similar pairs, by comparing the set of letters of every two words. */
    public static int similarPairs(String[] words) {
        if (words == null) throw new IllegalArgumentException("words missing");
        int total = 0;
        for (int i = 0; i < words.length; i++) {
            boolean[] first = letters(words[i]);
            for (int j = i + 1; j < words.length; j++) {
                boolean[] second = letters(words[j]);
                boolean same = true;
                for (int c = 0; c < 26 && same; c++) if (first[c] != second[c]) same = false;
                if (same) total++;
            }
        }
        return total;
    }

    private static boolean[] letters(String word) {
        boolean[] seen = new boolean[26];
        for (int i = 0; i < word.length(); i++) seen[word.charAt(i) - 'a'] = true;
        return seen;
    }

    /** Whether the array can be split into pairs where one value is twice the other, by searching every matching. */
    public static boolean doubledPairsByMatching(int[] arr) {
        if (arr == null || arr.length % 2 != 0 || arr.length > 10) throw new IllegalArgumentException("need an even count of up to 10 items");
        return match(arr, new boolean[arr.length], 0);
    }

    private static boolean match(int[] a, boolean[] used, int placed) {
        if (placed == a.length) return true;
        int i = 0;
        while (used[i]) i++;
        used[i] = true;
        for (int j = i + 1; j < a.length; j++) {
            if (used[j]) continue;
            if (a[j] == 2 * a[i] || a[i] == 2 * a[j]) {
                used[j] = true;
                boolean done = match(a, used, placed + 2);
                used[j] = false;
                if (done) { used[i] = false; return true; }
            }
        }
        used[i] = false;
        return false;
    }

    /** Whether every customer can be served, by trying every assignment of customers to the values that remain. */
    public static boolean distributeByAssignment(int[] nums, int[] quantity) {
        if (nums == null || quantity == null || quantity.length > 5) throw new IllegalArgumentException("too many customers for the oracle");
        int[] counts = new int[1001];
        for (int value : nums) counts[value]++;
        List<Integer> bins = new ArrayList<>();
        for (int value = 1; value <= 1000; value++) if (counts[value] > 0) bins.add(counts[value]);
        if (bins.size() > 5) throw new IllegalArgumentException("too many values for the oracle");
        int[] left = new int[bins.size()];
        for (int i = 0; i < left.length; i++) left[i] = bins.get(i);
        return assign(left, quantity, 0);
    }

    private static boolean assign(int[] left, int[] quantity, int index) {
        if (index == quantity.length) return true;
        for (int b = 0; b < left.length; b++) {
            if (left[b] < quantity[index]) continue;
            left[b] -= quantity[index];
            boolean done = assign(left, quantity, index + 1);
            left[b] += quantity[index];
            if (done) return true;
        }
        return false;
    }
}

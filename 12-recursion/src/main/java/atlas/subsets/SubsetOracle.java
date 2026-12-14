package atlas.subsets;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.TreeSet;

/** Mask loops and a sort used as oracles for the include or exclude class and the practice problems. None of them recurses. */
public final class SubsetOracle {
    private SubsetOracle() { }

    /** Every subset by counting a mask from 2^n - 1 down to 0, the first item on the highest bit. */
    public static List<List<Integer>> allByMask(int[] items) {
        List<List<Integer>> found = new ArrayList<>();
        for (int mask = (1 << items.length) - 1; mask >= 0; mask--) {
            List<Integer> s = new ArrayList<>();
            for (int i = 0; i < items.length; i++) if ((mask >> (items.length - 1 - i) & 1) == 1) s.add(items[i]);
            found.add(s);
        }
        return found;
    }

    /** The distinct subsets as sorted lists, found by trying every mask and keeping each list once. */
    public static List<String> distinctByMask(int[] items) {
        int[] sorted = items.clone();
        Arrays.sort(sorted);
        TreeSet<String> seen = new TreeSet<>();
        for (List<Integer> s : allByMask(sorted)) seen.add(IncludeExclude.text(List.of(s)).get(0));
        return new ArrayList<>(seen);
    }

    /** The subsets with the given sum, as sorted text lines, found by trying every mask. */
    public static List<String> withSumByMask(int[] items, int target) {
        List<String> lines = new ArrayList<>();
        for (List<Integer> s : allByMask(items)) {
            int sum = 0;
            for (int v : s) sum += v;
            if (sum == target) lines.add(IncludeExclude.text(List.of(s)).get(0));
        }
        Collections.sort(lines);
        return lines;
    }

    /** Problem 2706 by sorting: the two smallest prices are the cheapest pair. */
    public static int buyTwoBySort(int[] prices, int money) {
        int[] sorted = prices.clone();
        Arrays.sort(sorted);
        int cost = sorted[0] + sorted[1];
        return cost <= money ? money - cost : money;
    }

    /** Problem 1239 by trying every mask of words. */
    public static int longestUniqueByMask(List<String> arr) {
        int best = 0;
        for (int mask = 0; mask < (1 << arr.size()); mask++) {
            int seen = 0, length = 0;
            boolean ok = true;
            for (int i = 0; i < arr.size() && ok; i++) {
                if ((mask >> i & 1) == 0) continue;
                for (char c : arr.get(i).toCharArray()) {
                    int bit = 1 << (c - 'a');
                    if ((seen & bit) != 0) ok = false;
                    seen |= bit;
                    length++;
                }
            }
            if (ok) best = Math.max(best, length);
        }
        return best;
    }

    /** Problem 1601 by trying every mask of requests. */
    public static int requestsByMask(int n, int[][] requests) {
        int best = 0;
        for (int mask = 0; mask < (1 << requests.length); mask++) {
            int[] net = new int[n];
            int count = 0;
            for (int i = 0; i < requests.length; i++) {
                if ((mask >> i & 1) == 0) continue;
                net[requests[i][0]]--;
                net[requests[i][1]]++;
                count++;
            }
            boolean ok = true;
            for (int v : net) if (v != 0) ok = false;
            if (ok) best = Math.max(best, count);
        }
        return best;
    }
}

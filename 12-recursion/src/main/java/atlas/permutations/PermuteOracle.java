package atlas.permutations;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Independent recomputations for the tests. Lexicographic permutations come from the next-permutation step on a sorted copy, which is a loop and not a recursion. The tile and squareful oracles use sets of those permutations, and a second squareful oracle counts paths with a table over masks. */
public final class PermuteOracle {
    private PermuteOracle() { }

    /** Every distinct permutation in lexicographic order, by repeated next-permutation. */
    public static List<List<Integer>> lexicographic(int[] items) {
        int[] a = items.clone();
        Arrays.sort(a);
        List<List<Integer>> out = new ArrayList<>();
        while (true) {
            List<Integer> p = new ArrayList<>();
            for (int v : a) p.add(v);
            out.add(p);
            int i = a.length - 2;
            while (i >= 0 && a[i] >= a[i + 1]) i--;
            if (i < 0) return out;
            int j = a.length - 1;
            while (a[j] <= a[i]) j--;
            int t = a[i];
            a[i] = a[j];
            a[j] = t;
            for (int l = i + 1, r = a.length - 1; l < r; l++, r--) {
                t = a[l];
                a[l] = a[r];
                a[r] = t;
            }
        }
    }

    /** The largest number after swaps of same-parity digits: sort the odd digits and the even digits apart, largest first. */
    public static int largestByParityOrder(int num) {
        char[] d = Integer.toString(num).toCharArray();
        List<Character> odd = new ArrayList<>();
        List<Character> even = new ArrayList<>();
        for (char c : d) (((c - '0') % 2 == 0) ? even : odd).add(c);
        odd.sort((x, y) -> y - x);
        even.sort((x, y) -> y - x);
        int o = 0, e = 0;
        long value = 0;
        for (char c : d) value = value * 10 + (((c - '0') % 2 == 0) ? even.get(e++) : odd.get(o++)) - '0';
        return (int) value;
    }

    /** Distinct non-empty sequences from the tiles: every mask of tiles, every permutation of it, into a set. */
    public static int tilesBySet(String tiles) {
        int n = tiles.length();
        Set<String> seen = new HashSet<>();
        for (int mask = 1; mask < (1 << n); mask++) {
            List<Integer> picked = new ArrayList<>();
            for (int i = 0; i < n; i++) if ((mask >> i & 1) != 0) picked.add((int) tiles.charAt(i));
            int[] a = new int[picked.size()];
            for (int i = 0; i < a.length; i++) a[i] = picked.get(i);
            for (List<Integer> p : lexicographic(a)) {
                StringBuilder sb = new StringBuilder();
                for (int v : p) sb.append((char) v);
                seen.add(sb.toString());
            }
        }
        return seen.size();
    }

    /** Squareful arrays by testing every distinct permutation. */
    public static int squarefulBySet(int[] nums) {
        int count = 0;
        for (List<Integer> p : lexicographic(nums)) {
            boolean ok = true;
            for (int i = 1; i < p.size() && ok; i++) ok = isSquare((long) p.get(i - 1) + p.get(i));
            if (ok) count++;
        }
        return count;
    }

    /** Squareful arrays by a table over masks of positions, divided by the orderings of equal numbers. */
    public static long squarefulByTable(int[] nums) {
        int n = nums.length;
        long[][] ways = new long[1 << n][n];
        for (int i = 0; i < n; i++) ways[1 << i][i] = 1;
        for (int mask = 1; mask < (1 << n); mask++) {
            for (int last = 0; last < n; last++) {
                long w = ways[mask][last];
                if (w == 0) continue;
                for (int next = 0; next < n; next++) {
                    if ((mask >> next & 1) != 0 || !isSquare((long) nums[last] + nums[next])) continue;
                    ways[mask | 1 << next][next] += w;
                }
            }
        }
        long total = 0;
        for (int last = 0; last < n; last++) total += ways[(1 << n) - 1][last];
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int run = 1;
        for (int i = 1; i <= n; i++) {
            if (i < n && sorted[i] == sorted[i - 1]) {
                run++;
            } else {
                for (int f = 2; f <= run; f++) total /= f;
                run = 1;
            }
        }
        return total;
    }

    private static boolean isSquare(long s) {
        long r = Math.round(Math.sqrt((double) s));
        for (long c = Math.max(0, r - 1); c <= r + 1; c++) if (c * c == s) return true;
        return false;
    }
}

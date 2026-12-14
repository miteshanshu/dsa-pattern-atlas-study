package atlas.backtrack;

import java.util.ArrayList;
import java.util.List;

/** Independent answers for the lesson and the three practice problems. The subsets are counted by masks, the triplets by three loops, the case strings by a mask over the letter positions, and the good subsets by a search over index subsets. */
public final class BacktrackOracle {
    private BacktrackOracle() { }

    /** Every subset by counting masks from 0 to 2^n - 1. The lowest bit chooses the last item, so the order is the order of the pick or not pick recursion. */
    public static List<List<Integer>> byMask(int[] a) {
        if (a == null || a.length > 20) throw new IllegalArgumentException("array missing or too long");
        List<List<Integer>> out = new ArrayList<>();
        for (int mask = 0; mask < (1 << a.length); mask++) {
            List<Integer> one = new ArrayList<>();
            for (int i = 0; i < a.length; i++) if ((mask & (1 << (a.length - 1 - i))) != 0) one.add(a[i]);
            out.add(one);
        }
        return out;
    }

    /** The number of triplets of three increasing indices that pass the three gaps, by three loops. */
    public static long triples(int[] arr, int a, int b, int c) {
        if (arr == null) throw new IllegalArgumentException("array missing");
        long total = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (Math.abs(arr[i] - arr[j]) > a) continue;
                for (int k = j + 1; k < arr.length; k++) {
                    if (Math.abs(arr[j] - arr[k]) <= b && Math.abs(arr[i] - arr[k]) <= c) total++;
                }
            }
        }
        return total;
    }

    /** Every case variant by a mask over the letter positions, with the letter positions counted from the left. */
    public static List<String> caseStrings(String s) {
        if (s == null) throw new IllegalArgumentException("text missing");
        int letters = 0;
        for (int i = 0; i < s.length(); i++) if (Character.isLetter(s.charAt(i))) letters++;
        List<String> out = new ArrayList<>();
        for (int mask = 0; mask < (1 << letters); mask++) {
            char[] text = s.toCharArray();
            int bit = 0;
            for (int i = 0; i < text.length; i++) {
                if (!Character.isLetter(text[i])) continue;
                boolean upper = (mask & (1 << bit)) != 0;
                text[i] = upper ? Character.toUpperCase(text[i]) : Character.toLowerCase(text[i]);
                bit++;
            }
            out.add(new String(text));
        }
        return out;
    }

    /** The number of good subsets by a search over index subsets. The prime factorization is shared with the solution class; the search is not. */
    public static long goodSubsetsByIndexSubsets(int[] nums) {
        if (nums == null || nums.length > 16) throw new IllegalArgumentException("array missing or too long");
        int n = nums.length;
        int[] masks = new int[n];
        for (int i = 0; i < n; i++) masks[i] = GoodSubsets.primeMask(nums[i]);
        long count = 0;
        for (int chosen = 1; chosen < (1 << n); chosen++) {
            int union = 0;
            boolean ok = true;
            for (int i = 0; i < n && ok; i++) {
                if ((chosen & (1 << i)) == 0) continue;
                if (masks[i] < 0 || (union & masks[i]) != 0) ok = false;
                else union |= masks[i];
            }
            if (ok && union != 0) count++;
        }
        return count;
    }
}

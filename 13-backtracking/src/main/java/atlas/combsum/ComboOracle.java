package atlas.combsum;

import java.util.ArrayList;
import java.util.List;

/** Independent answers for the combination lesson, written by a different method than the lesson classes. */
public final class ComboOracle {
    private ComboOracle() { }

    /** Every combination that sums to the target with reuse, found by walking a counter over the counts of each candidate. */
    public static List<List<Integer>> multisets(int[] candidates, int target) {
        List<List<Integer>> out = new ArrayList<>();
        int[] counts = new int[candidates.length];
        while (true) {
            int sum = 0;
            for (int i = 0; i < candidates.length; i++) {
                sum += counts[i] * candidates[i];
            }
            if (sum == target) {
                List<Integer> one = new ArrayList<>();
                for (int i = 0; i < candidates.length; i++) {
                    for (int c = 0; c < counts[i]; c++) {
                        one.add(candidates[i]);
                    }
                }
                out.add(one);
            }
            int position = 0;
            while (position < counts.length) {
                counts[position]++;
                if (counts[position] * candidates[position] <= target) {
                    break;
                }
                counts[position] = 0;
                position++;
            }
            if (position == counts.length) {
                break;
            }
        }
        return out;
    }

    /** The water bottle answer by drinking one bottle at a time. */
    public static int waterBottlesLiteral(int numBottles, int numExchange) {
        int full = numBottles;
        int empty = 0;
        int drunk = 0;
        while (full > 0) {
            full--;
            drunk++;
            empty++;
            if (empty == numExchange) {
                empty = 0;
                full++;
            }
        }
        return drunk;
    }

    /** Every choice of k numbers from 1 to n, found by a mask over the numbers. */
    public static List<List<Integer>> combinationsByMask(int n, int k) {
        List<List<Integer>> out = new ArrayList<>();
        for (int mask = 0; mask < (1 << n); mask++) {
            if (Integer.bitCount(mask) != k) {
                continue;
            }
            List<Integer> one = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    one.add(i + 1);
                }
            }
            out.add(one);
        }
        return out;
    }

    /** The digit set answer by trying every number up to n. */
    public static int digitSetByLoop(String[] digits, int n) {
        int total = 0;
        for (int value = 1; value <= n; value++) {
            String text = Integer.toString(value);
            boolean ok = true;
            for (int i = 0; i < text.length() && ok; i++) {
                boolean found = false;
                for (String digit : digits) {
                    if (digit.charAt(0) == text.charAt(i)) {
                        found = true;
                    }
                }
                ok = found;
            }
            if (ok) {
                total++;
            }
        }
        return total;
    }
}

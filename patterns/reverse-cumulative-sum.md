# Reverse Cumulative Sum

[Repository root](../README.md) | [Prefix Sum & Difference Arrays](../11-prefix-sum-and-difference-arrays/README.md)

![Diagram: Reverse Cumulative Sum pattern](../11-prefix-sum-and-difference-arrays/diagrams/reverse-cumulative-sum-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Need something about the part after a point"] --> B
 B["Make each position a value or a flag"] --> C
 C["Build cells from the right with a trailing 0"] --> D
 D["Read a tail as one cell, a range as two"]
```

</details>

[Editable diagram](../11-prefix-sum-and-difference-arrays/diagrams/reverse-cumulative-sum-pattern.mmd).

## When this pattern fits

Use it when an answer depends on everything after a point, such as the ones to the right of a cut or the customers from a closing hour on. The lesson that applies is [Suffix Sum](../11-prefix-sum-and-difference-arrays/notes/03-suffix-sum.md). The PDF names this technique Reverse Cumulative Sum, and this guide reads that name as cells built from the right end of the array. If the points are visited from the left and the array is fixed, one running count of the left part and the total can replace the array.

## The rule

Let `suf[n] = 0` and `suf[i] = a[i] + suf[i + 1]`, filled from `i = n - 1` down to 0. Then `suf[i]` is the sum of the values from `i` to the end, a range with inclusive ends `l` and `r` sums to `suf[l] - suf[r + 1]`, and `suf[i] = total - pre[i]` for the prefix cells of the previous lesson. For flags, build the same cells from zeros and ones and each cell is a count of the true flags from that position on. The [proof page](../11-prefix-sum-and-difference-arrays/explanations/suffix-sum-proof.md) gives the invariant and the [ledger](../11-prefix-sum-and-difference-arrays/worked-examples/suffix-sum-ledger.md) traces every cell of an example.

## Template implementation

This is the complete tested class, copied as written. It has no package line, so it can be dropped into a scratch folder and compiled alone.

```java
import java.util.Objects;

/** Suffix sums: build once from the right, then read any tail, range or split by one cell or one subtraction. */
public final class SuffixSum {
    private SuffixSum() { }

    /** suf[i] is the sum of a[i..n-1], so suf has length n + 1 and suf[n] is 0. */
    public static long[] build(int[] a) {
        Objects.requireNonNull(a, "a");
        long[] suf = new long[a.length + 1];
        for (int i = a.length - 1; i >= 0; i--) suf[i] = suf[i + 1] + a[i];
        return suf;
    }

    /** The sum of a[l..r], both ends included, from a suffix array built by build. */
    public static long inclusive(long[] suf, int l, int r) {
        Objects.requireNonNull(suf, "suf");
        if (l < 0 || r < l || r + 1 >= suf.length) throw new IllegalArgumentException("bad range " + l + ".." + r);
        return suf[l] - suf[r + 1];
    }

    /** Suffix counts of a yes/no flag per position: count[i] is how many of the flags at i and later are true. */
    public static int[] countFlags(boolean[] flags) {
        Objects.requireNonNull(flags, "flags");
        int[] count = new int[flags.length + 1];
        for (int i = flags.length - 1; i >= 0; i--) count[i] = count[i + 1] + (flags[i] ? 1 : 0);
        return count;
    }

    /** Cut a binary string into two non-empty parts: the best of (zeros on the left) + (ones on the right). */
    public static int maxSplitScore(String s) {
        Objects.requireNonNull(s, "s");
        if (s.length() < 2) throw new IllegalArgumentException("need two characters");
        boolean[] one = new boolean[s.length()];
        for (int i = 0; i < s.length(); i++) one[i] = s.charAt(i) == '1';
        int[] onesFrom = countFlags(one);
        int zerosLeft = 0, best = 0;
        for (int cut = 1; cut < s.length(); cut++) {
            if (s.charAt(cut - 1) == '0') zerosLeft++;
            best = Math.max(best, zerosLeft + onesFrom[cut]);
        }
        return best;
    }

    /** The earliest closing hour with the smallest penalty: an open hour with no customer, or a closed hour with one. */
    public static int bestClosingHour(String customers) {
        Objects.requireNonNull(customers, "customers");
        int n = customers.length();
        boolean[] yes = new boolean[n];
        for (int i = 0; i < n; i++) yes[i] = customers.charAt(i) == 'Y';
        int[] yesFrom = countFlags(yes);
        int noBefore = 0, bestPenalty = Integer.MAX_VALUE, bestHour = 0;
        for (int hour = 0; hour <= n; hour++) {
            int penalty = noBefore + yesFrom[hour];
            if (penalty < bestPenalty) {
                bestPenalty = penalty;
                bestHour = hour;
            }
            if (hour < n && !yes[hour]) noBefore++;
        }
        return bestHour;
    }

    /** The largest profit from at most two non-overlapping trades: best trade by day i from the left, best after day i from the right. */
    public static int maxProfitTwoTrades(int[] prices) {
        Objects.requireNonNull(prices, "prices");
        int n = prices.length;
        if (n == 0) return 0;
        int[] fromRight = new int[n + 1];
        int highest = prices[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            highest = Math.max(highest, prices[i]);
            fromRight[i] = Math.max(fromRight[i + 1], highest - prices[i]);
        }
        int lowest = prices[0], bestLeft = 0, best = 0;
        for (int i = 0; i < n; i++) {
            lowest = Math.min(lowest, prices[i]);
            bestLeft = Math.max(bestLeft, prices[i] - lowest);
            best = Math.max(best, bestLeft + fromRight[i]);
        }
        return best;
    }
}
```

## Limits

The cells go stale when a value changes, so the pattern needs values that stay fixed between queries. The sums are `long` because a total can pass the `int` range. The range rule assumes inclusive ends, and the code rejects a range outside the array. A right-to-left maximum, as in problem 123, has the same shape but is not a sum, and two such cells cannot be subtracted to get a range. The class does not support updates or two dimensions. The [comparison page](../11-prefix-sum-and-difference-arrays/comparisons/suffix-sum-versus-prefix-sum.md) sets the cells next to a loop per point and a running count. The earlier [prefix difference guide](prefix-difference.md) covers the same cells built from the left.

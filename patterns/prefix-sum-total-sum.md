# Prefix Sum + Total Sum

[Repository root](../README.md) | [Prefix Sum & Difference Arrays](../11-prefix-sum-and-difference-arrays/README.md)

![Diagram: Prefix Sum + Total Sum pattern](../11-prefix-sum-and-difference-arrays/diagrams/prefix-sum-total-sum-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Need the sum on each side of a position"] --> B
 B["Add the whole array once: total"] --> C
 C["Walk right with a running left sum"] --> D
 D["Right side = total - left - value"]
```

</details>

[Editable diagram](../11-prefix-sum-and-difference-arrays/diagrams/prefix-sum-total-sum-pattern.mmd).

## When this pattern fits

Use it when an answer compares or uses the sum on each side of a position, and the positions are visited from the left. The lesson that applies is [Equilibrium Index](../11-prefix-sum-and-difference-arrays/notes/04-equilibrium-index.md). The PDF names this technique Prefix Sum + Total Sum, and this guide reads that name as a running prefix sum together with the total of the whole array. If the sums are needed at positions in any order, or a second cut must be searched for, build the prefix cells and keep the total beside them.

## The rule

Let `total` be the sum of all values, and let `left` be the sum of the values before position `i`, starting at 0. The sum after position `i`, without the value at `i`, is `total - left - a[i]`. Test or use the two sides, then add `a[i]` to `left`. A position balances when `left == total - left - a[i]`. For a front part of the first `i + 1` values the front sum is `left + a[i]` and the back sum is `total` minus that. The [proof page](../11-prefix-sum-and-difference-arrays/explanations/equilibrium-proof.md) gives the invariant and the [ledger](../11-prefix-sum-and-difference-arrays/worked-examples/equilibrium-ledger.md) traces every position of an example.

## Template implementation

This is the complete tested class, copied as written. It has no package line, so it can be dropped into a scratch folder and compiled alone.

```java
import java.util.Arrays;
import java.util.Objects;

/** Total-sum balance: with the total known, the sum on each side of an index needs only a running left sum. */
public final class Equilibrium {
    private static final long MOD = 1_000_000_007L;

    private Equilibrium() { }

    /** The sum of all values, as a long so that large values cannot overflow. */
    public static long total(int[] a) {
        Objects.requireNonNull(a, "a");
        long sum = 0;
        for (int v : a) sum += v;
        return sum;
    }

    /** The leftmost index whose left sum equals its right sum, both without the value at the index, or -1. */
    public static int firstIndex(int[] a) {
        long total = total(a), left = 0;
        for (int i = 0; i < a.length; i++) {
            if (left == total - left - a[i]) return i;
            left += a[i];
        }
        return -1;
    }

    /** Every index whose left sum equals its right sum, in increasing order. */
    public static int[] allIndices(int[] a) {
        long total = total(a), left = 0;
        int[] found = new int[a.length];
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            if (left == total - left - a[i]) found[count++] = i;
            left += a[i];
        }
        return Arrays.copyOf(found, count);
    }

    /** For each index, the absolute difference between the sum on its left and the sum on its right. */
    public static long[] leftRightDifferences(int[] a) {
        long total = total(a), left = 0;
        long[] gap = new long[a.length];
        for (int i = 0; i < a.length; i++) {
            long right = total - left - a[i];
            gap[i] = Math.abs(left - right);
            left += a[i];
        }
        return gap;
    }

    /** The smallest index whose average gap is smallest: |average of the first i + 1 - average of the rest|, both rounded down, an empty rest counting as 0. */
    public static int minAverageDifferenceIndex(int[] a) {
        if (a.length == 0) throw new IllegalArgumentException("need one value");
        int n = a.length;
        long total = total(a), left = 0, bestGap = Long.MAX_VALUE;
        int bestIndex = 0;
        for (int i = 0; i < n; i++) {
            left += a[i];
            long leftAverage = left / (i + 1);
            long rightAverage = i == n - 1 ? 0 : (total - left) / (n - i - 1);
            long gap = Math.abs(leftAverage - rightAverage);
            if (gap < bestGap) {
                bestGap = gap;
                bestIndex = i;
            }
        }
        return bestIndex;
    }

    /** Ways to cut non-negative values into three non-empty parts with left sum at most middle sum at most right sum, modulo 10^9 + 7. */
    public static int goodSplits(int[] a) {
        Objects.requireNonNull(a, "a");
        int n = a.length;
        if (n < 3) return 0;
        long[] pre = new long[n + 1];
        for (int i = 0; i < n; i++) pre[i + 1] = pre[i] + a[i];
        long total = pre[n], count = 0;
        int lo = 1, hi = 0;
        for (int i = 1; i <= n - 2; i++) {
            if (lo < i + 1) lo = i + 1;
            while (lo <= n - 1 && pre[lo] < 2 * pre[i]) lo++;
            if (hi < i) hi = i;
            while (hi + 1 <= n - 1 && 2 * pre[hi + 1] <= total + pre[i]) hi++;
            if (hi >= lo) count += hi - lo + 1;
        }
        return (int) (count % MOD);
    }
}
```

## Limits

The sums are `long` because a total can pass the `int` range. The pattern needs values that stay fixed between questions, since a change moves the total and every later left sum. The running variable only holds the left sum at the current position, so it cannot answer a sum up to an arbitrary position. For that, or for a search over cut positions as in the three-part split, use prefix cells with the total. The class does not handle updates or two dimensions. The [comparison page](../11-prefix-sum-and-difference-arrays/comparisons/equilibrium-versus-prefix-array.md) sets the running variable next to a loop per position and the prefix array. The earlier [reverse cumulative sum guide](reverse-cumulative-sum.md) covers the cells built from the right.

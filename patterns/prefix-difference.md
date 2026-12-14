# Prefix Difference

[Repository root](../README.md) | [Prefix Sum & Difference Arrays](../11-prefix-sum-and-difference-arrays/README.md)

![Diagram: Prefix Difference pattern](../11-prefix-sum-and-difference-arrays/diagrams/prefix-difference-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Many range questions on one fixed array"] --> B
 B["Turn each position into a number or a flag"] --> C
 C["Build cells with a leading 0"] --> D
 D["Answer l to r as pre[r + 1] minus pre[l]"]
```

</details>

[Editable diagram](../11-prefix-sum-and-difference-arrays/diagrams/prefix-difference-pattern.mmd).

## When this pattern fits

Use it when a fixed array gets many range questions and each answer is a sum or a count. The lesson that applies is [Range Sum Query](../11-prefix-sum-and-difference-arrays/notes/02-range-sum-query.md). The PDF names this technique Prefix Difference, and this guide reads that name as the difference of two prefix cells. If the question is about a property of the positions, write the property as a 0 or a 1 per position first, and the sum over a range is then a count.

## The rule

Let `pre[0] = 0` and `pre[i + 1] = pre[i] + a[i]`. For a range with inclusive ends `l` and `r`, the answer is `pre[r + 1] - pre[l]`. For flags, build the same cells from the zeros and ones, and the answer is the number of true flags in the range. When a flag describes a pair of neighbors, such as the pair `(i - 1, i)` at position `i`, a range `from..to` reads the flags from `from + 1` to `to`. The [proof page](../11-prefix-sum-and-difference-arrays/explanations/range-sum-proof.md) gives the invariant and the [ledger](../11-prefix-sum-and-difference-arrays/worked-examples/range-sum-ledger.md) traces every cell of an example.

## Template implementation

This is the complete tested class, copied as written. It has no package line, so it can be dropped into a scratch folder and compiled alone.

```java
import java.util.Objects;

/** Range sum queries: build a prefix array once, then answer every inclusive range by one subtraction. */
public final class RangeSum {
    private RangeSum() { }

    /** pre[i] is the sum of the first i values, so pre has length n + 1 and pre[0] is 0. */
    public static long[] build(int[] a) {
        Objects.requireNonNull(a, "a");
        long[] pre = new long[a.length + 1];
        for (int i = 0; i < a.length; i++) pre[i + 1] = pre[i] + a[i];
        return pre;
    }

    /** The sum of a[l..r], both ends included, from a prefix array built by build. */
    public static long inclusive(long[] pre, int l, int r) {
        Objects.requireNonNull(pre, "pre");
        if (l < 0 || r < l || r + 1 >= pre.length) throw new IllegalArgumentException("bad range " + l + ".." + r);
        return pre[r + 1] - pre[l];
    }

    /** Prefix counts of a yes/no flag per position: count[i] is how many of the first i flags are true. */
    public static int[] countFlags(boolean[] flags) {
        Objects.requireNonNull(flags, "flags");
        int[] count = new int[flags.length + 1];
        for (int i = 0; i < flags.length; i++) count[i + 1] = count[i] + (flags[i] ? 1 : 0);
        return count;
    }

    /** The sum of all odd-length subarrays, taking every window sum from the prefix array. */
    public static long sumOddLengthWindows(int[] arr) {
        long[] pre = build(arr);
        long total = 0;
        for (int len = 1; len <= arr.length; len += 2) {
            for (int start = 0; start + len <= arr.length; start++) total += pre[start + len] - pre[start];
        }
        return total;
    }

    /** The same total in O(n): arr[i] sits in ((i + 1) * (n - i) + 1) / 2 odd-length subarrays. */
    public static long sumOddLengthLinear(int[] arr) {
        Objects.requireNonNull(arr, "arr");
        long n = arr.length, total = 0;
        for (int i = 0; i < arr.length; i++) total += arr[i] * (((i + 1) * (n - i) + 1) / 2);
        return total;
    }

    /** For each query [l, r], how many words in l..r start and end with a vowel. */
    public static int[] vowelStrings(String[] words, int[][] queries) {
        Objects.requireNonNull(words, "words");
        boolean[] flags = new boolean[words.length];
        for (int i = 0; i < words.length; i++) flags[i] = isVowelWord(words[i]);
        int[] count = countFlags(flags);
        int[] ans = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int l = queries[q][0], r = queries[q][1];
            if (l < 0 || r < l || r >= words.length) throw new IllegalArgumentException("bad query " + l + ".." + r);
            ans[q] = count[r + 1] - count[l];
        }
        return ans;
    }

    static boolean isVowelWord(String w) {
        if (w.isEmpty()) return false;
        return isVowel(w.charAt(0)) && isVowel(w.charAt(w.length() - 1));
    }

    private static boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }

    /** For each query [from, to], whether every adjacent pair in nums[from..to] has different parity. */
    public static boolean[] specialQueries(int[] nums, int[][] queries) {
        Objects.requireNonNull(nums, "nums");
        boolean[] clash = new boolean[nums.length];
        for (int i = 1; i < nums.length; i++) clash[i] = (nums[i] & 1) == (nums[i - 1] & 1);
        int[] count = countFlags(clash);
        boolean[] ans = new boolean[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int from = queries[q][0], to = queries[q][1];
            if (from < 0 || to < from || to >= nums.length) throw new IllegalArgumentException("bad query " + from + ".." + to);
            ans[q] = count[to + 1] - count[from + 1] == 0;
        }
        return ans;
    }
}
```

## Limits

The cells go stale when a value changes, so the pattern needs values that stay fixed between queries. The sums are `long` because a total can pass the `int` range. The range rule assumes inclusive ends, and the code rejects a range outside the array. The class does not search for a range and does not handle two dimensions. A difference array and two-dimensional sums belong to later rows of this chapter and are not in the class. The [comparison page](../11-prefix-sum-and-difference-arrays/comparisons/range-sum-versus-indicator-prefix.md) sets the cells next to a loop per query. The existing [cumulative sum guide](prefix-sum-precomputation.md) covers cuts and running totals.

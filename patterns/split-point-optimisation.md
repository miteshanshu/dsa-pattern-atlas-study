# Split-Point Optimisation

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Choose a cut, and let the best value of the part on each side be known in advance. Build one array from the left whose cell is the best value of everything up to it, build another from the right whose cell is the best value of everything from it on, and read the pair at each cut. When the choice on one side does not restrict the choice on the other, the best total at a cut is the best left value plus the best right value, so the best total over all cuts is the best over one pass. Every valid pair of choices is covered by the cut between them, so no pair is missed. This builds on the extreme arrays of [Prefix-Suffix Maximum](prefix-suffix-maximum.md) and [Precomputed Extremes](precomputed-extremes.md), and a best run on each side uses the rule of [Kadane](kadane.md).

## Recognition clues, uses and preconditions

Choose this when a problem splits a sequence at one or two points, asks for two non-overlapping pieces, or asks for each position whether enough of something lies before and after it. The words "split", "partition", "before and after", "two non-overlapping" and "at least this many on each side" point here. The two sides must be independent for a fixed cut, and the arrays must measure the same kind of value so that adding or comparing them makes sense. A rule that links the sides, such as a required gap, needs a different method.

## Implementation contract

The lesson's class returns arrays of `long` of the same length as the input, rejects null arrays, and gives an empty result for an empty input. The combining step accepts two equal arrays of length at least two and returns the best `left[k - 1] + right[k]` over the cuts `1 <= k < n`, or the smallest cut that reaches it. Both parts of a cut are non-empty. The template below is the minimal shape to adapt.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.Objects;

/** Template: the best value of the left part and of the right part at every cut, combined at each cut. */
public final class SplitPointOptimisationTemplate {
    private SplitPointOptimisationTemplate() { }

    /** out[i] is the largest sum of a non-empty contiguous run inside a[0..i]. */
    public static long[] prefixBestSubarray(int[] a) {
        Objects.requireNonNull(a, "a");
        long[] out = new long[a.length];
        long endingHere = 0;
        for (int i = 0; i < a.length; i++) {
            endingHere = i == 0 ? a[0] : Math.max(a[i], endingHere + a[i]);
            out[i] = i == 0 ? endingHere : Math.max(out[i - 1], endingHere);
        }
        return out;
    }

    /** out[i] is the largest sum of a non-empty contiguous run inside a[i..n-1]. */
    public static long[] suffixBestSubarray(int[] a) {
        Objects.requireNonNull(a, "a");
        int n = a.length;
        long[] out = new long[n];
        long startingHere = 0;
        for (int i = n - 1; i >= 0; i--) {
            startingHere = i == n - 1 ? a[i] : Math.max(a[i], startingHere + a[i]);
            out[i] = i == n - 1 ? startingHere : Math.max(out[i + 1], startingHere);
        }
        return out;
    }

    /** The largest left[k - 1] + right[k] over every cut k, 1 <= k < n. Both arrays must have the same length of at least 2. */
    public static long bestAtCut(long[] left, long[] right) {
        Objects.requireNonNull(left, "left");
        Objects.requireNonNull(right, "right");
        if (left.length != right.length || left.length < 2) throw new IllegalArgumentException("need two equal arrays of length 2 or more");
        long best = Long.MIN_VALUE;
        for (int k = 1; k < left.length; k++) best = Math.max(best, left[k - 1] + right[k]);
        return best;
    }

    /** The smallest cut k, 1 <= k < n, where left[k - 1] + right[k] reaches the best value. */
    public static int bestCut(long[] left, long[] right) {
        long best = bestAtCut(left, right);
        for (int k = 1; k < left.length; k++) if (left[k - 1] + right[k] == best) return k;
        throw new AssertionError("a best cut always exists");
    }

    /** The largest total of two non-overlapping non-empty contiguous runs, one on each side of some cut. */
    public static long bestTwoSubarrays(int[] a) {
        Objects.requireNonNull(a, "a");
        return bestAtCut(prefixBestSubarray(a), suffixBestSubarray(a));
    }

    /** The smallest cut that reaches the best total of the two runs. */
    public static int bestTwoSubarraysCut(int[] a) {
        Objects.requireNonNull(a, "a");
        return bestCut(prefixBestSubarray(a), suffixBestSubarray(a));
    }
}
```

## Cost and limits

Each array costs O(n) time and O(n) space, and the combining pass is O(n). When a side keeps a chosen set, a heap on each side costs O(n log n). The arrays are stale after any edit to the input. Sides that depend on each other, or a cut that is not free to move, are outside this guide.

![Diagram: the pattern](../11-prefix-sum-and-difference-arrays/diagrams/splitpoint-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Pick a cut"] --> B
 B["Best value of the left side"] --> C
 C["Best value of the right side"] --> D
 D["Combine at the cut"] --> E
 E["Keep the best over all cuts"]
```

</details>


## Where it is used

The lesson [Prefix-Suffix Combination](../11-prefix-sum-and-difference-arrays/notes/18-prefix-suffix-combination.md) walks the proof, the contract and the mistakes, and practices the template on problems 1013, 2100 and 2163. The previous lesson, [Prefix Minimum / Maximum](../11-prefix-sum-and-difference-arrays/notes/17-prefix-minimum-maximum.md), builds the extreme arrays that this one combines.

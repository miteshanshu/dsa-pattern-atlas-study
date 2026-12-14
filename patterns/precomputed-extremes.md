# Precomputed Extremes

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Build the running maximum or minimum from the left, from the right, or both, so that a question about everything before a position or everything after it is read from one cell. Each cell is the better of the cell before it and the new element, so by induction it is the extreme of its prefix, and the same pass from the right gives the suffix. A sum can be taken apart by subtraction, but a maximum or a minimum cannot, so these arrays answer prefix and suffix questions and not arbitrary middle ranges. Typical uses compare one side with the other, such as a left maximum against a right minimum for a valid cut, or take the smallest value on each side of a peak. This is the extreme form of the sums in [Prefix Sum Precomputation](prefix-sum-precomputation.md), and it differs from [Prefix-Suffix Maximum](prefix-suffix-maximum.md), which retains the two summaries a column needs for a different task.

## Recognition clues, uses and preconditions

Choose this when each position needs a largest or smallest value from everything before it or after it, and the array does not change between questions. The words "smallest on the left", "best earlier partner", "largest so far" and "every left value is at most every right value" point here. When the earlier partner is read once and in order, a single running value replaces the array. A task about an arbitrary middle range, or one that edits the array, needs another structure.

## Implementation contract

The lesson's class rejects a null array, and an empty array gives an empty result. Each builder returns an array of the same length, with the first cell equal to the first element, or the last cell equal to the last element for the suffix. Values are kept in `int`, and the class never subtracts two cells. The template below is the minimal shape to adapt.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
/** Template: running maximum and minimum from either end, so a column reads both sides in one cell each. */
public final class PrecomputedExtremesTemplate {
    private PrecomputedExtremesTemplate() { }

    /** out[i] is the largest of a[0..i]. */
    public static int[] prefixMax(int[] a) {
        int[] out = new int[a.length];
        for (int i = 0; i < a.length; i++) out[i] = i == 0 ? a[0] : Math.max(out[i - 1], a[i]);
        return out;
    }

    /** out[i] is the smallest of a[0..i]. */
    public static int[] prefixMin(int[] a) {
        int[] out = new int[a.length];
        for (int i = 0; i < a.length; i++) out[i] = i == 0 ? a[0] : Math.min(out[i - 1], a[i]);
        return out;
    }

    /** out[i] is the largest of a[i..n-1]. */
    public static int[] suffixMax(int[] a) {
        int n = a.length;
        int[] out = new int[n];
        for (int i = n - 1; i >= 0; i--) out[i] = i == n - 1 ? a[i] : Math.max(out[i + 1], a[i]);
        return out;
    }

    /** out[i] is the smallest of a[i..n-1]. */
    public static int[] suffixMin(int[] a) {
        int n = a.length;
        int[] out = new int[n];
        for (int i = n - 1; i >= 0; i--) out[i] = i == n - 1 ? a[i] : Math.min(out[i + 1], a[i]);
        return out;
    }

    /** The smallest left length k, 1 <= k < n, where every element of a[0..k-1] is at most every element of a[k..n-1]; -1 if none. */
    public static int smallestSplit(int[] a) {
        if (a.length < 2) return -1;
        int[] leftMax = prefixMax(a);
        int[] rightMin = suffixMin(a);
        for (int k = 1; k < a.length; k++) if (leftMax[k - 1] <= rightMin[k]) return k;
        return -1;
    }
}
```

## Cost and limits

Each array costs O(n) time and O(n) space, and each read is O(1). A running value reads each partner once and uses O(1) space. The arrays are stale after any edit to the input. A middle range needs a structure such as a sparse table, which this guide does not cover.

![Diagram: the pattern](../11-prefix-sum-and-difference-arrays/diagrams/prefixextreme-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Say what each side must know"] --> B
 B["Build the extreme from each end"] --> C
 C["Read both sides at one position"] --> D
 D["Compare or combine the two cells"]
```

</details>


## Where it is used

The lesson [Prefix Minimum / Maximum](../11-prefix-sum-and-difference-arrays/notes/17-prefix-minimum-maximum.md) walks the proof, the contract and the mistakes, and practices the template on problems 2908, 1014 and 915. The chapter's [1D Prefix Sum lesson](../11-prefix-sum-and-difference-arrays/notes/01-1d-prefix-sum.md) is the sum form of the same pass.

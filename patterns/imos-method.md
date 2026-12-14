# Difference Array / Imos Method

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Write each inclusive range update as two marks on an array with one spare cell: `+delta` at the start `l` and `-delta` at `r + 1`. After the batch, one running sum recovers the value at every point, because the sum of the marks up to `i` counts exactly the updates whose range covers `i`: coefficient `1` inside the range, `0` before it, and `1 - 1 = 0` past it. The Imos method is this idea used as a problem-solving tool: choose the axis the answer lives on, turn every fact into an inclusive range, and read a count, a minimum or a maximum from one sweep. On a circle, a range that wraps splits into two ordinary ranges. This is the general form of [Range Update + Final Prefix Sum](range-update-final-prefix.md), and its two-dimensional form is [Rectangle Updates + 2D Prefix Sum](rectangle-updates-2d-prefix.md).

## Recognition clues, uses and preconditions

Choose this when many inclusive ranges land on one axis and the answers are needed only after all of them are known: a coverage count, the busiest point, the cheapest target. The axis need not be the input array; it can be target sums or rotation indices. The updates must be additive, so the stop mark can undo the start mark with a subtraction. A task that reads between updates, or updates by an operation without an inverse, does not batch this way.

## Implementation contract

The lesson's class rejects a null array, a null or ragged update, an inverted range, a negative length and a stop mark outside the marks array before writing. An empty batch returns zeros. Marks and sums are kept in `long`, and the marks array has one spare cell so a range ending at the last point still has a home for its stop mark. The template below is the minimal shape to adapt.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
/** Template: mark every inclusive range update on a difference array, then read answers from one running prefix. */
public final class ImosTemplate {
    private ImosTemplate() { }

    /** Marks +delta on the inclusive range [l, r]; diff has one spare cell, so diff.length > r + 1. */
    public static void addRange(long[] diff, int l, int r, long delta) {
        diff[l] += delta;
        diff[r + 1] -= delta;
    }

    /** Marks +delta on the inclusive cyclic range [l, r] of a circle with diff.length - 1 points. */
    public static void addCyclic(long[] diff, int l, int r, long delta) {
        if (l <= r) {
            addRange(diff, l, r, delta);
        } else {
            addRange(diff, l, diff.length - 2, delta);
            addRange(diff, 0, r, delta);
        }
    }

    /** The running prefix values, one per point of the line, dropping the spare cell. */
    public static long[] sweep(long[] diff) {
        long[] values = new long[diff.length - 1];
        long run = 0;
        for (int i = 0; i < values.length; i++) {
            run += diff[i];
            values[i] = run;
        }
        return values;
    }

    /** The values after applying each inclusive update [l, r, delta] to a zero line of n points. */
    public static long[] applyUpdates(int n, int[][] updates) {
        long[] diff = new long[n + 1];
        for (int[] u : updates) addRange(diff, u[0], u[1], u[2]);
        return sweep(diff);
    }

    /** How many points are covered by at least one of the given inclusive intervals. */
    public static int coveredCount(int n, int[][] intervals) {
        long[] diff = new long[n + 1];
        for (int[] iv : intervals) addRange(diff, iv[0], iv[1], 1);
        int count = 0;
        long run = 0;
        for (int i = 0; i < n; i++) {
            run += diff[i];
            if (run > 0) count++;
        }
        return count;
    }
}
```

## Cost and limits

The batch is O(1) per update, the sweep is one O(axis length) pass, and the space is O(axis length). The marks are stale between updates, so reads that interleave with updates need a dynamic structure with its own contract. When the axis itself is huge and sparse, the marks need coordinate compression, which this guide does not cover.

![Diagram: the pattern](../11-prefix-sum-and-difference-arrays/diagrams/imos-method-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose the axis the answer lives on"] --> B
 B["Two marks per inclusive range"] --> C
 C["Split a wrapped range once"] --> D
 D["One sweep, then read the answer"]
```

</details>

## Where it is used

The lesson [Range Addition Problems](../11-prefix-sum-and-difference-arrays/notes/15-range-addition-problems.md) walks the proof, the contract and the mistakes, and practices the template on problems 2848, 1674 and 798. The chapter's [Difference Array lesson](../11-prefix-sum-and-difference-arrays/notes/13-difference-array.md) is the earlier batch form with its own guide, and the [2D Difference Array lesson](../11-prefix-sum-and-difference-arrays/notes/14-2d-difference-array.md) is the rectangle form.

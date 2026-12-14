# Range Update + Final Prefix Sum

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Batch every inclusive range update into two cells of a marks array of length `n + 1`: `diff[l] += delta` where the update starts, `diff[r + 1] -= delta` just past where it stops. After the batch, one prefix walk recovers every value, because the running total at index `i` has collected the start of exactly the updates that cover `i`. This is the mirror image of [prefix cancellation](prefix-sum.md): that shape answers many reads over an array that never changes, and this one applies many updates before a single read. The chapter's [Prefix Difference guide](prefix-difference.md) teaches the sibling form for range-sum reads.

## Recognition clues, uses and preconditions

Choose this when many inclusive range updates land on one array and the values are needed only after the updates are known: a final array, a per-index coverage count, a feasibility check on coverage, or a placement decided by coverage frequencies. The updates must be additive, so the end mark can undo the start mark with a subtraction. A task that reads between updates, or updates by an operation without an inverse, does not batch this way.

## Implementation contract

The lesson's class rejects a null batch, a null or ragged update row, a negative length and an update outside the array before writing any mark. An empty batch returns zeros. Marks and running totals are kept in `long`, the marks array has `n + 1` cells so an update reaching the last index still finds a home for its end mark, and the class retains no reference to the caller's input. The template below is the minimal shape to adapt.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
/** Template: batch every inclusive range update into two cells, then rebuild every value with one prefix walk. */
public final class RangeUpdateTemplate {
    private RangeUpdateTemplate() { }

    /** The array of length n after each update [l, r, delta], applied in O(1) per update and O(n) once. */
    public static long[] applyUpdates(int n, int[][] updates) {
        long[] diff = new long[n + 1];
        for (int[] u : updates) {
            diff[u[0]] += u[2];
            diff[u[1] + 1] -= u[2];
        }
        long[] result = new long[n];
        long run = 0;
        for (int i = 0; i < n; i++) {
            run += diff[i];
            result[i] = run;
        }
        return result;
    }
}
```

## Cost and limits

The batch is O(1) per update, the rebuild is one O(n) walk, and the space is O(n) for the marks. Coverage questions such as problems 1893 and 3355 add one scan; the placement question of problem 1589 adds a sort, which dominates at O(n log n). The marks are stale between updates, so reads that interleave with updates need a dynamic structure with its own contract.

![Diagram: the pattern](../11-prefix-sum-and-difference-arrays/diagrams/range-update-final-prefix-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Batch every update into two cells"] --> B
 B["No reads until the batch ends"] --> C
 C["One prefix walk rebuilds every value"] --> D
 D["O(1) per update, O(n) once"]
```

</details>


## Where it is used

The lesson [Difference Array](../11-prefix-sum-and-difference-arrays/notes/13-difference-array.md) walks the proof, the contract and the mistakes, and practices the template on problems 1893, 3355 and 1589. The [2D prefix lesson](../11-prefix-sum-and-difference-arrays/notes/12-2d-prefix-sum.md) of the same chapter is the neighboring static-table shape with its own guide.

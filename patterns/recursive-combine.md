# Recursive Combine

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Join the answers of the parts into the answer of the whole. The combine must see all of both answers, since an answer that is left out is lost. For sorted answers the merge takes the smaller front item until both sides are empty, and the rest of a side that is not empty is already in order. A combine can also count the pairs that cross the cut, as in the count of inversions. The guides [Recursive Split](recursive-split.md) and [Recursive Solve](recursive-solve.md) cover the other two steps.

## Recognition clues, uses and preconditions

Choose this when the answers of the parts can be joined without looking at the items again. The preconditions are answers that have a known form, such as two sorted arrays, and a rule that makes the answer for the whole from them. A merge needs the inputs to be sorted, and the template does not check that.

## Implementation contract

The template has `merge(left, right)`, which returns the merged values, the comparisons and the cross inversions. On equal values the left one goes first, so the merge is stable. A missing array throws `IllegalArgumentException`.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
/** Template: the combine step. Two sorted arrays are merged into one. On equal values the left one goes first, so the merge is stable. The count of cross inversions is the number of pairs where a left value is larger than a right value. */
public final class CombineTemplate {
    private CombineTemplate() { }

    /** The merged array, the comparisons made, and the cross inversions. */
    public record Merged(int[] values, long comparisons, long crossInversions) { }

    public static Merged merge(int[] left, int[] right) {
        if (left == null || right == null) throw new IllegalArgumentException("both arrays are required");
        int[] out = new int[left.length + right.length];
        int i = 0, j = 0, k = 0;
        long comparisons = 0, cross = 0;
        while (i < left.length && j < right.length) {
            comparisons++;
            if (left[i] <= right[j]) {
                out[k++] = left[i++];
            } else {
                cross += left.length - i;
                out[k++] = right[j++];
            }
        }
        while (i < left.length) out[k++] = left[i++];
        while (j < right.length) out[k++] = right[j++];
        return new Merged(out, comparisons, cross);
    }
}
```

## Cost and limits

A merge writes every item once and makes at most one comparison for each item that it writes, minus one. The levels of a recursion by halves merge at most n items each, so the comparisons are at most n times the ceiling of log2 of n. A combine that forgets the tail of the longer side loses items, and a combine that is not stable breaks a sort of records.

![Diagram: the pattern](../12-recursion/diagrams/recursive-combine-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two answers of the parts"] --> B
 B["Take the smaller front item"] --> C
 C["Left first on equal values"] --> D
 D["Copy the rest of the side left"] --> E
 E["Count the pairs that cross"]
```

</details>

## Where it is used

The lesson [Divide and Conquer Recursion](../12-recursion/notes/20-divide-and-conquer-recursion.md) uses the merge for the sort and the count of inversions. Problems 617, 241 and 321 combine by making a node with a sum, by applying an operator to every pair of answers, and by a merge that compares the rest of both sides.

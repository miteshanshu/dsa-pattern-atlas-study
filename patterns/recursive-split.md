# Recursive Split

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Cut a problem into parts that together cover it exactly, with no gap and no overlap, where every part is smaller than the problem. The recursion on the parts is then correct because each item of the problem belongs to exactly one part, and it stops because a part is always smaller. The guides [Recursive Solve](recursive-solve.md) and [Recursive Combine](recursive-combine.md) cover the other two steps of a divide and conquer recursion, and [Divide and Conquer Analysis](divide-and-conquer-analysis.md) covers the cost.

## Recognition clues, uses and preconditions

Choose this when a problem on a range, a tree or a text can be cut at a point so that the parts are problems of the same kind. The cut can be the middle of a range, the children of a node, every operator of an expression, or a choice of how many items come from each source. The preconditions are that the parts cover the problem, that each is smaller, and that a problem too small to cut has a direct answer.

## Implementation contract

The template has `midpoint(lo, hi)` for a range of at least 2 items, `bounds(n, parts)` for parts of near equal size, and `coversExactly(n, bounds)` to check that a list of boundaries covers 0 to n. A range of fewer than 2 items, or parts outside 1 to n, throws `IllegalArgumentException`.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
/** Template: the split step. A range of n items is cut into contiguous parts that cover it exactly, with no gap and no overlap, and whose sizes differ by at most 1. */
public final class SplitTemplate {
    private SplitTemplate() { }

    /** The middle of the range from lo (included) to hi (excluded). The range needs at least 2 items, so both halves are smaller than the range and neither is empty. */
    public static int midpoint(int lo, int hi) {
        if (lo < 0 || hi - lo < 2) throw new IllegalArgumentException("need a range of at least 2 items");
        return lo + (hi - lo) / 2;
    }

    /** The boundaries of the parts: part i is the range from bounds[i] to bounds[i + 1]. The first boundary is 0 and the last is n. The first n % parts parts get one extra item. */
    public static int[] bounds(int n, int parts) {
        if (parts < 1 || n < parts) throw new IllegalArgumentException("need 1 <= parts <= n");
        int[] b = new int[parts + 1];
        int size = n / parts, extra = n % parts;
        for (int i = 0; i < parts; i++) b[i + 1] = b[i] + size + (i < extra ? 1 : 0);
        return b;
    }

    /** True when the parts cover the range from 0 to n exactly: each part is nonempty, each starts where the one before ends, and the last ends at n. */
    public static boolean coversExactly(int n, int[] bounds) {
        if (bounds == null || bounds.length < 2 || bounds[0] != 0 || bounds[bounds.length - 1] != n) return false;
        for (int i = 0; i + 1 < bounds.length; i++) if (bounds[i + 1] <= bounds[i]) return false;
        return true;
    }
}
```

## Cost and limits

The template does O(parts) work. A split by the middle gives a depth of the ceiling of log2 of n, and a split that peels one item gives a depth of n, so the choice of the cut decides the depth. A split that makes a part as large as the problem never stops. A split that overlaps its parts counts an item twice.

![Diagram: the pattern](../12-recursion/diagrams/recursive-split-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Find the cut"] --> B
 B["Parts cover the range exactly"] --> C
 C["Each part is smaller"] --> D
 D["Check the cover in a test"]
```

</details>

## Where it is used

The lesson [Divide and Conquer Recursion](../12-recursion/notes/20-divide-and-conquer-recursion.md) uses the middle of a range. Problems 617, 241 and 321 split into the children of a node, at every operator, and by the number of digits from each array.

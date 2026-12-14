# Read-write commit: finalize output without touching unread input

[Two pointers chapter](../README.md) | [Repository](../../README.md)

## Recognition and preconditions

The signal is a stable retained subsequence or nonexpanding encoding that must reuse the original array. The input prefix already consumed must contain all information needed to finalize the next output. A returned length says which prefix is meaningful. The words in place alone are not enough: arbitrary permutations and expanding transforms may need different algorithms.

The invariant has three parts: output[0, write) equals the required result of original input [0, read); write <= read; and original input [read, n) is unchanged. Forgetting the third part allows a short but destructive implementation. The [main lesson](../notes/02-same-direction-two-pointers.md) derives stable filtering and capped runs. The exact standalone template below specializes the keep predicate to removal of one integer value.

## Template reasoning and dry run

Set write=0, scan read from 0 to n-1. On a rejected value leave write unchanged. On a retained value copy from read to write and advance write. Advance read regardless. Since the destination is no later than the source, only already-consumed cells change. Every retained item is appended in encounter order, proving stability. The number of unread cells decreases each iteration, proving termination.

On [7, 4, 7, 5], remove 7. At read 0 skip, write 0. At read 1 copy 4 to slot 0, write 1. At read 2 skip, write 1. At read 3 copy 5 to slot 1, write 2. Return 2 and inspect only [4, 5]. The physical tail can contain [7, 5]; clearing it is neither required nor free. A different contract such as moving zeroes must explicitly fill or otherwise maintain its tail.

The scan costs O(n) time, O(1) auxiliary space and O(1) return storage. A separate output baseline costs O(n) time with O(n) output and temporary storage. Repeated suffix deletion is O(n squared) worst case. A predicate that scans prior data adds its own cost; the loop skeleton does not make that predicate constant time.

## Variants and failure conditions

Sorted k-capping compares with the committed item k positions back, not the original read offset. k=0 is handled separately. A prior sortedness check rejects unsorted input before mutation. Whole-run compression first consumes the run, then emits at most that many cells. These variants share safe overwrite, but have different keep/emit rules.

A same-direction merge from two independent inputs has two readers and may require separate output. Backward merge into spare suffix capacity has a finalized suffix, not this prefix invariant. Expanding x to xx may require right-to-left traversal. Unsorted global duplicate removal needs counts or another ordering rule. Stable filtering does not preserve discarded values in a partitioned suffix.

## Checks, practice and revision

The standalone template passes 30000 independent local filter queries. The core adds exhaustive small arrays and full-int values. Null rejects, empty returns 0, and the input intentionally changes. See Easy [27](../solutions/remove-27.md) for the exact judge contract and Medium [443](../solutions/compress-443.md) for whole-run emission. Hard [76](../solutions/window-76.md) is a boundary-state contrast, not this template.

Before choosing it, state what original prefix each output represents, why the keep decision is final, where the next write lands, and what the caller may inspect afterward. Return to the [state comparison](../comparisons/forward-state-contracts.md) when the gap instead represents a live candidate.

## Visual contract

![Diagram: read-write-commit](../diagrams/read-write-commit.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A{More input?} -->|No| F[Return write]
 A -->|Yes| B{Keep value?}
 B -->|Yes| C[Copy to write]
 C --> D[Advance write]
 B -->|No| E[Advance read]
 D --> E
 E --> A
```

</details>

[Editable diagram file](../diagrams/read-write-commit.mmd)

## Template implementation

```java
public final class StableReadWrite {
    private StableReadWrite() {}
    public static int remove(int[] values, int removed) {
        java.util.Objects.requireNonNull(values, "values");
        int write = 0;
        for (int read = 0; read < values.length; read++)
            if (values[read] != removed) values[write++] = values[read];
        return write;
    }
}
```

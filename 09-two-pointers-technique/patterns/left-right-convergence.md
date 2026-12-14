# The gap shrinks because an endpoint has finished its job

[Two pointers chapter](../README.md) | [Repository](../../README.md)

The recognition clue is not simply two indices in a loop. I need a statement about a whole region that becomes unnecessary after one decision. Opposite-end positions may form a symmetric pair, or the two endpoints may bound every remaining candidate pair.

## Preconditions before the template

For a symmetric transform, prove that writing the two ends does not destroy any still-needed value. A temporary variable makes an in-place swap safe. For sorted-pair search, require nondecreasing values and distinct indices. For a container, require nonnegative heights and preserve original positions. The [main note](../notes/01-opposite-direction-two-pointers.md) proves these cases separately.

## A concrete template

The separately compiled template returns any sorted pair whose sum equals a long target. It rejects null and unsorted arrays, returns null for no witness, and never mutates the input. Each retirement rules out all remaining pairs using that endpoint. The gap strictly decreases, so the scan and validation take O(n) time and O(1) extra space. This is a usable specialization, not a callback shell that hides the proof.

[Exact template source](../templates/SortedPairConvergence.java) is compiled independently from the repository package. The packaged core has the same contract. An independent template harness passes 30000 random sorted-array queries, checks existence and witness validity, and covers a full-int sum boundary.

## Dry run and failure conditions

On [2, 5, 6, 8, 11, 15, 21], target 14, endpoint sums are 23, 17, 13, 16, 13, 14. The movements are right, right, left, right, left, then return indices 2, 3. The [ledger](../worked-examples/convergence-ledger.md) records why each retired row or column cannot contain an answer.

On unsorted [3, 2, 4], the same movements miss 2+4. Sorting can be an option when values rather than original positions are the output, but sorting cost and index preservation must be stated. For an unsorted streaming pair query, the earlier [complement-lookup lesson](../../08-hashing/notes/05-two-sum.md) is a different fit. If the task counts contiguous ranges, compare a prefix-frequency or sliding-window argument rather than treating the two endpoints as an arbitrary pair.

## Variants and revision

After a fixed outer choice, a suffix may support the same pair elimination. That explains a route toward 3 Sum, but it adds an outer loop, deduplication and wider arithmetic. It does not make that later source row complete. Exact palindrome checks can move both ends because a successful comparison settles both positions, which is not the same as skipping an unsuccessful pair-sum probe. The [practice route](../problem-sets/convergence-practice.md) provides transfer problems and hints.

Before reusing the shape, name the unresolved candidates, prove the retirement, identify a decreasing measure, account for validation and output, and state when the proof fails. There is no generic rule to move the smaller value in every two-pointer problem.

## Visual contract

![Diagram: left-right-convergence](../diagrams/left-right-convergence.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Validate sorted input] --> B[Start at opposite ends]
 B --> C{Two indices remain?}
 C -->|No| D[No witness]
 C -->|Yes| E{Compare long sum}
 E -->|Equal| F[Return indices]
 E -->|Below| G[Retire left row]
 E -->|Above| H[Retire right column]
 G --> C
 H --> C
```

</details>

[Editable diagram](../diagrams/left-right-convergence.mmd)

## Template implementation

This exact method comes from the packaged core. The linked standalone class includes the Pair record and sortedness validation used by this method and is independently compiled and checked.

```java
public static Pair sortedPair(int[] values, long target) {
        requireSorted(values);
        int left = 0, right = values.length - 1;
        while (left < right) {
            long sum = (long) values[left] + values[right];
            if (sum == target) return new Pair(left, right);
            if (sum < target) left++;
            else right--;
        }
        return null;
    }
```

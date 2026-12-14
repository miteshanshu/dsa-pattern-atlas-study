# Count a sorted cross-half suffix

[Count Inversions](../notes/14-count-inversions.md) | [Sorting chapter](../README.md) | [Root](../../README.md)

## The batch comes from order, not arithmetic luck

At the beginning of a merge, both halves are sorted. The unconsumed left suffix contains values from the earlier original interval, and the unconsumed right suffix contains values from the later original interval. If rightValue < leftValue, every unconsumed left value exceeds rightValue. One comparison proves mid-left original pairs. Take the right value once and add that batch once.

![Diagram: strict-cross-inversion-batches](../diagrams/strict-cross-inversion-batches.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted left: 1, 4, 4<br/>Sorted right: 2, 4"] --> B["Take left 1<br/>No smaller right value"]
 B --> C["Right 2 beats left suffix 4, 4<br/>Add two original pairs"]
 C --> D["Equal 4 values choose left<br/>Add zero for ties"]
```

</details>

The recursive contract is two-part: return the exact inversion count within the input interval and leave its working values sorted. A count alone is insufficient for the parent. Sorted output alone loses the answer. The three disjoint pair classes, left-only, right-only and cross, give the induction step. Singleton and empty intervals are sorted and have no inversions, giving the base case.

## State what has already been counted

During a merge, the produced prefix is sorted. Every cross pair whose right occurrence has already been selected is counted exactly when that occurrence won against the remaining left suffix. If a left occurrence was selected earlier, it was no greater than the then-current right value; sorted right order ensures it cannot form a missed inversion with a later right value. The unconsumed suffixes retain their own sorted order.

A tie chooses left. This excludes equality and ensures the selected left occurrence cannot be smaller than a right value previously moved ahead of it. In the per-origin variant, the number of right occurrences already moved is the selected left occurrence's contribution from this split. Their original positions were later even though the working merge has moved them.

For [2, 2] on the left and [1, 2] on the right, the first right value contributes two. All later equal comparisons contribute zero. The answer is two, not four. Replacing strict comparison with <= in the right-win condition silently changes the problem to non-strict pairs.

## Preconditions and failure conditions

The original index split must remain identifiable as two intervals. Sorting the entire input before recursion does not preserve the original inversion question. The halves must be sorted under the same value order used by the count. A grouping rule valid for greater-than does not automatically work for a nonlinear relation or a relation involving absolute distance.

For scaled reverse pairs, a negative value can be greater than twice another value even when the normal merge order selects the left value. Count with a separate monotone frontier over the sorted halves before merging. For a condition with no monotone cross-half boundary, sorting alone does not justify a linear counting pass.

## Template implementation

This exact helper is compiled in the linked class. It receives owned working and scratch arrays. A null batches list disables diagnostic suffix retention. The boxed helper only copies evidence for a requested trace.

```java
private static long mergeCount(int[] a, int[] temp, int lo, int hi,
                                   List<Batch> batches, long[] total) {
        if (hi - lo < 2) return 0;
        int mid = lo + (hi - lo) / 2;
        long count = mergeCount(a, temp, lo, mid, batches, total)
                   + mergeCount(a, temp, mid, hi, batches, total);
        int left = lo, right = mid, out = lo;
        while (left < mid && right < hi) {
            if (a[left] <= a[right]) {
                // Taking the left equal value excludes ties from strict inversion counts.
                temp[out++] = a[left++];
            } else {
                long added = mid - left;
                count += added;
                total[0] += added;
                if (batches != null) batches.add(new Batch(lo, mid, hi, left, a[right],
                    boxed(a, left, mid), added, total[0]));
                temp[out++] = a[right++];
            }
        }
        while (left < mid) temp[out++] = a[left++];
        while (right < hi) temp[out++] = a[right++];
        System.arraycopy(temp, lo, a, lo, hi - lo);
        return count;
    }
```

## Implementation and alternatives

The [compiled implementation](../src/main/java/atlas/sorting/InversionCounter.java) uses half-open indices and a reusable scratch array. The main note includes the entire class and its input/ownership contract. The [compiled ledger](../../worked-examples/inversion-batches-ledger.md) shows each batch rather than inventing pair identities from working indices. O(n) work per depth across O(log(n+1)) depths yields the fast bound; copied explanatory suffixes have a separate quadratic bound.

Brute force is preferable for a tiny oracle or when every actual pair must be listed, since output itself can be quadratic. A frequency tree is an alternative for online prefix counts when its value-order prerequisites and compression are handled. It is not required to run after merge sort. To test recognition, describe which invariant supplies the batch size and which input requirement prevents a tempting alternative from working. Then try the [practice route](../problem-sets/inversion-practice.md).

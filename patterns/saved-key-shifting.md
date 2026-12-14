# Element Shifting with a Saved Key

To insert into an ordered array region, I first save the new key. Then I copy the larger predecessors one position right, from right to left. The saved key fills the last gap. This is the second exact source mapping for [Insertion Sort](../07-sorting-algorithms/notes/03-insertion-sort.md).

[Repository](../README.md) · [Sorting chapter](../07-sorting-algorithms/README.md) · [Sorted prefix](incremental-sorted-prefix.md) · [Pass ledger](../worked-examples/insertion-gap-ledger.md)

## What shifting solves

A new value cannot overwrite a predecessor that must remain in the result. Adjacent swaps preserve every value but repeatedly move the key. Saving the key once lets predecessor values move independently. For d > 0 moved predecessors, shifting needs d+1 array-slot writes. Repeated pair swaps need 2d slot writes. A local temporary assignment is a separate kind of operation, not a third array write.

This technique requires writable slots through the insertion region's end. In the sorter, the next key already occupies that last slot, so saving it creates the space logically. In a growing container, inserting an additional external value first requires spare capacity or new allocation. An array is not infinitely expandable just because a gap algorithm is available.

![Diagram: insertion reasoning](../diagrams/saved-key-shifting.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Array: 2a, 3, 4, 2b"] --> B["Save 2b outside array<br/>Hole at 3"]
 B --> C["Copy index 2 to 3<br/>2a, 3, HOLE, 4"]
 C --> D["Copy index 1 to 2<br/>2a, HOLE, 3, 4"]
 D --> E["2a is not greater than 2b<br/>Stop shifting"]
 E --> F["Place saved 2b at 1<br/>2a, 2b, 3, 4"]
 B -.-> G["Key plus non-hole slots<br/>preserves all occurrences"]
```

</details>

## Template implementation and invariant

Before moving any slot, copy the next key into a local variable. Maintain hole as the index that will receive the next value. If its left predecessor is greater than key, copy that predecessor into hole and decrease hole. The shifted values form an ordered suffix, all greater than key. Values before the hole remain ordered. The saved key plus all slots except hole preserve the original consumed occurrences.

The raw array can contain duplicates temporarily. With [2a, 3, 4, 2b], save 2b. Copy 4 from 2 to 3, leaving a logical hole at 2. Copy 3 from 1 to 2, leaving a hole at 1. The array now reads [2a, 3, 3, 4], but one 3 is merely the hole's stale contents. Put 2b at 1 to produce [2a, 2b, 3, 4]. No integer value is reserved as an empty marker.

```java
public static int insertNext(int[] values, int nextIndex) {
    int key = values[nextIndex];
    int hole = nextIndex;
    while (hole > 0 && values[hole - 1] > key) {
        values[hole] = values[hole - 1];
        hole--;
    }
    if (hole != nextIndex) values[hole] = key;
    return hole;
}
```

The template assumes values is nonnull, nextIndex is a valid index, and values [0..nextIndex) is sorted. It inserts exactly that next key and returns its new index. It does not sort an arbitrary earlier region by itself. See [the library](../07-sorting-algorithms/src/main/java/atlas/sorting/PrefixInsertion.java) for the complete sorting contract and validation.

## Why ties and bounds matter

Test hole>0 before reading its predecessor. Otherwise a key smaller than every earlier value can access index-1. Use a short-circuit condition or an explicit branch. Save key before the first copy, because the first shift overwrites its original slot. Decrease hole after every copy so the loop progresses and eventually reaches a boundary or a not-greater predecessor.

Shift strictly greater keys, not greater-or-equal keys. Equal identities then never cross. Binary insertion must find the first greater predecessor boundary for the same reason. A lower bound before equals may produce numerically sorted ints but break stability for records.

Copying from left to right does not open the same gap. In [2, 3, 4], writing slot 1 from 0 then slot 2 from 1 would repeat 2 and destroy 3. The rightmost-first direction protects every source until it is copied. System.arraycopy can perform an overlap-safe range move, but a single API call still represents linear movement and does not make insertion constant time.

## Complexity and ownership

One insertion uses O(d+1) time and O(1) auxiliary state, where d is the number of predecessors moved. The loop compares at most d+1 keys and at least d; it does not compare a key at index-1. A stationary insertion writes nothing in this implementation. Across the sorter, d sums to the original strict inversion count I. Total writes are I+M for moving-key pass count M. Compare signed int values directly to avoid subtraction overflow.

The array is mutated in place. A caller wanting preservation must clone it and count that O(n) storage. Retaining every before/after state adds O(n^2) output over all passes. Trace is a teaching facility with a bound, not evidence that ordinary insertion needs quadratic space. The [ledger](../worked-examples/insertion-gap-ledger.md) stores snapshots rather than pretending they are free.

Linked lists use a different representation. They can link one node after a known predecessor in constant pointer updates, but locating that predecessor can take linear time. [Insertion Sort List](../solutions/insertion-sort-list-stable-147.md) makes this distinction explicit. [Merge Sorted Array](../solutions/merge-sorted-array-backward-88.md) has spare slots and two ordered runs, so backward output avoids repeated shifts entirely.

## Variants and revision

Adjacent exchange is easier to visualize when every transient array must remain a complete permutation. Saved-key shifting reduces repeated movement of that key. Binary insertion changes how the boundary is found, not how the gap is opened. A sentinel can remove a repeated bounds test only after its invariant is actually proved. A distant minimum swap can break stability, so this lesson keeps explicit bounds instead.

Common bugs are losing the saved key, using a data sentinel, crossing equal keys, reading a negative index, shifting in the wrong direction and calling an overlapping range copy constant-time. Before revising, show which slot is logically inactive and where its missing occurrence lives. Explain why the final placement restores both order and the complete multiset. [Practice hints](../problem-sets/insertion-sort-practice.md) test when the same movement idea fits and when to reject it.

# Bounded displacement creates a complete candidate frontier

[Sorting chapter](../README.md) | [Repository root](../../README.md)

## The clue is a numeric promise about positions

When every element is at most k positions from its sorted destination, I do not need all remaining values before emitting the next one. I need the first k+1 still-eligible candidates. The next answer cannot be farther right without violating the promise. A min heap makes the least candidate cheap to retrieve.

![Diagram: bounded-displacement-frontier](../diagrams/bounded-displacement-frontier.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Before output position p<br/>Input through p + k is read"] --> B["Next correct value cannot start later<br/>That would exceed displacement k"]
 B --> C["It is among held candidates<br/>Remove the heap minimum"]
 C --> D["Write the next output<br/>Admit one unread value"]
 D --> E["Candidate frontier is complete again<br/>Continue, then drain"]
```

</details>

## Preconditions and failure cases

The order is ascending and the displacement promise is valid. Equal ints can share a value; the optional checker uses stable occurrence ranks to make their target positions precise. The fast method does not run that checker. A visual impression of being nearly sorted is not a proof. `3, 2, 1` with k=1 returns `2, 1, 3`, so this method is not a general sorting fallback.

## Template implementation, compiled mutation method

This exact method comes from [DisplacementHeap](../src/main/java/atlas/sorting/DisplacementHeap.java). Its helper rejects negative k and null, and computes h safely without overflowing k+1. Initialization uses repeated offers rather than a claimed linear heapify. At every output the read frontier is strictly ahead, so writing cannot destroy unread input.

```java
    public static void sortInPlace(int[] values, int k) {
        check(values, k);
        int width = width(values.length, k);
        if (width == 0) return;
        PriorityQueue<Integer> candidates = new PriorityQueue<>();
        for (int i = 0; i < width; i++) candidates.offer(values[i]);
        int read = width;
        for (int write = 0; write < values.length; write++) {
            int next = candidates.remove();
            // The read frontier is strictly beyond write, including when k is zero.
            values[write] = next;
            if (read < values.length) candidates.offer(values[read++]);
        }
    }
```

For `6, 5, 3, 2, 8, 10, 9`, k=3, first hold `2, 3, 5, 6` logically. Emit 2 and admit 8. The next minimum is 3, then 5 after admitting 10. See [all actual snapshots](../worked-examples/displacement-frontier-ledger.md). A sorted candidate view is a copy for teaching; the heap itself need not iterate in that order.

## Proof and cost

At output p, the correct next value originated no later than p+k. All positions through that boundary have been read. Earlier outputs removed exactly the smaller required values. Therefore the minimum still in the heap is the next value. One removal and one admission restore the invariant. The final drain needs no new rule.

With h=min(n,k+1), O(n log(h+1)) time and O(h) heap space, plus any returned result copy. At k=0 the scan is linear. At k>=n this is effectively a full heap sort with linear heap storage. The 48-value trace and sorted-rank promise checker have different costs; read [the complete note](../notes/12-sort-nearly-sorted-array.md) before quoting them.

## Variants and alternatives

A streaming version can retain the same bounded lookahead and emit after k+1 arrivals, but this library is array-based and does not claim a streaming API. Generic stable records need an original-index tie-break and a compatible displacement definition; this int library makes no record-stability promise. Insertion sort is often simpler for tiny local disorder. General sorting is safe when no k is known. Multiple sorted runs need their current heads rather than contiguous lookahead.

[Practice](../problem-sets/nearly-sorted-practice.md) separates direct GFG Nearly Sorted from heap warm-up 1046 and run-frontier 23. Why must admission happen before the next emission? What goes wrong if only k initial values are used? Which storage is output and which is workspace?

# Heap Boundary Ledger

![Diagram: heap-boundary-ledger](../07-sorting-algorithms/diagrams/heap-boundary-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Build: 7, 3, 4, 1, 2"] --> B["Active 4: 4, 3, 2, 1 | 7"]
 B --> C["Active 3: 3, 1, 2 | 4, 7"]
 C --> D["Active 2: 2, 1 | 3, 4, 7"]
 D --> E["Active 1: 1 | 2, 3, 4, 7"]
```

</details>

The vertical separator below is a logical boundary, not another buffer. Start with `[4,1,7,3,2]`. Relative tree indices are 0 through 4. Root 1 has children 3 and 4; root 0 has children 1 and 2.

## Construction ledger

Root 1 chooses value 3 over 2, compares 1 against 3 and swaps. State `[4,3,7,1,2]`, build comparisons 2, swaps 1. Root 0 chooses 7 over 3, compares 4 against 7 and swaps. It reaches leaf 2. Final heap `[7,3,4,1,2]`, build comparisons 4, swaps 2.

Construction makes two child comparisons and two parent comparisons, four total. Only roots 1 and 0 move. The two exchanges are enough because each moved value reaches a valid position immediately.

## Drain ledger

First exchange 7 and 2. Active 4. Compare children 3 and 4, then parent 2 with 4; exchange them. Prefix `[4,3,2,1]`, suffix `[7]`. Two repair comparisons, two exchanges including the boundary exchange.

Next exchange 4 and 1. Active 3. Choose 3 over 2 and exchange it with 1. State `[3,1,2 | 4,7]`. Two comparisons, two more exchanges.

Next exchange 3 and 2. Active 2. Only left child 1 exists, so compare 2 with 1 and stop. State `[2,1 | 3,4,7]`. One comparison, one exchange.

Finally exchange 2 and 1. Active 1. There is no child. State `[1 | 2,3,4,7]`. No repair comparison, one exchange. Total drain comparisons 5, exchanges 6.

## Check the invariant, not just the final answer

Every active child is no larger than its parent. The suffix is ascending. Every active value is no larger than its first suffix value when that suffix exists. The sorted multiset of the entire frame always equals the original input multiset. `HeapBoundaryTest` checks these properties for every frame on 3000 seeded inputs.

The [main lesson](../07-sorting-algorithms/notes/06-heap-sort.md) and [implementation](../07-sorting-algorithms/src/main/java/atlas/sorting/HeapBoundary.java) use this same larger-child tie rule and early stop. Equal children choose the left child. The rule affects the intermediate layout but not sorted correctness. Trace lists are detached and immutable; changing the input after tracing cannot rewrite history.

Now repeat the ledger for all-equal values. Repairs stop immediately but boundary exchanges still happen. Repeat for a range with sentinels outside it and explain why those sentinels never become tree children. Then compare [construction](../patterns/bottom-up-heap-construction.md) with [extraction](../patterns/shrinking-root-extraction.md).

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)

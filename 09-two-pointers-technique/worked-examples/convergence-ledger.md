# Trace the discarded candidates, not only the pointer positions

[Two pointers chapter](../README.md) | [Repository](../../README.md)

## A sorted-pair trace

Take [2, 5, 6, 8, 11, 15, 21] and target 14. Indices are zero-based. Begin left 0, right 6. Sum 23 is too large, so every pair ending at index 6 is too large while its left endpoint is still in the interval. Retire 6. At 0, 5 the sum 17 retires 5. At 0, 4 the sum 13 is too small, so no partner up to 4 can rescue index 0. Retire 0. At 1, 4 the sum 16 retires 4. At 1, 3 the sum 13 retires 1. At 2, 3 the sum 14 returns Pair(2, 3).

These are sums 23, 17, 13, 16, 13, 14. The output uses values 6 and 8. Earlier discarded positions never return. The invariant concerns all remaining candidate pairs, not only the next pair that will be visited.

## A container trace

For [1, 8, 6, 2, 5, 4, 8, 3, 7], begin at 0, 8: width 8, limiting height 1, area 8. Retire 0 because every narrower container using height 1 is no better. At 1, 8 the area is 7*7=49. The right wall 7 is shorter than 8, so retire 8. At 1, 7 area 18; at 1, 6 area 40. On that equal-height pair the implementation retires left 1. Continue 2, 6 area 24; 3, 6 area 6; 4, 6 area 10; 5, 6 area 4. Best remains 49. Different safe tie choices can visit different later pairs while returning the same optimum.

## Symmetric work

For integer array [7, 2, 9, 4], swap positions 0, 3 to get [4, 2, 9, 7]. Positions 0 and 3 are final. Swap 1, 2 to get [4, 9, 2, 7]. The unresolved interval is now empty. For [7, 2, 7], the palindrome comparisons settle 0, 2; the middle element is unconstrained. For [7, 2, 8], the first mismatch already proves false.

## Actual compiled output

Run `mvn -pl 09-two-pointers-technique -am clean verify`, then `java -cp 09-two-pointers-technique/target/classes atlas.twopointers.OppositeEndsDemo`. The real compiled run gives the sorted witness 2, 3, the reversed copy [21, 15, 11, 8, 6, 5, 2], unchanged input [2, 5, 6, 8, 11, 15, 21], palindrome true, and 49 from both container methods. [Demo source](../src/main/java/atlas/twopointers/OppositeEndsDemo.java) stays separate from the notes.

The reversed copy owns a new array. In-place reversal is a different method with an explicit mutation contract. The [main lesson](../notes/01-opposite-direction-two-pointers.md) contains the full Java class and arithmetic rules. Change a target, a duplicate or one wall height and explain the next retirement before running it. See the [practice route](../problem-sets/convergence-practice.md) for separate judged-input examples.

## Visual contract

![Diagram: convergence-ledger](../diagrams/convergence-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Pair 0 and 6: sum 23] --> B[Retire right 6]
 B --> C[Pair 0 and 5: sum 17]
 C --> D[Retire right 5]
 D --> E[Pair 0 and 4: sum 13]
 E --> F[Retire left 0]
 F --> G[Pair 1 and 4: sum 16]
 G --> H[Retire right 4]
 H --> I[Pair 1 and 3: sum 13]
 I --> J[Retire left 1]
 J --> K[Pair 2 and 3: sum 14]
```

</details>

[Editable diagram](../diagrams/convergence-ledger.mmd)

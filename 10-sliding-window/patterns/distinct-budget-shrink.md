# Keep the earliest valid suffix by removing copies

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Recognition and preconditions

At most K distinct is closed under taking subranges. Once a start is invalid at right r, it remains invalid at every later right until it is discarded: those K+1 types remain inside. Equality must mean the same thing on insertion and removal. The reusable core compares full int tokens and has nonnegative K.

## Template implementation

The exact scan implementation is in the [complete tested core](../src/main/java/atlas/window/DistinctBudgetWindow.java). Add the incoming count. While support exceeds K, decrement a [left] and advance left. Remove a map entry only when its count becomes zero. Once valid, compare the suffix length with the best and add that length to the long total.

## Invariant and proof

Before reading right, the map is exactly the positive counts of [left, right). Earlier discarded starts are permanently invalid for the right endpoints still to come. Adding a token updates exactly one count. Expiring one position subtracts exactly its token, so the map continues to describe the current range throughout repair.

Every start removed by this repair was invalid immediately before it was removed. Future extension cannot repair that same start. The loop stops at the first valid start, not a later arbitrary start. It must terminate no later than left=right+1, because the empty range has zero distinct values. Therefore the settled suffix is the longest valid range ending at right. Comparing these suffixes over all endpoints finds a global longest witness. Strict length improvement gives the earliest tie.

All starts from left through right are valid by subrange closure. Earlier starts are invalid. There are right-left+1 nonempty valid suffixes ending here. Their endpoint partitions are disjoint, so summing these lengths counts every at-most range once. This counting argument requires actual settled validity, not merely a remembered optimum length.

## Why one expiry is not this proof

For [1, 1, 2], K 1, adding 2 and removing just one 1 leaves [1, 2] invalid. The while loop removes both old 1 copies. A different [length-only algorithm](../comparisons/distinct-budget-state-contracts.md) can still recover the maximum number 2 while keeping an invalid current suffix. It has a different invariant and cannot be substituted here for traces, counts or final witnesses.

## Costs and limits

Each input position enters once and leaves at most once. With expected constant hash updates, time is O(n). Map occupancy is at most min (n, K+1) before repair, and at most K afterward. Do not compute K+1 in an int expression when K may be Integer.MAX_VALUE; the complexity formula is mathematical.

Arbitrary signed sums do not share the same invalidity permanence. Removing a positive or negative value can change a sum in either direction. For exact K, removing an element can make a valid range invalid. Use the [practice contrasts](../problem-sets/distinct-budget-practice.md) to choose the correct state instead of matching the words window and K.

## Visual explanation

![Diagram: Keep the earliest valid suffix by removing copies](../diagrams/distinct-budget-shrink.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Map exactly matches live positive counts"] --> B
 B["Add incoming copy"] --> C
 C["Too many types means left is invalid"] --> D
 D["Remove one copy and erase zero"] --> E
 E["First valid left is earliest valid left"] --> F
 F["Update best and valid-suffix count"]
```

</details>

[Editable diagram source](../diagrams/distinct-budget-shrink.mmd).

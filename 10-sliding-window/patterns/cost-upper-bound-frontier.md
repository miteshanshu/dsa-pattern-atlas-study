# The earliest feasible start is a monotone frontier

[Chapter](../README.md) | [Repository](../../README.md)

Fix one end r. For nonnegative costs and budget at least zero, define L(r) as the smallest feasible start. Include r+1, the empty interval, so L(r) always exists. Every start before L(r) is over budget; every start from L(r) through r is feasible. This is a boundary between an invalid prefix of starts and a valid suffix.

When r advances, a discarded start cannot recover. Its old excess remains and the new cost cannot lower it. Therefore L(r) never moves left. The code resumes from the previous boundary, inserts the new cost, and removes left costs until sum is within budget. It stops exactly at the first feasible start because it visits starts in order and never crosses a feasible one.

This proves both feasibility and maximality at each end. A valid current window alone would not prove the longest answer. Earliest left gives the longest feasible interval ending here, and every nonempty interval has some end. Taking the longest across ends is therefore globally correct. For equal lengths, the explicit earliest-start rule chooses the original earliest interval.

## Why the inner loop is a while

With costs [1, 1, 0, 5] and budget 2, the last expansion requires removing all four items before validity returns. A single removal leaves cost 6. A different lazy-window algorithm can sometimes return a correct length without restoring validity, but that needs a different invariant. It cannot supply these settled trace sums or counting wedges.

## Zeros and empty repair

On [0, 0, 3], budget zero, the first two zeros form a valid length-two interval. The 3 eventually forces left to r+1 and sum to zero. This empty state contributes length zero, not an invented nonempty answer. Shrinking on equality would wrongly remove the leading zeros before measuring them.

On [2, 0, 3, 1, 0, 4], budget 4, the final left is 4, not 5: [4, 6) contains zero and four and is feasible. The earlier global best [1, 5) remains length four. A settled local frontier and a global best witness are different state objects.

The [actual ledger](../worked-examples/variable-cost-window-ledger.md) records all removals and the exact best interval. The [complete core](../src/main/java/atlas/window/VariableCostWindow.java) and standalone class use this invariant. Negative costs invalidate the persistent-excess argument. No amount of swapping greater-than and greater-or-equal fixes that missing proof.

## Visual explanation

![Diagram: The earliest feasible start is a monotone frontier](../diagrams/cost-upper-bound-frontier.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["For one end: early starts invalid, later starts valid"] --> B["New nonnegative cost cannot rescue an invalid start"]
 B --> C["Resume at old left; remove while sum exceeds budget"]
 C --> D["Stop at earliest feasible start, possibly empty"]
 D --> E["Record longest for this end; retain global best separately"]
```

</details>

[Editable diagram source](../diagrams/cost-upper-bound-frontier.mmd).

# Partition, stable partition and alternation

[Arrays](../04-arrays/README.md) | [Main lesson](../04-arrays/notes/31-rearrange-by-sign-parity.md) | [Root](../README.md)

## Shared work, different required answers

All three classify values and preserve occurrences. They differ in where those values must go and which encounter orders matter. I choose using the required answer, not the fact that all three examples mention parity or signs.

### Arbitrary grouping, inward swaps

The true category must precede the false category, but neither group needs encounter order. Mutation and a consistent predicate are required. The inward implementation takes Theta(n+1) time and O(1) scalar storage. It changes the input.

### Arbitrary grouping, scan/write swaps

The selected prefix keeps encounter order as a side effect of scanning. The other group's order can change, so full stability is not promised. The method takes Theta(n+1) time and O(1) scalar storage and mutates input.

### Stable grouping, output regions

Both categories must keep encounter order. Count the true group, allocate an output array, then fill disjoint regions in read order. Time is Theta(n+1), with O(n) output storage and unchanged input. The output buffer must be allowed.

### Stable alternation, output slots

Positive-first alternation with both sign orders requires balanced nonzero signs and even length in this implementation. Fill separate even and odd destination slots. Time is Theta(n+1), with O(n) returned storage and unchanged input.

### Stable grouping, simple repeated rotations

Mutation is allowed but no output array is used. Move a later selected item to its destination while shifting the intervening block. This preserves both groups, but can take O(n^2) time with O(1) scalar workspace.

These are bounds for the specific methods taught, not universal lower bounds. Advanced stable minimum-space partition algorithms exist under stated models. No such algorithm is implemented here.

![Diagram: partition-output-decision](diagrams/partition-output-decision.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["What must output preserve?"] --> B["Only category grouping<br/>Mutation allowed"]
 B --> C["In-place binary partition<br/>Order within groups not promised"]
 A --> D["Grouping plus both encounter orders"]
 D --> E["Stable buffered partition<br/>Count category then fill regions"]
 A --> F["Positive-first alternation plus order"]
 F --> G["Check balanced nonzero signs<br/>Fill even and odd output slots"]
```

</details>

[Editable source](diagrams/partition-output-decision.mmd).

## A small input separates the grouping choices

For `[3,1,2,4]`, inward parity can return `[4,2,1,3]`. Stable parity returns `[2,4,3,1]`. Both satisfy even-before-odd grouping. Only the second preserves even sequence 2, 4 and odd sequence 3, 1. Numeric sorting would return `[1,2,3,4]`, which does not even satisfy that category grouping.

For `[1,-1,2,-2]`, scan/write negative-first returns `[-1,-2,2,1]`. Its negative subsequence stayed in order while its nonnegative sequence changed. Testing only negatives would miss this failure of full stability.

## Alternation cannot be inferred from a partition

For `[3,1,-2,-5,2,-4]`, stable positive-first alternation is `[3,-2,1,-5,2,-4]`. A stable positive-first partition is `[3,1,2,-2,-5,-4]`. The first switches category at every index. The second switches once. They answer different questions even though both preserve within-sign order.

A zero requires a policy. Negative-first grouping here treats it as nonnegative. The alternating helper rejects it. Unequal counts also need an explicit leftovers rule; rejecting is the taught contract, not an accidental limitation hidden behind array bounds.

## Why use one rather than the other?

In-place swaps avoid a new array when any valid grouping is enough. Stable buffered output is easier to prove and test when encounter order is required. Slot placement avoids an unnecessary grouping pass when final positions are already known by category. Repeated rotation is simple and saves output storage, but repeated shifts can dominate runtime. A no-mutation requirement removes every in-place option among these choices.

Read [Partitioning](../patterns/partitioning.md) for the scan/write proof and [Two Pointers](../patterns/two-pointers-boundaries.md) for why movement must settle something. See [worked boundary states](../worked-examples/partition-boundaries-and-stable-slots.md) before treating a pointer formula as a template.

## Practice and mistakes

[Easy 905](../problem-sets/parity-partition-and-sign-alternation.md) accepts arbitrary valid parity permutations; importing a third-party stable variant would change its contract. [Medium 2149](../problem-sets/parity-partition-and-sign-alternation.md) really does require stable within-sign order and positive-first alternation. Both have independent ordinary Java adapters and explicit local examples. Do not claim online acceptance from those local checks. A source name, category keyword or similar-looking loop is not enough to decide stability, zero handling or ownership.

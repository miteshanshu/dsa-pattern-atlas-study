# Dutch National Flag, decide which boundary can move

[Chapter](../README.md) | [Repository](../../README.md) | Source coverage

## The idea I need first

Three categories need three final groups, but the algorithm works with four regions. The fourth contains values I have not classified. Low, mid and high describe the borders of those facts. Their names do not explain why moving one of them is safe. The useful question is which fact became true after the current swap.

This source row maps to Low-Mid-High Pointers. The earlier [color-array note](../../04-arrays/notes/20-sort-0s-1s-and-2s.md), [shared flag guide](../../patterns/dutch-national-flag-regions.md) and [three-pointer guide](../../patterns/three-pointers-classification.md) remain unchanged. Here I extend the reasoning to a selected range, a copied full-int pivot and observable payload identity. This separate source occurrence does not complete the later Partition Array row.

## Why classify instead of sort?

For colors 0,1,2, each comparison-sort step discovers order I already know. Adjacent insertion is a correct baseline. A reverse run of twos and zeros creates quadratically many shifts, although an already ordered input takes linear work. Three counts followed by rewriting the colors is linear and simpler, with constant storage. It has two phases, so it is not the literal one-pass classification follow-up.

A count cannot recreate an item whose color is only one field. If actual records must survive, keep their references. If their original within-group order must survive too, ordinary swapping is insufficient. The [comparison](../comparisons/three-class-order-and-stability.md) separates those choices before choosing an algorithm.

## Preconditions and range ownership

Read [array traversal](../../04-arrays/notes/01-array-traversal.md), [opposite-direction pointers](01-opposite-direction-two-pointers.md) and [same-direction pointers](02-same-direction-two-pointers.md). The new [ThreeClassRanges](../src/main/java/atlas/twopointers/ThreeClassRanges.java) takes a non-null array and a valid half-open range [from,to). Only that range changes. A second reference to the array sees those writes. Empty ranges, including an empty range at the physical end, are valid. Prefix and suffix outside the range remain byte-for-byte values.

General pivot partition accepts every signed int and compares with Integer.compare. The pivot is a copied primitive value, not a mutable array position. It need not occur. The returned equal interval may be empty. Color-specific wrappers require only 0,1,2 inside the selected range. They validate all selected values before writing, so a late invalid color leaves the full array unchanged. An arbitrary value outside the selected range is allowed. The separate native 75 implementation trusts the judge domain and does not add a validation pass.

## Four regions, one decision

At each loop test, [from,low) is less than pivot, [low,mid) is equal, [mid,high] is unknown and [high+1,to) is greater. The bounds are from<=low<=mid<=high+1<=to. Initially low=mid=from and high=to-1, so all known regions are empty.

If values[mid] is low, swap it to low. When low<mid, the displaced item was a known equal. It may safely join the back of the equal group. Move both low and mid. When low==mid it is a self swap, and the same boundary moves are still valid.

If it is equal, extend only mid. If it is high, swap it with high and decrease high. Do not move mid. The incoming value came from the unknown region. It has no classification certificate yet. The [range pattern](../patterns/range-four-region-classification.md) proves each branch and the [ledger](../worked-examples/flag-unknown-ledger.md) traces real output.

## Complete standalone template

The class below compiles alone with Java 17. It assumes valid non-null input/range and returns two indices. The checked library adds validation and work counters, not a different partition proof.

The complete [template implementation](../patterns/range-four-region-classification.md#template-implementation) matches the separately compiled native source. Read its trusted preconditions before using it.

## Why this terminates in linear work

The unknown length high-mid+1 starts at to-from. Every branch removes exactly one unknown occurrence. It therefore performs exactly that many classifications. A numeric array index may be visited again after a high swap, but its new item was not previously classified. Counting repeated positions as repeated logical items is the wrong model.

The library counts one Integer.compare invocation per classification. That is not a claim of one machine instruction. Its swap-call count includes self swaps and equals the number of selected values unequal to pivot. The stable validation and color-domain scans are separate costs. Best and worst partition time are Theta(k+1), where k=to-from, with constant auxiliary space and a fixed result record. No quicksort recursion is hidden here.

## Failure cases and revision

On [1,2,0], advancing mid after swapping 2 right skips the incoming 0 and leaves [1,0,2]. Using mid<high instead of mid<=high misses the last unknown; [1,0] can remain unsorted. Retaining pivot through values[pivotIndex] is unsafe because swaps may change that cell. A copied pivot avoids it. Subtraction comparison can overflow on int extremes.

A partition is not a full sort. Around 5, [3,1,5,9,7] may retain unsorted outer groups. Equal keys occupy an interval rather than one special pivot index. All equal, no equal, missing color, empty range and full-int extremes are different boundaries worth testing. Null and invalid range throw before mutation in the checked library.

The [practice route](../problem-sets/flag-boundary-practice.md) includes Easy 905, Medium 75, stability-required Medium 2161 and Hard 41 as a deliberate non-DNF transfer. Why can low-swap advance mid? Its replacement is known equal or self. Why not high-swap? Its replacement is unknown. Why are swaps linear? Charge each classification to one item leaving the unknown region. Why not stable? A high swap can reverse equal-key payloads. For stable output choose the separate [stable scatter](../worked-examples/flag-tagged-stability.md).

![Diagram: 14 dutch national flag](../diagrams/14-dutch-national-flag.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Inspect one unknown item<br/>Choose exactly ONE case<br/>by comparison with pivot"]
 A ~~~ B
 B["CASE 1 ONLY: less than pivot<br/>swap with low<br/>advance low and mid"] --> C["Replacement was equal or self<br/>Finish this iteration"]
 C ~~~ D
 D["OR CASE 2 ONLY: equal to pivot<br/>advance mid only"] --> E["Equal interval grows by one<br/>Finish this iteration"]
 E ~~~ F
 F["OR CASE 3 ONLY: greater than pivot<br/>swap with high<br/>decrease high only"] --> G["Replacement is still unknown<br/>Leave mid for NEXT iteration"]
 G ~~~ H
 H["The boxes above are alternatives<br/>Never run all three on one item<br/>One unknown consumed per iteration<br/>Stop when mid > high"]
```

</details>

[Editable diagram](../diagrams/14-dutch-national-flag.mmd) | [SVG](../diagrams/14-dutch-national-flag.svg)

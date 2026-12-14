# Wave contracts and local repair

[Wave note](../07-sorting-algorithms/notes/16-wave-zigzag-sorting.md) | [Sorting chapter](../07-sorting-algorithms/README.md) | [Repository](../README.md)

The shared object is an array with neighboring constraints. The important differences are whether values can move, whether equality is allowed, and whether any valid result is enough. The same word 'zigzag' does not settle those details.

![Diagram: Separate contract choices](../07-sorting-algorithms/diagrams/wave-contract-choice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Choose by the actual contract"]
 space
 B["Any non-strict permutation<br/>Linear greedy swapping"]
 space
 C["Sorted and smallest lexicographic<br/>Adjacent pair construction"]
 space
 D["Strict valley-first with duplicates<br/>Reverse halves or median partition"]
 space
 E["Fixed ratings and minimum labels<br/>Two directional lower bounds"]
```

</details>

## Any non-strict wave

One adjacent-repair pass costs O(n) time and O(1) extra state. It promises neither lexicographic minimality nor stable record order.

## Sorted input with peak-first tie breaking

Swap adjacent pairs in O(n) time and O(1) state. The sorted precondition and duplicate-aware smallest-pair proof matter. See the GFG solution.

## Arbitrary input with a copying baseline

Sort a copy, then swap selected pairs. Sorting costs O(n log n); the returned array costs O(n), with library-sort workspace separate. Equality is allowed.

## Strict wave with duplicate values

Reverse sorted halves in O(n log n) time and O(n) storage. This does not meet the constant-space followup. The private-copy median alternative is expected O(n), worst O(n*n), with O(n) storage for atomic failure. A linear inner partition does not remove selection's worst case or the copy cost.

## Validate the existing order

A predicate scan costs O(n) time and O(1) state. It neither rearranges values nor proves that another routine preserved the input multiset.

## Fixed ratings and minimum candies

Two directional lower bounds cost O(n) time and O(n) storage. Ratings cannot move. The lower-bound maximum, not a swap, combines the requirements.

## How I choose

For any non-strict arrangement, sorting supplies more information than the result needs. The prefix-preserving exchange proof permits a linear repair instead. For strict duplicates, a local equality has no safe immediate destination and may indicate an impossible multiset. Rank separation is the relevant stronger structure. The exact strict matching proof is in the [main note](../07-sorting-algorithms/notes/16-wave-zigzag-sorting.md).

Sorted pair swapping is a clean baseline but should not be run on an arbitrary unsorted array and assumed correct. `[4,1,2,3]` becomes `[1,4,3,2]`, which is not peak-first. In the other direction, a valid greedy wave is not automatically the smallest lexicographic answer. On a fixed input, sorting would also lose original positional meaning.

For no-neighbor-average with distinct values, a strict wave is sufficient because an extremum is outside the interval between its neighbors. It is not necessary: `[1,2,4]` is not alternating yet 2 is not the average 2.5. A validator must check the actual contract when comparing alternative valid answers.

For Candy, a later slope can require increasing an earlier allocation. The wave exchange proof cannot be reused because the ratings do not move. The two-pass method keeps two compatible lower bounds and takes their maximum. This is a transfer exercise in recognizing when a local repair argument does not apply.

Interview checks: which outputs may mutate? Are duplicates allowed? Is the direction fixed? Does the question ask for any answer or the smallest one? Is worst-case time required? Does a copy-preserving API change the claimed space bound? [Practice](../07-sorting-algorithms/problem-sets/wave-practice.md) links each choice to its separate original solution.

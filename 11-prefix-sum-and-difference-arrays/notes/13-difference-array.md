# Difference Array

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Start with one question

Take an array of six zeros and apply three updates: add `3` to every cell from index `0` to `2`, add `1` from `1` to `4`, add `2` from `3` to `5`. Then read the final array once. The direct way walks each update's cells: the first update touches three cells, the second four, the third three, and ten thousand updates over a hundred thousand cells touch each of their cells too, whether or not anyone reads the array between updates. Nobody here reads early. The difference array stores each update in two cells and rebuilds every value with one prefix walk at the end.

Write `diff` of length `n + 1`, all zeros. An inclusive update `[l, r, delta]` lands as `diff[l] += delta` and `diff[r + 1] -= delta`: a start mark where the update begins and an end mark just past where it stops. After every update is batched, one running sum over `diff` produces the final array: the running total at index `i` has collected the start of every update that covers `i` and the end of none, so it is exactly the value of cell `i`. On the sample the marks give `diff = [3, 1, 0, -1, 0, -1, -2]`, and the running totals `3, 4, 4, 3, 3, 2` are the final array, which the [worked ledger](../worked-examples/diffarray-ledger.md) builds cell by cell.

## What the task asks

The PDF row is Difference Array, and it names the technique Range Update + Final Prefix Sum. The chapter's own [Range Sum Query lesson](02-range-sum-query.md) teaches the sibling shape, where one prefix pass answers many reads of an array that never changes; its guide [Prefix Difference](../../patterns/prefix-difference.md) is reviewed for that row. This lesson is the mirror image: many updates first, one read at the end, with its own tested template at [Range Update + Final Prefix Sum](../../patterns/range-update-final-prefix.md).

- Problem 1893 asks whether every integer in a range is covered by at least one given range. Coverage is a count of updates, so the difference array counts every range's span in two cells and one prefix walk answers the question.
- Problem 3355 asks whether an array can be decremented to zeros, where each query may lower every index in its span by one. An index can fall exactly as many times as queries cover it, so the coverage array compared against the values is the whole answer.
- Problem 1589 asks for the largest total any permutation of the array can score against a set of range requests. Each index is scored once per covering request, so the coverage frequencies decide the best placement: the largest value earns the largest frequency.

![Diagram: Difference Array](../diagrams/13-difference-array.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Each update touches two cells of diff"] --> B
 B["diff[l] += delta, diff[r+1] -= delta"] --> C
 C["After all updates: one prefix walk"] --> D
 D["value[i] = sum of diff[0..i]"] --> E
 E["Many updates, one rebuild"]
```

</details>


## Cost

The batch costs O(1) per update and one O(n) prefix walk, with O(n) space for the marks. The direct marks of the oracle cost O(length of the range) per update, so ten thousand updates over ten thousand cells move from a hundred million cell writes to twenty thousand mark writes plus one walk. Problems 3355 and 1589 then compare or sort the rebuilt array, and the sort of problem 1589 dominates at O(n log n). The direct per-index walks against which the tests check the class re-walk every range, and the [comparison page](../comparisons/diffarray-versus-direct-marks.md) sets the two shapes next to each other.

## Mistakes worth naming

- An exclusive end mark. `diff[r]` instead of `diff[r + 1]` ends the update one cell early, and every later value is short by `delta`; the mark belongs just past the last covered index.
- Reading between updates. The marks are not the array; until the prefix walk runs, `diff[i]` is the change of the running total at `i`, not the value of cell `i`. A question that mixes updates and reads needs a different structure, and the comparison page says so.
- Letting the running total overflow. Problem 3355 allows a hundred thousand queries over one index, and problem 1589 pairs frequencies with values up to 10^5; the class keeps the marks and the totals in `long`.
- Assuming every update is well formed. The class rejects a null update, a ragged update row and an update outside the array instead of writing past the marks later.
- Reaching for the marks when reads come first. If the task reads the array often and updates rarely, the prefix shapes of the earlier rows fit better; the difference array earns its keep when the updates pile up before anyone reads.

## Recognizing it in a problem

The clue is many inclusive range updates over one array, with the values needed only after the updates are known: a final array, a per-index coverage count, or a feasibility check on coverage. The words "each operation adds to a range", "how many operations cover each position" or "after all operations" point here. If reads and updates interleave, or the ranges arrive one at a time with answers due in between, the batch shape does not apply.

## Habits that keep it correct

Size the marks to `n + 1` so the end mark of an update that reaches the last cell still has a home. Apply the start and end marks of every update before any prefix walk begins. Keep the running total in `long` from the first cell. Test the boundaries on a hand-sized batch where every value is known, then trust the oracles on random batches.

## Questions to answer before moving on

1. Why does the end mark sit at `r + 1` and not at `r`?
2. After the batch but before the walk, what does `diff[i]` mean?
3. In problem 3355, why is coverage exactly the number of times an index can fall?
4. In problem 1589, why does the largest value belong at the largest frequency?

## Where to go next

The [proof](../explanations/diffarray-proof.md) shows the prefix walk recovers every value exactly. The [contract](../explanations/diffarray-contract.md) states what the class accepts and returns. The [ledger](../worked-examples/diffarray-ledger.md) works the sample and all three problems by hand. Practice is [1893, 3355 and 1589](../problem-sets/diffarray-practice.md), and the reusable template is [Range Update + Final Prefix Sum](../../patterns/range-update-final-prefix.md).

# Prefix-Suffix Combination

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Start with one cut

Take the array `[3, -1, 4, -2, 5, -3]` and ask for the largest total of two runs of neighbouring elements that do not overlap, where the first run lies before the second. Pick a cut between two positions. The best first run must lie entirely to the left of the cut, and the best second run entirely to the right, and the two choices do not affect each other. So the best total for that cut is the best left value plus the best right value. Slide the cut along the array and keep the largest total.

Doing that by rescanning both sides at every cut costs O(n^2). The prefix-suffix combination does it in O(n). One pass from the left stores, for each position, the best run inside everything up to it: `[3, 3, 6, 6, 9, 9]`. One pass from the right stores the best run inside everything from it on: `[9, 7, 7, 5, 5, -3]`. At cut `k`, the answer is `prefix[k - 1] + suffix[k]`. The cuts give `10, 10, 11, 11, 6`, so the best total is `11`, first reached at cut `3`: the left part `[3, -1, 4]` gives `6` and the right part `[-2, 5, -3]` gives `5`. The [worked ledger](../worked-examples/splitpoint-ledger.md) builds every cell one at a time.

This lesson uses the extreme arrays of the previous lesson in a new way. There, one cell on each side was read at a single position. Here, the cell on each side is a value of its own, and the answer is the best sum of the two over every cut.

## What the task asks

The PDF row is Prefix-Suffix Combination, and it names the technique Split-Point Optimisation. The question that decides every problem here is: what is the best value of the left part and of the right part, and how are the two combined at the cut? This row adds its own tested template at [Split-Point Optimisation](../../patterns/split-point-optimisation.md).

- Problem 1013 splits an array into three parts with equal sums. There are two cuts, and the prefix sum must reach a third of the total at the first cut and two thirds at the second.
- Problem 2100 asks for the days that have at least `time` non-increasing days before and `time` non-decreasing days after. A prefix array counts the run ending at each day, a suffix array counts the run starting at each day, and a day is good when both reach `time`.
- Problem 2163 removes a third of the elements and splits the rest in two. A prefix array holds the smallest possible sum of the first part at each cut, a suffix array holds the largest possible sum of the second part, and the answer is the least difference over the cuts.

![Diagram: Prefix-Suffix Combination](../diagrams/18-prefix-suffix-combination.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Pick a cut in the array"] --> B
 B["Best value of the left part"] --> C
 C["Best value of the right part"] --> D
 D["Combine them at the cut"] --> E
 E["Keep the best over all cuts"]
```

</details>


## Cost

Each array costs O(n) time and O(n) space, and the combining pass is O(n). Rescanning both sides at each cut costs O(n^2). Problem 2163 keeps its two arrays with heaps, so it costs O(n log n). The [comparison page](../comparisons/splitpoint-versus-rescan.md) sets the shapes next to each other.

## Mistakes worth naming

- Letting the two runs overlap. The left array must end before the cut and the right array must start at the cut, so the sum at cut `k` is `prefix[k - 1] + suffix[k]`.
- Allowing an empty part. Both parts need at least one element, so the cuts run from `1` to `n - 1`, and the answer is undefined for fewer than two elements.
- Starting the best value at zero when every element is negative. An empty run is not allowed, so the first cell is the first element itself.
- Combining arrays that answer different questions. The left and right arrays must both measure the same kind of value, such as a best run sum, so that adding them makes sense.
- Using the wrong cell on the right of a cut. In problem 2163 the left array at index `k - 1` pairs with the right array at index `k`, not `k + 1`.
- Counting a cut twice in problem 1013. The first cut must come before the second, and the third part must keep at least one element.

## Recognizing it in a problem

The clue is a choice of one cut or two, with an independent best value on each side. The words "split", "partition", "before and after", "two non-overlapping" and "every day has enough on both sides" point here. If the two sides depend on each other, or the cut is not free to move, the independence that makes the arrays work is gone.

## Habits that keep it correct

Say what each side measures and whether it is a sum, a count, a longest run or an extreme. Write the first cell of each array by hand, and check the cut next to each end, where one side is a single element. Name which cell pairs with which: the left cell ends at the cut and the right cell begins at it. Keep sums in `long` when the totals can pass `2^31`.

## Questions to answer before moving on

1. In the sample, why is the total at cut `3` equal to `11`?
2. Why can the best left run and the best right run be chosen independently at one cut?
3. In problem 1013, why must the first cut come at the first place where the prefix sum reaches a third?
4. In problem 2163, why does the left side keep the smallest sums and the right side the largest?

## Where to go next

The [proof](../explanations/splitpoint-proof.md) shows why the cuts cover every pair of runs and why the sides are independent. The [contract](../explanations/splitpoint-contract.md) states what the class accepts and returns. The [ledger](../worked-examples/splitpoint-ledger.md) works the sample and all three problems by hand. Practice is [1013, 2100 and 2163](../problem-sets/splitpoint-practice.md), and the reusable template is [Split-Point Optimisation](../../patterns/split-point-optimisation.md). The previous lesson, [Prefix Minimum / Maximum](17-prefix-minimum-maximum.md), builds the extreme arrays this lesson combines.

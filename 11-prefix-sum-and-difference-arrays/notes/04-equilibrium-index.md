# Equilibrium Index

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Start with the balance point

Take the array `4 1 -1 1 1 -1 6`. Pick position 4, the fifth value. The values before it are `4 1 -1 1`, which add to 5. The values after it are `-1 6`, which add to 5. The two sides balance, and the value at the position itself is on neither side. Position 5 balances too: the left side adds to 6 and the right side is just 6. Position 0 does not: the left side is empty, so its sum is 0, and the right side adds to 7.

A position where the sum before it equals the sum after it is an equilibrium index. This lesson answers three questions about it: where is the leftmost one, where are all of them, and how far from balance is every position.

The PDF names the technique of this row Prefix Sum + Total Sum. This lesson reads that name as using the total of the whole array together with a running prefix sum, so the sum after a position never needs a second loop.

## What the task asks

I get an array and a position, or every position, and I need the sum on each side of it. A loop that adds each side again costs O(n) per position, so O(n squared) for all positions. The total of the array is one number that can be found once.

## The one idea

Let `total` be the sum of all values, and let `left` be the sum of the values before position `i`. The sum after the position is the total minus the left sum minus the value at `i`, so `right = total - left - a[i]`. The position balances when `left == right`, which is when `2 * left + a[i] == total`.

Walk from the left with one running variable. At each position test the condition, then add `a[i]` to `left`. One pass finds the leftmost balance point, all balance points, or the difference `|left - right|` at every position. No array of cells is built, because the right side comes from the total.

![Diagram: Equilibrium Index](../diagrams/04-equilibrium-index.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Add all values once: total"] --> B
 B["Walk right with a running left sum"] --> C
 C["Right side = total - left - value"] --> D
 D["Compare the two sides at each position"]
```

</details>

[Editable diagram](../diagrams/04-equilibrium-index.mmd).

The code is the class [Equilibrium](../src/main/java/atlas/equilibrium/Equilibrium.java). Its `total` method adds the values as `long`, `firstIndex` finds the leftmost balance point, `allIndices` lists every one, `leftRightDifferences` gives the gap at every position, and two more methods answer the average-gap and three-part-split questions of the practice set.

## Three uses

The first use is the balance test itself. For `4 1 -1 1 1 -1 6` the total is 11. At position 4 the left sum is 5, and `11 - 5 - 1 = 5` is the right sum. The leftmost balance point is 4, and the full list is 4 and 5.

The second use is the gap at every position. Problem 2574 asks for `|left - right|` for each position. The same running left sum and the total give each gap in one pass.

The third use is a comparison of averages. In problem 2256 the front part is the first `i + 1` values and the back part is the rest. The front sum is the running sum, and the back sum is the total minus it. The averages divide those sums by the lengths, and the answer is the position with the smallest gap. Problem 1712 cuts the array into three parts. Its left sum and middle sum come from prefix cells, and its right sum is the total minus a prefix cell, so there the cells are needed to search for the second cut.

## A trace of the sample

The ledger on [its own page](../worked-examples/equilibrium-ledger.md) shows the left sum, right sum and gap at every position. The printed run of the class is:

- `total=11 first=4`
- `all=[4, 5] oracle=[4, 5]`
- `gaps=[7, 2, 2, 2, 0, 0, 5] oracle=[7, 2, 2, 2, 0, 0, 5]`
- `minAvg=0 oracle=0`
- `splits=4 oracle=4`

## Cost

One pass to find the total and one pass to walk, so O(n) time. The space is O(1) for the running variable, plus the output array when every position is listed. The [comparison page](../comparisons/equilibrium-versus-prefix-array.md) sets this against a loop per position and a prefix array.

## Mistakes worth naming

- Counting the value at the position on one side. The position itself is on neither side, so the right sum is `total - left - a[i]` and not `total - left`.
- Adding `a[i]` to `left` before the test. The test needs the sum of the values before the position.
- Reading an empty side as missing. An empty side has the sum 0, so the first position can balance when the rest adds to 0, and so can the last.
- Returning a balance point other than the leftmost. When several exist, the question says which one to return.
- Using `int` for the total. The class uses `long`, since a total of large values can pass the `int` range.
- Rounding an average the wrong way. In problem 2256 both averages use integer division, and an empty back part counts as 0.

## Recognizing it in a problem

The cues are the words left sum and right sum, a balance, a pivot or a split where the two sides are compared, and a question asked for every position. If a side is a sum of a fixed array and the other side can be found from the total, one running variable is enough. If the second cut has to be searched for, as in a three-part split, build the prefix cells.

## Habits that keep it correct

Say in words which positions are on the left, which are on the right, and where the value at `i` goes. Write the empty cases first: one value, two values, a first position and a last position. Check the answer for the leftmost, and for all balance points, against a loop on random arrays. The tests in this lesson check 3000 random arrays with small values, where balance points are common.

## Questions to answer before moving on

1. Why is the right sum `total - left - a[i]`?
2. Which of the two sides is empty at the first position, and what is its sum?
3. Why is the running variable enough here, and where did the earlier lesson need cells?
4. In problem 2256, why are both averages rounded down, and why is an empty back part 0?
5. In problem 1712, which parts come from prefix cells and which from the total?

## Where to go next

The [proof page](../explanations/equilibrium-proof.md) turns these claims into an invariant. The [contract page](../explanations/equilibrium-contract.md) fixes the input rules. The [comparison](../comparisons/equilibrium-versus-prefix-array.md) sets the running variable next to a loop and a prefix array. The [worked ledger](../worked-examples/equilibrium-ledger.md) follows the sample position by position. The [practice set](../problem-sets/equilibrium-practice.md) lists three problems, and the solutions are [2574](../solutions/left-right-2574.md), [2256](../solutions/min-average-2256.md) and [1712](../solutions/three-splits-1712.md). The reusable pattern is [Prefix Sum + Total Sum](../../patterns/prefix-sum-total-sum.md).

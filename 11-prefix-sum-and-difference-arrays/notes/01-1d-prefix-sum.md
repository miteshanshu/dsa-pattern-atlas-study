# 1D Prefix Sum

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Start with one array

Take the array `2 -5 1 3 -4 6 -2`. Someone asks for the sum of the middle three values, `-5 1 3`. You add them and get -1. Someone asks again for another range, and again. Each answer costs a loop over the range. If there are many questions, those loops add up.

A prefix array does the adding once. For this array it is `0 2 -3 -2 1 -3 3 1`. The cell at position `i` holds the sum of the first `i` values. The sum of the middle three values is then `pre[4] - pre[1] = 1 - 2 = -1`. One subtraction, whatever the length of the range.

The PDF maps this row to one technique, Cumulative Sum Precomputation.

## What the task asks

I get an array and I want sums over parts of it. The parts can be ranges that begin anywhere, or the front part up to a cut and the back part after it, or the running total as I walk. In each case the sum I need is a difference of two cells of one array, and the array can be built in one pass.

## The one idea

Let `pre[0] = 0` and `pre[i + 1] = pre[i] + a[i]`. Then the array `pre` has one more cell than `a`, and `pre[i]` is the sum of `a[0]` to `a[i - 1]`. The sum of `a[from]` up to but not including `a[to]` is `pre[to] - pre[from]`. The extra cell `pre[0] = 0` is what lets a range that starts at the front use the same rule, with no special case.

![Diagram: 1D Prefix Sum](../diagrams/01-1d-prefix-sum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk the array once"] --> B
 B["pre[i + 1] = pre[i] + a[i]"] --> C
 C["Any range is pre[to] minus pre[from]"] --> D
 D["Each question costs one subtraction"]
```

</details>

[Editable diagram](../diagrams/01-1d-prefix-sum.mmd).

The code is the class [PrefixSum](../src/main/java/atlas/prefix/PrefixSum.java). Its `build` method returns the array of sums, and `trace` returns the same array together with the smallest and largest cell.

## Three ways the array is used

The first use is the range sum. The sum of `a[1..3]` is `pre[4] - pre[1]`. The class method `rangeSum(pre, 1, 4)` prints -1 for the sample, and a direct loop prints the same.

The second use is the cut. If I cut the array before position `i`, the left part has the sum `pre[i]` and the right part has the sum `total - pre[i]`, where the total is the last cell. For the sample the total is 1. The cuts before positions 1 to 6 have left sums 2, -3, -2, 1, -3 and 3. The cut is good when the left sum is at least the right sum, and that happens for the cuts before positions 1, 4 and 6, which is three cuts. Problem 2270 on the practice page asks for this count.

The third use is the running total. The cell `pre[i]` is the total after `i` steps. If the steps start from some value `s`, the total after `i` steps is `s + pre[i]`. The total never goes below 1 when `s + pre[i] >= 1` for every `i`, so the start has to be at least `1 - min(pre)`. For the sample the smallest cell is -3, so the smallest start is 4. Problem 1413 on the practice page asks for this.

## A trace of the sample

The ledger on [its own page](../worked-examples/prefix-sum-ledger.md) shows each cell. The printed run of the class is:

- `prefix=[0, 2, -3, -2, 1, -3, 3, 1] min=-3 max=3`
- `range[1,4)=-1 direct=-1`
- `minStart=4 oracle=4`
- `ways=3 oracle=3`

## Cost

Building costs one pass, so O(n) time and O(n) space for the extra array. Each question after that is O(1). A loop over each range would cost O(n) per question, so for `q` questions the plain loop costs O(n q) and the prefix array costs O(n + q). The [comparison page](../comparisons/prefix-sum-versus-running-total.md) says when a single running variable is enough and no array is needed.

## Mistakes worth naming

- Forgetting the extra cell `pre[0] = 0`. Without it, a range that starts at the front needs a special case, and the cut before position 0 has no cell.
- Mixing inclusive and half-open ranges. The class uses `[from, to)`. With an inclusive end `r` the rule is `pre[r + 1] - pre[l]`.
- Using `int` for the sums. With 100000 values of 100000 each the total is 10,000,000,000, which does not fit. The class stores the sums as `long`.
- Off by one in the cut. A cut before position `i` needs `1 <= i <= n - 1` when both parts must be non-empty.
- Rebuilding the array for every question. The point of the array is to build it once.

## Recognizing it in a problem

The cues are these. The statement asks for sums over many ranges, or a sum on each side of a split point, or the smallest or largest running total. The values may be negative, and the rule still holds, since the array only adds and subtracts. If the array changes between questions, a built array goes stale, and a different structure is needed in a later chapter.

## Habits that keep it correct

Write down what `pre[i]` means before writing the loop: the sum of the first `i` values. Draw the array for a five-value input and read two ranges off it. Test the range rule against a direct loop on random arrays, including the empty range and the full range. The tests in this lesson check 3000 random arrays of length 0 to 13 on every range.

## Questions to answer before moving on

1. Why does the prefix array have one more cell than the input?
2. What is the sum of `a[l..r]` with an inclusive end, in terms of `pre`?
3. How do you get the sum of the right part of a cut from the prefix array?
4. Why must the sums be `long` for large inputs?
5. When is one running variable enough, with no array?

## Where to go next

The [proof page](../explanations/prefix-sum-proof.md) turns these claims into an invariant. The [contract page](../explanations/prefix-sum-contract.md) fixes the input rules. The [comparison](../comparisons/prefix-sum-versus-running-total.md) sets the array next to a running variable and to a loop per question. The [worked ledger](../worked-examples/prefix-sum-ledger.md) follows the sample cell by cell. The [practice set](../problem-sets/prefix-sum-practice.md) lists three problems, and the solutions are [1413](../solutions/step-by-step-1413.md), [2270](../solutions/split-array-2270.md) and [1031](../solutions/two-subarrays-1031.md). The reusable pattern is [Cumulative Sum Precomputation](../../patterns/prefix-sum-precomputation.md).

# Suffix Sum

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Start with the tail

Take the array `5 -2 7 1 -4 3 6` and ask for the sum of everything from position 3 to the end. The values are `1 -4 3 6`, and the sum is 6. Ask again for the tail from position 5, then from position 1. Each answer is a loop over the tail.

A suffix array stores those tails. Walk from the right, and let each cell hold the sum of its own value and everything after it. For this array the cells are `16 11 13 6 5 9 6 0`. The cell at position 3 is 6, with no loop at all.

The PDF names the technique of this row Reverse Cumulative Sum. This lesson uses that name for the same build as in the first row, run from the right: `suf[i] = a[i] + suf[i + 1]`.

## What the task asks

I get an array, or a string of symbols, and I need the sum or count of everything after a point. The point can be a cut, a closing hour or the day a second trade begins. Looking left from the point is easy with a running variable. Looking right needs either a second pass or a suffix array built first.

## The one idea

Let `suf[n] = 0` and `suf[i] = a[i] + suf[i + 1]` for `i` from `n - 1` down to 0. Then `suf[i]` is the sum of `a[i]` up to the last value, and the extra cell `suf[n] = 0` is the empty tail. The sum of `a[l..r]`, both ends included, is `suf[l] - suf[r + 1]`: the tail from `l` minus the tail after `r`.

The suffix array holds the same information as the prefix array of the first row. Each cell is the total minus a prefix cell, `suf[i] = pre[n] - pre[i]`. So the suffix array is not new power. It is the form to reach for when the question reads naturally from the right, and when the build has to run from the right.

![Diagram: Suffix Sum](../diagrams/03-suffix-sum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk the array from the right"] --> B
 B["suf[i] = a[i] + suf[i + 1]"] --> C
 C["Any tail is one cell"] --> D
 D["Any range: suf[l] minus suf[r + 1]"]
```

</details>

[Editable diagram](../diagrams/03-suffix-sum.mmd).

The code is the class [SuffixSum](../src/main/java/atlas/suffix/SuffixSum.java). Its `build` method makes the cells, `inclusive` answers one range, and `countFlags` makes the cells for a list of yes or no flags.

## Three uses

The first use is the tail count after a cut. For the string `011101`, flag each `1`. The suffix counts of ones are `4 4 3 2 1 1 0`. A cut before position 3 leaves two ones on the right, and that is cell 3. Problem 1422 asks for the best cut, where the score is the zeros on the left plus the ones on the right.

The second use is the mixed penalty. In `YYNY`, closing at hour `j` costs the quiet hours before `j` plus the busy hours from `j` on. The busy hours from `j` on are the suffix count of `Y`. The quiet hours before `j` are a running count from the left. Problem 2483 asks for the hour with the smallest penalty.

The third use is a suffix that is not a sum. In problem 123 the best trade that starts at or after day `i` is a maximum, built from the right by keeping the highest price seen so far. It has the same shape as a suffix sum, an accumulation from the right with one cell per day, but the operation is a maximum of profits. The lesson says so, so the technique is not stretched past what it is.

## A trace of the sample

The ledger on [its own page](../worked-examples/suffix-sum-ledger.md) shows each cell and several queries. The printed run of the class is:

- `suffix=[16, 11, 13, 6, 5, 9, 6, 0]`
- `range[2,4]=4 direct=4`
- `tail[3]=6 total=16`
- `split=5 oracle=5 onesFrom=[4, 4, 3, 2, 1, 1, 0]`
- `close=2 oracle=2`
- `profit=6 oracle=6`

## Cost

Building costs one pass, so O(n) time and O(n) space. Each tail or range query costs O(1). For `q` queries the total is O(n + q). The [comparison page](../comparisons/suffix-sum-versus-prefix-sum.md) says when the suffix array is the better form and when a running variable from the left is enough.

## Mistakes worth naming

- Building from the left. The loop for a suffix array has to run from `n - 1` down to 0, because each cell needs the cell after it.
- Dropping the cell `suf[n] = 0`. A range that ends at the last position needs it.
- Using `suf[r] - suf[l]` for a range. That is the sign and the end both wrong. The rule is `suf[l] - suf[r + 1]`.
- Mixing the cut position with the cell. A cut before position `c` leaves the tail `suf[c]`, and the left part is positions 0 to `c - 1`.
- Using `int` for sums of large values. The class stores the sums as `long`.
- Treating a right-to-left maximum as a sum. In problem 123 the cells are maxima, and subtracting two of them means nothing.

## Recognizing it in a problem

The cues are a question about everything after a point, a cut where the right side matters, or a choice that depends on what is still to come. If the right side can be turned into a count or a sum of a fixed array, build the cells from the right. If the left side is all that matters, a running variable is enough.

## Habits that keep it correct

Write down what `suf[i]` means before writing the loop: the sum of the values from position `i` on. Draw the cells for a five-value input and read one tail and one range. Check the relation `suf[i] = total - pre[i]` on a few cells. Test the fast answer against a direct loop on random arrays. The tests in this lesson check every range of 2000 random arrays of length 1 to 15.

## Questions to answer before moving on

1. Why does the loop for the cells run from the right?
2. What is the sum of `a[l..r]` in terms of `suf`?
3. How is `suf[i]` related to the prefix array of the first row?
4. In problem 2483, which part of the penalty comes from the suffix array and which from a running count?
5. Why is the profit scan in problem 123 not a suffix sum?

## Where to go next

The [proof page](../explanations/suffix-sum-proof.md) turns these claims into an invariant. The [contract page](../explanations/suffix-sum-contract.md) fixes the input rules. The [comparison](../comparisons/suffix-sum-versus-prefix-sum.md) sets the suffix array next to the prefix array and a running variable. The [worked ledger](../worked-examples/suffix-sum-ledger.md) follows the sample cell by cell. The [practice set](../problem-sets/suffix-sum-practice.md) lists three problems, and the solutions are [1422](../solutions/split-score-1422.md), [2483](../solutions/shop-closing-2483.md) and [123](../solutions/two-trades-123.md). The reusable pattern is [Reverse Cumulative Sum](../../patterns/reverse-cumulative-sum.md).

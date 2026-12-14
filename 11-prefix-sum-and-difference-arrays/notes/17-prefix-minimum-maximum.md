# Prefix Minimum / Maximum

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Start with one question

Take the array `[2, 1, 4, 3, 6, 5, 8, 7]` and ask: what is the largest value among the first five elements? Then ask it for the first six, the first seven and every other prefix. The direct way rescans each prefix. A prefix maximum array answers all of them from one pass. Write `pmax[i]` for the largest of `a[0..i]`. Each cell is the larger of the cell before it and the new element, so `pmax` is `[2, 2, 4, 4, 6, 6, 8, 8]`. The same pass with the smaller value gives `pmin`, `[2, 1, 1, 1, 1, 1, 1, 1]`, and a pass from the right gives the suffix versions: `smax` is `[8, 8, 8, 8, 8, 8, 8, 7]` and `smin` is `[1, 1, 3, 3, 5, 5, 7, 7]`. The [worked ledger](../worked-examples/prefixextreme-ledger.md) builds all four one cell at a time.

This is the prefix sum of the earlier lessons with the sum replaced by a maximum or a minimum, and one fact changes. A sum can be taken apart again by subtraction, so two prefix sums give any range. A maximum cannot: knowing that the largest of the first three is `9` and the largest of the first five is `9` does not tell you the largest of positions `3` and `4`. So prefix and suffix extremes answer questions about a prefix or a suffix, or about what lies on each side of a position, and they do not answer an arbitrary middle range.

## What the task asks

The PDF row is Prefix Minimum / Maximum, and it names the technique Precomputed Extremes. The question that decides every problem here is: what must be known about each side of a position, and is it a largest or a smallest value? This row adds its own tested template at [Precomputed Extremes](../../patterns/precomputed-extremes.md).

- Problem 2908 asks for the smallest sum of a mountain triplet. For each possible peak, the smallest value before it and the smallest value after it are one cell each from `pmin` and `smin`.
- Problem 1014 scores a pair of spots as `values[i] + i` plus `values[j] - j`. For each later spot, the best earlier partner is the prefix maximum of `values[i] + i`, which needs one running variable, not an array.
- Problem 915 asks for the smallest cut where every left element is at most every right element. That holds exactly when the prefix maximum of the left is at most the suffix minimum of the right.

![Diagram: Prefix Minimum / Maximum](../diagrams/17-prefix-minimum-maximum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Say what each side must know"] --> B
 B["Largest or smallest, from which end"] --> C
 C["One pass builds each array"] --> D
 D["Read both sides at one position"]
```

</details>


## Cost

Each array costs O(n) time and O(n) space, and each read is O(1). Rescanning a prefix per position costs O(n) per read, so O(n^2) overall. Problem 1014 needs only the running value, so it uses O(1) space, and problems 2908 and 915 each keep one or two arrays. The [comparison page](../comparisons/prefixextreme-versus-rescan.md) sets the shapes next to each other.

## Mistakes worth naming

- Treating a prefix maximum like a prefix sum and subtracting two cells. A maximum has no inverse, so the difference of two cells means nothing.
- Reading the cell at the position itself when the question is about the other elements. In problem 2908 the smallest value before a peak is `pmin[j - 1]`, and the smallest value after it is `smin[j + 1]`.
- Skipping the strictness test. A mountain needs both neighbours strictly below the peak, so a smallest value equal to the peak does not count.
- Pairing a spot with itself in problem 1014. The running value must be updated after it is used for the current spot, not before.
- Comparing with a strict inequality in problem 915. The rule is at most, so equal values may sit on both sides of the cut.
- Starting the cut at zero in problem 915. Both parts must be non-empty, so the left length starts at `1`.

## Recognizing it in a problem

The clue is a condition on every element before a position, or every element after it, expressed as a largest or a smallest value. The words "smallest on the left", "best earlier partner", "every left value is at most every right value" and "largest so far" point here. If the question is about an arbitrary middle range, or the array changes between questions, these arrays do not apply.

## Habits that keep it correct

Decide which side each question needs and whether it is a largest or a smallest. Write down the first cell, which is the first element itself. Check a position next to each end by hand, where one side is empty. Keep the arrays in `int`, since an extreme is one of the elements.

## Questions to answer before moving on

1. In the sample, why is `pmax[4]` equal to `6`?
2. Why can two prefix maximums not give the maximum of a middle range?
3. In problem 2908, why is the smallest value on each side the only one worth checking for a given peak?
4. In problem 915, why does `max(left) <= min(right)` say that every pair is in order?

## Where to go next

The [proof](../explanations/prefixextreme-proof.md) shows why each cell is exact and why the split rule holds. The [contract](../explanations/prefixextreme-contract.md) states what the class accepts and returns. The [ledger](../worked-examples/prefixextreme-ledger.md) works the sample and all three problems by hand. Practice is [2908, 1014 and 915](../problem-sets/prefixextreme-practice.md), and the reusable template is [Precomputed Extremes](../../patterns/precomputed-extremes.md). The earlier [1D Prefix Sum lesson](01-1d-prefix-sum.md) builds the sum form of the same pass.

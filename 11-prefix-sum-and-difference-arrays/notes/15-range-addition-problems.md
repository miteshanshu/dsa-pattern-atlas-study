# Range Addition Problems

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Start with one question

Take a line of ten zeros, indexed `0` to `9`, and apply three range additions: add `2` to positions `1` through `4`, add `3` to positions `3` through `6`, add `1` to positions `6` through `8`. Then ask three things: how many positions are above zero, what is the largest value, and where does it first appear. The direct way walks every position of every range. The Imos method, the same difference array as the previous lessons but used as a counting tool across many problems, writes two marks per range and answers all three questions from one running prefix.

Write `diff` of one extra cell. An inclusive update `[l, r, delta]` lands as two marks: `diff[l] += delta` and `diff[r + 1] -= delta`. One running sum over `diff` gives every position's value. On the sample the line ends as `[0, 2, 2, 5, 5, 3, 4, 1, 1, 0]`, with `8` positions above zero, largest value `5`, first at position `3`. The [worked ledger](../worked-examples/imos-ledger.md) builds it mark by mark.

## What the task asks

The PDF row is Range Addition Problems, and it names the technique Difference Array / Imos Method. The [Difference Array lesson](13-difference-array.md) taught the batch and its proof; this lesson is the problem-solving side. The question that decides every problem here is: what is the axis, and what does a range on it mean? This row adds its own tested template at [Difference Array / Imos Method](../../patterns/imos-method.md).

- Problem 2848 puts the axis on the number line itself. A car is a range of points, and a point is covered when its running total is above zero.
- Problem 1674 puts the axis on the possible target sums. Each pair of numbers prices every target sum at zero, one or two moves, and each price is a range of sums.
- Problem 798 puts the axis on the rotation index, and the axis is a circle. Each element loses its point on a cyclic range of rotations, and a range that wraps past the end is split in two.

![Diagram: Range Addition Problems](../diagrams/15-range-addition-problems.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Pick the axis the answer lives on"] --> B
 B["Turn each fact into an inclusive range"] --> C
 C["Two marks per range, split at a wrap"] --> D
 D["One running sum prices every point"] --> E
 E["Read the count, minimum or maximum"]
```

</details>


## Cost

Each range costs O(1) marks and the sweep costs O(axis length), so q ranges over an axis of length m cost O(q + m) against O(q * m) for painting. Problem 2848 has an axis of at most one hundred points. Problem 1674 has an axis of at most `2 * limit` target sums, up to `2 * 10^5`, with four marks per pair. Problem 798 has an axis of `n` rotations, up to `10^5`, with at most two ranges per element. The [comparison page](../comparisons/imos-versus-direct-marks.md) sets the shapes next to each other.

## Mistakes worth naming

- Marking the stop at `r` instead of `r + 1`. The range is inclusive, so the subtraction belongs one past its end; marking `r` shortens every range by one point.
- Forgetting the spare cell. A range ending at the last point writes its stop mark one past the axis, so the marks array needs one extra cell.
- Letting a wrapped range go negative. In problem 798 a range whose start is after its end must be split into `[start, n - 1]` and `[0, end]`, and writing it as one range marks the wrong points.
- Treating the sweep as pricing when it is counting. In problem 1674 the running total is a cost against a baseline of two moves per pair, so the answer is the baseline plus the lowest running total, not the highest.
- Skipping the zero element in problem 798. An element with value `0` never loses its point, and its would-be range has length zero, which the class must not mark.
- Reading a value before the sweep. Until the running sum runs, `diff[i]` is the change of the total, not the value at `i`.

## Recognizing it in a problem

The clue is many inclusive ranges over one axis, with the answer read after all of them are known: a coverage count, the best point, the smallest cost. The words "every point covered by" or "for every choice of value" point here. If the ranges are not known up front, or reads interleave with updates, the batch shape does not apply.

## Habits that keep it correct

Decide the axis first and write down its smallest and largest point. Size the marks to one extra cell. Write every mark before the sweep starts. Test a wrapped range by hand on a three-point circle. Keep the running total in `long` for a general batch.

## Questions to answer before moving on

1. In problem 2848, why is `diff[car[1] + 1]` decremented rather than `diff[car[1]]`?
2. In problem 1674, why does every pair get a baseline of two moves?
3. In problem 798, which rotations make element `x` at index `i` lose its point?
4. Why is the lowest running total the answer in problems 1674 and 798?

## Where to go next

The [proof](../explanations/imos-proof.md) shows the sweep recovers every value and the wrapped split is exact. The [contract](../explanations/imos-contract.md) states what the class accepts and returns. The [ledger](../worked-examples/imos-ledger.md) works the sample and all three problems by hand. Practice is [2848, 1674 and 798](../problem-sets/imos-practice.md), and the reusable template is [Difference Array / Imos Method](../../patterns/imos-method.md).

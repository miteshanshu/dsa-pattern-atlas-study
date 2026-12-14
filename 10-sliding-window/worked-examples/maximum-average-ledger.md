# Trace exact sums before naming the average

[Chapter](../README.md) | [Repository](../../README.md)

## One input, several output questions

Use [8, -4, 9, 3, -2, 7] with width 3. There are 6 - 3 + 1 = 4 candidates. The first sum is 8 - 4 + 9 = 13. A double is not needed to compare any of them. The [main lesson](../notes/03-maximum-average-subarray.md) returns an original half-open range and its exact sum, while the [running-sum proof](../patterns/average-running-sum.md) explains why these are all the candidates.

## The rolling pass

The first row is built directly. Every later row subtracts the outgoing value from the previous sum, then adds the incoming value. The values in the table are signed numbers, so removing -4 adds four to the retained total.

| Start | Out | In | Sum | Best start |
| --- | --- | --- | --- | --- |
| 0 | none | first 3 | 13 | 0 |
| 1 | 8 | 3 | 8 | 0 |
| 2 | -4 | -2 | 10 | 0 |
| 3 | 9 | 7 | 8 | 0 |

At start 1, sum becomes 13 - 8 + 3 = 8. At start 2, it becomes 8 - (-4) + (-2) = 10. At start 3, it becomes 10 - 9 + 7 = 8. The current sum falls, rises and falls again. No monotonic-sum assumption is used.

The exact candidate means are 13/3, 8/3, 10/3 and 8/3. They share denominator 3, so the greatest numerator, 13, determines the greatest mean. The returned witness is [0, 3), not the final window [3, 6). Keeping only the last sum would answer a different question.

## The prefix check

The exact prefixes are [0, 8, 4, 13, 16, 14, 21]. Their differences P[3] - P[0], P[4] - P[1], P[5] - P[2] and P[6] - P[3] give 13, 8, 10 and 8. This recomputes the same candidate set through a different representation. The nested-sum baseline adds each group directly. Neither baseline should simply call the rolling method, because then agreement would not independently check its index update.

## A threshold is a different answer

For threshold 4 and width 3, compare every sum to 3 * 4 = 12. Only 13 qualifies. The answer is the count 1, not the maximum mean 13/3 and not the number of elements in the best window. A threshold equal to a window mean qualifies because the comparison is greater-than-or-equal.

For threshold -1 on the separate window [-2, -1], the exact mean is -3/2, which does not qualify. Truncating first gives -1 and would incorrectly pass the test. The [arithmetic guide](../patterns/average-exact-selection.md) proves why the signed core compares the sum to a long product instead.

## The centered output

With radius 1, the width is again 3, but the result now belongs to the center of each complete window. Starts 0, 1, 2 and 3 correspond to centers 1, 2, 3 and 4. The positive sums divide as 13/3 = 4, 8/3 = 2, 10/3 = 3 and 8/3 = 2 under integer truncation. Centers 0 and 5 lack a full neighborhood. The returned array is [-1, 4, 2, 3, 2, -1]. This method does not choose a best center, because its task asks for every complete center.

## Read the compiled output

The [demo source](../src/main/java/atlas/window/MaximumAverageDemo.java) runs those three questions on the same untouched input. After the chapter tests, run `java -cp 10-sliding-window/target/classes atlas.window.MaximumAverageDemo` from the repository root. Its actual output is:

```text
range = [0, 3)
exact mean = 13/3
display mean = 4.333333333333333
windows averaging at least 4 = 1
centered truncated = [-1, 4, 2, 3, 2, -1]
```

A decimal ending in repeated threes is an approximation of 13/3. It does not mean the algorithm updated a floating sum. To test that distinction, change the input to full-int values and compare the exact witness before its displayed double. On an equal-sum input, check the earliest start as well as the numerical mean.

## Visual explanation

![Diagram: Trace exact sums before naming the average](../diagrams/maximum-average-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[First three values
sum 13 at start 0] --> B[Remove 8 add 3
sum 8]
 B --> C[Remove negative 4 add negative 2
sum 10]
 C --> D[Remove 9 add 7
sum 8]
 D --> E[Best exact numerator 13
same denominator 3]
 E --> F[Range zero through three exclusive
mean 13 divided by 3]
```

</details>

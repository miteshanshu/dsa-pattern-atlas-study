# Maximum Average Subarray: keep the denominator fixed

[Chapter](../README.md) | [Repository](../../README.md)

## The useful question comes before the division

I first check whether every candidate has exactly the same positive length. For width k, two window means are S1/k and S2/k. Multiplication by positive k preserves order, so S1/k > S2/k exactly when S1 > S2. This is why a maximum-average problem can use an exact running sum. It is not a rule for arbitrary ratios.

This source row maps to Fixed Window + Running Sum. The earlier [maximum-sum lesson](02-maximum-sum-of-size-k.md) supplies useful background, but the output and arithmetic decisions here still need an explanation. The [array traversal](../../04-arrays/README.md), [prefix sums](../../patterns/prefix-sum.md) and [fixed-window lesson](01-fixed-size-sliding-window.md) are the prerequisites. The full chapter index preserves later source rows separately.

## A precise model

The core receives an int array and a positive width. Items may be negative. A candidate is an original contiguous half-open range [start, start + width). At least one complete window is required for a mean. A width larger than the array returns Optional.empty(), not a made-up average of zero. Null is rejected. Width zero or negative is rejected because there is no positive denominator to compare.

The answer records start, endExclusive and the exact long sum. Its exact mean is the fraction sum/length. The fraction is not normalized, and the result does not retain the input array. Equal sums keep the earliest original start. The asDouble method is approximate display, not the value used to select a winner. Read the [arithmetic guide](../patterns/average-exact-selection.md) before deciding what a double result promises.

## Start with independent windows

For every start from zero through n - k, add the next k items from scratch. Every legal candidate occurs once, so comparing their sums is sufficient. This costs O((n - k + 1) * k) time and O(1) working storage. For k = n, there is only one candidate and the cost is O(n), not an unavoidable quadratic cost. The problem is repeated work between overlapping candidates, not a missing correctness argument.

A prefix table is another valid alternative. Store P[0] = 0 and P[i + 1] = P[i] + values[i]. A candidate sum is P[start + k] - P[start]. Building the table and checking every start costs O(n) time with O(n) auxiliary storage. This is useful when later work needs arbitrary interval queries. One sequential pass over one width does not need all those prefixes.

## Remove only the repeated work

Build the first real k-item sum and initialize best to that sum. If every candidate is negative, zero is not an available candidate. For each incoming right index, remove values[right - k], then add values[right]. The k - 1 shared items need no new work.

The [rolling invariant](../patterns/average-running-sum.md) separates three claims. The retained sum represents the current legal window. Every legal candidate is examined. Best represents the largest sum examined, with its earliest start. The denominator proof then transfers that result to means. None of these claims needs nonnegative items or a sum-based shrinking rule.

## Complete ordinary Java template

This class compiles without repository imports. It returns an approximate mean and rejects a missing window. The richer [core](../src/main/java/atlas/window/MaximumAverageWindow.java) instead returns an Optional exact witness and also supplies independently recomputed and prefix alternatives.

```java
public final class FixedAverage {
    private FixedAverage() { }

    public static double maximumAverage(int[] values, int width) {
        java.util.Objects.requireNonNull(values, "values");
        if (width <= 0 || width > values.length) {
            throw new IllegalArgumentException("a positive fitting width is required");
        }
        long sum = 0;
        for (int i = 0; i < width; i++) sum += values[i];
        long best = sum;
        for (int right = width; right < values.length; right++) {
            sum -= values[right - width];
            sum += values[right];
            if (sum > best) best = sum;
        }
        return (double) best / width;
    }
}
```

The long accumulator is deliberate. Writing sum += values[right] - values[right - k] would first form an int difference, which can overflow before reaching long. The template uses two operations on long state. Casting after an overflowing int calculation is too late.

## Follow actual values

For [8, -4, 9, 3, -2, 7] and k = 3, the exact sums are 13, 8, 10 and 8. The earliest range [0, 3) wins with exact mean 13/3. The [numeric ledger](../worked-examples/maximum-average-ledger.md) traces each removal, addition, best decision and centered output. The compiled demo prints:

```text
range = [0, 3)
exact mean = 13/3
display mean = 4.333333333333333
windows averaging at least 4 = 1
centered truncated = [-1, 4, 2, 3, 2, -1]
```

## Costs and output ownership

Initialization touches k items. The remaining n - k items each trigger constant work, so a fitting input takes O(n) time. The scalar rolling state and one returned record use O(1) storage. The input array is existing random-access storage. A true stream must remember the item leaving the window, usually with an O(k) ring buffer. Calling this an O(1)-memory streaming algorithm would hide that requirement.

The centered helper returns an n-item array, so its output costs O(n) even though its additional working state is constant. Its fill and rolling pass take O(n). Prefix storage is separate from output storage and is not constant.

## Boundaries and failed transfers

Width one selects the maximum item. Width n has one candidate. A single-element array is ordinary input. Duplicate best sums keep the first start because the update uses strict greater-than. Empty arrays have no fitting positive-width mean. Full-int values need long sums and separate outgoing/incoming operations. Returned records remain unchanged if a caller later edits the original array, but that is not a promise about concurrent mutation during a method call.

For [10, 0, 10], the best exact-two mean is 5, while the whole three-item mean is 20/3. The larger sum and larger mean are no longer equivalent across different lengths. See the [model comparison](../comparisons/average-fixed-and-variable.md). A sorted array is not needed, and sorting would destroy the candidate adjacency.

## Practice and revision

The [practice route](../problem-sets/maximum-average-practice.md) distinguishes a double optimum, an exact threshold count and centered truncated integer outputs. Easy 643 and Medium 1343 reuse existing original solutions unchanged. Medium 2090 has a new original solution. Hard 644 is metadata-verified only and is not an implemented solution.

Explain why the denominator must be fixed and positive. Derive the outgoing index without guessing. Show a negative input that defeats best = 0. Explain the difference between (double) sum / k and (double) (sum / k). State the exact object returned by each core method and the extra memory needed by a true stream. Run the [core tests](../src/test/java/atlas/window/MaximumAverageWindowTest.java) and [practice tests](../src/test/java/atlas/window/MaximumAveragePracticeTest.java), then return to the [chapter](../README.md). Local tests are not an online judge verdict or personal solve history.

## Visual explanation

![Diagram: Maximum Average Subarray: keep the denominator fixed](../diagrams/03-maximum-average-subarray.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Require one fixed
positive width] --> B[Compare exact sums
not rounded means]
 B --> C[Build first real window
including negative totals]
 C --> D[Remove outgoing item
add incoming item]
 D --> E[Strict improvement
keeps earliest witness]
 E --> F[Keep exact sum and length
divide only for display]
```

</details>

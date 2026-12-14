# Trapping Rain Water, settle a column with two known bounds

[Chapter](../README.md) | [Repository](../../README.md)

I do not need the tallest wall on the whole right side before I can settle every left column. I need a known right wall high enough to certify the left limit. That distinction is the reason the two-pointer method works. The running maximum is evidence about one side, not a guess about the unseen middle.

This source row maps to Two Pointers + Running Maximum. The earlier [array lesson](../../04-arrays/notes/23-trapping-rain-water.md) introduced several rainwater methods, and [native 42](../solutions/rain-42.md) already has a separate original judge solution. Neither automatically completed this later source row. Here I derive a precise inclusive-bound state, a standalone template, actual work counts and its transfer limits.

## What is being counted

A nonnegative int array describes solid bars of width one in their original order. Rain can escape at either end. For each index i, define L[i] as the maximum height from 0 through i, and R[i] from i through n-1. The depth above i is `min(L[i], R[i]) - height[i]`. Both maxima include i, so no negative clamp is needed. A strict-left definition would need different edge handling.

Water above either wall maximum would escape to that side. Every height below the lower wall maximum and above the current solid bar is enclosed on both sides. That proves the formula. Sum all these depths. It is not the largest rectangle formed by two selected walls. Interior bars occupy space here. On [3,0,3], trapped water is 3 while the endpoint container area is 6.

Read [array indexing](../../04-arrays/notes/01-array-traversal.md), [maximum tracking](../../04-arrays/notes/03-maximum-and-minimum-element.md), [linear time](../../02-time-and-space-complexity/notes/07-linear-complexity-o-n.md) and the [container proof](10-container-with-most-water.md) first. A maximum is a summary value, a pointer is an index and a settled column will never be charged again.

## Start with repeated scans

For each i, scan its inclusive prefix and suffix. Their maxima give the formula directly. Across the n columns, those scans read n(n+1) heights. Reading height[i] again for subtraction makes the core's diagnostic count n(n+2). Validation reads another n heights. The baseline is Theta(n squared) time and O(1) auxiliary space, with no copied slices.

Store all inclusive prefix and suffix maxima to avoid recomputation. Two passes fill the summaries and one sums the depths. This is Theta(n) time and Theta(n) auxiliary space. It remains useful when I want visible bounds for every column. Removing these arrays requires a proof, not merely two indices.

## Exact state before the branch

Let [left,right] be the unprocessed inclusive interval. At the top of each iteration, extend leftMax with height[left] and rightMax with height[right]. Now leftMax is the exact maximum over [0,left], and rightMax over [right,n-1]. Every column outside the interval has its final contribution in total. The pointers never move backward, so previously seen values remain in their respective maxima.

If leftMax <= rightMax, the full suffix maximum for left is at least rightMax. It is therefore at least leftMax. The full prefix maximum for left is exactly leftMax, so its limiting level is exactly leftMax. Add leftMax-height[left], then move left. A hidden taller bar can raise the full suffix maximum but cannot change that minimum. If rightMax is smaller, the symmetric proof settles right.

Equal maxima cause no deadlock. This implementation chooses left on a tie. At the meeting index, both summaries have been updated and the same proof still applies. Process it once, then left becomes greater than right. There are exactly n iterations, even when every depth is zero. Each iteration reads two endpoint heights, including rereading the stationary endpoint and reading the same slot twice at a meeting. This is a height-read model, not the count of all machine operations.

## Actual six-column trace

For [4,2,0,3,2,5], both inclusive bounds are updated before each branch. Right stays at index 5 while left settles indices 0 through 4. The depths are 0,2,4,1,2. At index 5 the left bound rises to 5 and its depth is 0. Total is 9. The [worked ledger](../worked-examples/running-rainwater-ledger.md) includes both official profiles and the exact state transitions.

The earlier native 42 formulation starts with both boundary bars already settled. It compares old bounds, moves inward, updates the moved-to bound and adds that new column. The array chapter instead compares outside-range bounds before reading its current column. Both are valid with their own invariants. Do not move one line between formulations and keep the old proof. This lesson uses update-both, compare, settle-current, move, with left <= right.

## A second constant-space route

Find the first global maximum index. A scan from the left up to that peak always has a sufficient right wall, namely the peak. Its running left maximum determines each left depth. Scan from the right down to the peak with the symmetric rule. The peak itself is dry. This split method takes Theta(n) time and O(1) auxiliary space too. Two-pointer convergence is not the only way to achieve those bounds. The [comparison](../comparisons/rainwater-boundaries-and-objectives.md) shows what each method finalizes.

## Complete Java 17 implementation

[RunningRainWater](../src/main/java/atlas/twopointers/RunningRainWater.java) includes the scan baseline, prefix/suffix, inclusive running bounds, peak split and detached depth output. Null and negative input are rejected. Empty arrays return zero or an empty profile. Caller arrays are never changed. Arbitrary nonnegative int heights are allowed, a wider contract than official 42.

```java
package atlas.twopointers;

import java.util.Objects;

/** Read-only unit-width terrain. Nonnegative int heights, long total. */
public final class RunningRainWater {
    private RunningRainWater() {}

    /** Algorithm height reads exclude the shared validation pass and output writes. */
    public record Result(long volume, long heightReads, long settledColumns) {}

    public static Result rescan(int[] height) {
        validate(height);
        long total = 0, reads = 0;
        for (int i = 0; i < height.length; i++) {
            int left = 0, right = 0;
            for (int j = 0; j <= i; j++) { left = Math.max(left, height[j]); reads++; }
            for (int j = i; j < height.length; j++) { right = Math.max(right, height[j]); reads++; }
            total += Math.min(left, right) - height[i];
            reads++;
        }
        return new Result(total, reads, height.length);
    }

    public static Result prefixSuffix(int[] height) {
        validate(height);
        int n = height.length;
        int[] prefix = new int[n], suffix = new int[n];
        int maximum = 0;
        for (int i = 0; i < n; i++) { maximum = Math.max(maximum, height[i]); prefix[i] = maximum; }
        maximum = 0;
        for (int i = n - 1; i >= 0; i--) { maximum = Math.max(maximum, height[i]); suffix[i] = maximum; }
        long total = 0;
        for (int i = 0; i < n; i++) total += Math.min(prefix[i], suffix[i]) - height[i];
        return new Result(total, 3L * n, n);
    }

    public static Result twoPointers(int[] height) {
        validate(height);
        return settle(height, null);
    }

    /** New depth slots. This output costs O(n) space; scalar twoPointers allocates no array. */
    public static int[] depths(int[] height) {
        validate(height);
        int[] output = new int[height.length];
        settle(height, output);
        return output;
    }

    private static Result settle(int[] height, int[] output) {
        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0;
        long total = 0, reads = 0, columns = 0;
        while (left <= right) {
            int leftHeight = height[left], rightHeight = height[right];
            reads += 2;
            // These inclusive summaries match the current endpoints before the branch.
            leftMax = Math.max(leftMax, leftHeight);
            rightMax = Math.max(rightMax, rightHeight);
            if (leftMax <= rightMax) {
                int depth = leftMax - leftHeight;
                total += depth;
                if (output != null) output[left] = depth;
                left++;
            } else {
                int depth = rightMax - rightHeight;
                total += depth;
                if (output != null) output[right] = depth;
                right--;
            }
            columns++;
        }
        return new Result(total, reads, columns);
    }

    /** A known global peak is a sufficient opposite wall on each outward side. */
    public static Result splitAtPeak(int[] height) {
        validate(height);
        int n = height.length;
        if (n == 0) return new Result(0, 0, 0);
        int peak = 0, highest = height[0];
        long reads = 1;
        for (int i = 1; i < n; i++) {
            int current = height[i]; reads++;
            if (current > highest) { highest = current; peak = i; }
        }
        long total = 0;
        int maximum = 0;
        for (int i = 0; i < peak; i++) {
            int current = height[i]; reads++;
            maximum = Math.max(maximum, current);
            total += maximum - current;
        }
        maximum = 0;
        for (int i = n - 1; i > peak; i--) {
            int current = height[i]; reads++;
            maximum = Math.max(maximum, current);
            total += maximum - current;
        }
        return new Result(total, reads, n);
    }

    private static void validate(int[] height) {
        Objects.requireNonNull(height, "height");
        for (int value : height) if (value < 0) throw new IllegalArgumentException("negative height");
    }
}
```

## Actual compiled output

```text
rescan Result[volume=9, heightReads=48, settledColumns=6]
prefix Result[volume=9, heightReads=18, settledColumns=6]
pointers Result[volume=9, heightReads=12, settledColumns=6]
peak Result[volume=9, heightReads=11, settledColumns=6]
depths [0, 2, 4, 1, 2, 0]
unchanged [4, 2, 0, 3, 2, 5]
wide 4294967294
l=0 r=5 L=4 R=5 settle=0 depth=0 total=0
l=1 r=5 L=4 R=5 settle=1 depth=2 total=2
l=2 r=5 L=4 R=5 settle=2 depth=4 total=6
l=3 r=5 L=4 R=5 settle=3 depth=1 total=7
l=4 r=5 L=4 R=5 settle=4 depth=2 total=9
l=5 r=5 L=5 R=5 settle=5 depth=0 total=9
```

From the repository root run `mvn -pl 09-two-pointers-technique -am clean verify`, then `java -cp 09-two-pointers-technique/target/classes atlas.twopointers.RunningRainWaterDemo`. The [standalone template](../templates/CertifiedRainColumns.java) compiles separately and has no Maven/package dependency. Its complete code and proof are in the [pattern guide](../patterns/certified-rain-columns.md).

## Costs and arithmetic

The scalar pointer method is Theta(n) time including validation, O(1) auxiliary space. The returned Result record is constant-sized. The profile method uses the same settlement walk but allocates n new output slots. It is O(1) auxiliary space excluding output, O(n) total returned storage. Each depth fits int; the sum may not. For [Integer.MAX_VALUE,0,0,Integer.MAX_VALUE], the total is 4294967294. A Java array has at most Integer.MAX_VALUE indexed elements, so `n * 2147483647` is less than Long.MAX_VALUE when multiplied as long. No floating-point conversion is needed.

| Method | Algorithm height reads | Auxiliary storage |
| --- | --- | --- |
| Repeated scans | n(n+2) | O(1) |
| Prefix/suffix | 3n | Two n-slot arrays |
| Inclusive bounds | 2n | O(1) |
| Peak split | 2n-1 if n>0 | O(1) |

All rows add n validation reads. The counters count indexed height reads in these implementations, not comparisons, writes, allocation zeroing or elapsed time. The [demo](../src/main/java/atlas/twopointers/RunningRainWaterDemo.java) confirms 48,18,12,11 reads on six bars. Smaller diagnostic counts alone do not establish a faster program.

## Practice and revision

The [practice route](../problem-sets/running-rainwater-practice.md) uses existing original Easy 1299, Medium 739 and Hard 42 solutions. Increasing hints and the [transfer explanation](../explanations/running-rainwater-transfer.md) keep strict suffix maxima, pending warmer indices and inclusive water bounds separate. No online acceptance or personal solved history is claimed.

Explain why a hidden middle wall cannot invalidate a settled contribution. State exactly when each maximum is updated. Give a counterexample to using immediate neighbors. Explain why sorting changes drainage and why a new profile is not constant total space. Prove termination with right-left+1. Compare the state here with native 42 before reusing its loop. Weighted bars, two-dimensional escape and an online stream need their own contracts and proofs; they are not silently handled by this unit-width implementation.

## Visual explanation

![Diagram: 11-trapping-rain-water](../diagrams/11-trapping-rain-water.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Unresolved left through right<br/>Outside contributions are final"] --> B["Update BOTH inclusive maxima<br/>L from left, R from right"]
 B --> C["Compare L and R<br/>Choose left if L is at most R<br/>Otherwise choose right"]
 C --> D["Chosen side has the smaller bound<br/>Opposite wall is sufficient"]
 D --> E["Add bound minus current bar<br/>Settle exactly that column"]
 E --> F["Move chosen pointer inward<br/>Repeat while left is at most right"]
 F --> G["No unresolved columns<br/>Return long sum"]
```

</details>

[Editable diagram](../diagrams/11-trapping-rain-water.mmd).

# Certified rain columns, the running-bound pattern

[Chapter](../README.md) | [Repository](../../README.md)

I look for this pattern when every position needs the lower of two directional bounds, but a known bound from the other side is enough to make one contribution final. The data is an ordered, read-only, nonnegative elevation profile. I am summing per-position depths, not searching for an endpoint pair or maintaining a valid sliding window.

## Recognition and preconditions

Use the complete [main lesson](../notes/11-trapping-rain-water.md) to derive the water formula. A finite one-dimensional unit-width profile gives inclusive prefix and suffix maxima. If a problem has holes to escape sideways in a grid, an unresolved stream with no right boundary, or weighted column widths, this template is not an answer without changes. Heights must retain their original order. Duplicates and zeros are ordinary valid bars.

## Derive the state

The direct solution rescans both sides at each i. Prefix/suffix arrays make those maxima explicit. For a scalar sum, retain leftMax and rightMax instead. At each step update them through the current endpoints. Compare the summaries, not a stale version from a different loop. If leftMax <= rightMax, the left prefix is exact and the right summary is a witnessed lower bound on the full suffix maximum for left. Thus the minimum of the two full bounds is leftMax. Settle left once. The symmetric rule settles right.

The invariant combines exact outside contributions with exact inclusive endpoint summaries. Initialization is safe for empty input because the loop is skipped. Preservation follows from the witnessed wall and monotone pointer movement. Termination follows because one inclusive unresolved slot disappears every iteration. At the end the unresolved interval is empty, so the accumulated sum is complete. Ties go left only for deterministic traces, not because right would be wrong.

## Template implementation, standalone Java 17

This file has no package, input scanner or core-class dependency. Compile it with `javac CertifiedRainColumns.java`; a caller invokes `CertifiedRainColumns.total(height)`. The ordinary LeetCode method remains separately explained in [native 42](../solutions/rain-42.md). This template returns long for the wider local int-height contract.

```java
import java.util.Objects;

/** Independent Java 17 template, not a judge Solution class. */
public final class CertifiedRainColumns {
    private CertifiedRainColumns() {}

    public static long total(int[] height) {
        Objects.requireNonNull(height, "height");
        for (int value : height) if (value < 0) throw new IllegalArgumentException("negative height");
        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0;
        long total = 0;
        while (left <= right) {
            leftMax = Math.max(leftMax, height[left]);
            rightMax = Math.max(rightMax, height[right]);
            if (leftMax <= rightMax) {
                total += leftMax - height[left];
                left++;
            } else {
                total += rightMax - height[right];
                right--;
            }
        }
        return total;
    }
}
```

## How to adapt it safely

First state the per-position formula. Then define what each summary includes, and at what moment it becomes exact. Put the summary update before the branch only if your proof uses inclusive current endpoints. Put pointer movement after settlement if your interval includes the current endpoints. Prove the changed contribution when adapting the objective; a familiar while loop is not enough.

The code takes Theta(n) time with a validation scan and n settlement steps. It uses O(1) auxiliary space and does not modify input. long protects the total while each nonnegative depth fits int. If a caller needs every depth, allocate an explicit output array as [the core](../src/main/java/atlas/twopointers/RunningRainWater.java) does, and name its O(n) cost.

## Why similar loops differ

The existing native 42 code starts from settled boundary bars and compares the old bounds before moving inward. This template instead updates both current endpoints and includes the meeting column in its unprocessed interval. The array chapter compares summaries of outside ranges, updates one side and settles that current slot. These are three valid timing conventions, not interchangeable lines. A branch comparing current heights can also be valid with a separate historical-barrier invariant. A source claiming that every max-comparison version fails is wrong.

On [4,2,0,3,2,5], this template settles index 0 first, then 1,2,3,4,5. On [5,4,1,2], it settles right index 3, then index 2 with depth 1, then the remaining dry columns. Trace both before using the template from memory. The [ledger](../worked-examples/running-rainwater-ledger.md) checks actual outputs. The [comparison](../comparisons/rainwater-boundaries-and-objectives.md) explains why container dominance cannot stand in for this proof.

## Visual explanation

![Diagram: certified-rain-columns](../diagrams/certified-rain-columns.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Per-column formula<br/>min of full inclusive maxima minus bar"] --> B["Exact left prefix bound L<br/>Known right suffix wall R"]
 B --> C["When L is at most R<br/>Full right maximum cannot be below L"]
 C --> D["Minimum of full bounds is L<br/>Hidden middle cannot lower a known wall"]
 D --> E["One left contribution is final<br/>Right case is symmetric"]
 E --> F["Move only after charging that index<br/>Unresolved count drops by one"]
```

</details>

[Editable diagram](../diagrams/certified-rain-columns.mmd).

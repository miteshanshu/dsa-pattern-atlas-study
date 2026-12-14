# Two-anchor occurrence boundaries

The recognition clue is a count of four distinct positions whose sum falls below a threshold. If reordering preserves the question, sorting lets two fixed positions leave a monotone pair domain. I can credit a whole row rather than enumerate each partner. This is not the unique-value Four Sum output rule.

## Preconditions and state

The standalone template expects a non-null, prevalidated nondecreasing int array. It does not clone or sort. That keeps the inner pattern visible, but callers must supply its ordering promise. The general [library](../src/main/java/atlas/twopointers/TwoAnchorQuadruples.java) owns validation, copying and sorting. The template reads input only. Negative values and duplicates are legal. Null and concurrent mutation are outside the template contract. Fewer than four positions produce zero.

At fixed first<second, the unresolved suffix is a triangular pair domain left<=u<v<=right. If sum(first, second, left, right)<target, each partner v in left+1.. right also qualifies. Their count is right-left. Those pairs all have the same smallest unresolved occurrence left, so no other credited row owns them. If the current sum fails, every possible u paired with right is at least as large as left. Retiring right loses no qualifying pair.

![Diagram: Two-anchor occurrence boundaries](../diagrams/two-anchor-occurrence-boundaries.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Fix first and second occurrence"] --> B["left = second+1; right = n-1"]
 B --> C{"Complete sum < target?"}
 C -->|yes| D["Credit right-left partners for this left"]
 D --> E["Advance left"]
 C -->|no| F["Retire right; its entire column fails"]
 E --> G{"left < right?"}
 F --> G
 G -->|yes| C
 G -->|no| H["Reset suffix for next anchor pair"]
```

</details>

[Editable source](../diagrams/two-anchor-occurrence-boundaries.mmd).

## Template implementation

```java
import java.math.BigInteger;

/** Prevalidated nondecreasing int input. Count four-position sums strictly below a long target. */
public final class TwoAnchorBoundary {
    private TwoAnchorBoundary() {}
    public static BigInteger countBelow(int[] sorted, long target) {
        BigInteger count = BigInteger.ZERO;
        for (int first = 0; first < sorted.length - 3; first++) {
            for (int second = first + 1; second < sorted.length - 2; second++) {
                int left = second + 1, right = sorted.length - 1;
                while (left < right) {
                    long sum = (long) sorted[first] + sorted[second] + sorted[left] + sorted[right];
                    if (sum < target) {
                        count = count.add(BigInteger.valueOf(right - left));
                        left++;
                    } else right--;
                }
            }
        }
        return count;
    }
}
```

## Worked boundary

Use sorted [-2,-1,0,0,1,2], target 0. Anchors-2,-1 and left 0/right 2 give sum-1. Credit 3 partners for that left, not one. Advance to the next 0 and credit 2. Advance to 1; sum 0 fails the strict test, so retire 2 and finish. These anchors contribute 5. Anchors-2,0 with suffix 0,1,2 have sum 0 at endpoints, so retire 2, then sum-1 credits 1. Later anchor pairs add 0. Total 6.

A <=0 query also accepts equality. It counts 9 selections here. The interval [-1,1] uses <=1 minus <-1 and returns 9. The [demo](../src/main/java/atlas/twopointers/TwoAnchorQuadruplesDemo.java) and independent four-loop tests check these totals.

## Proof and cost

Every quadruplet has one first/second owner. Inside that owner, rows credited after left movement are disjoint. Columns discarded after right movement contain no valid pair. Each step shortens the suffix, proving termination and complete counting. Equal values do not change the occurrence ownership, so neither anchor nor endpoint duplicates are skipped.

The template performs O(n cubed) comparisons in general. Count additions have bit cost rather than a universal constant cost. It uses a few indices and O(B) count storage; the supplied array is borrowed, not allocated. The checked library adds copy, sort and its workspace. A quartic original-index enumerator remains the independent baseline.

## Variants and failure conditions

Change < to <= consistently for an inclusive upper boundary. Subtract strict lower counts from inclusive upper counts for an interval. Do not compute lower-1. Exact equality instead needs run products or choose(width,2), as in the [main note](../notes/05-four-sum.md). A minimum error objective must record current error before retiring candidates and needs its own proof.

The movement fails on unsorted input. Sorting fails for order-sensitive index constraints. Adding right-left on equality fails when interior values differ. For unique value answers, repeated occurrence rows intentionally overcount. Use the existing [unique-value guide](../../problem-sets/four-sum-unique-values.md) instead.

Practise Medium 18 for unique output, then compare the Easy 1995 and Hard 2552 order-sensitive routes in the [practice page](../problem-sets/two-anchor-quadruples-practice.md). Explain the input promise before reusing the template.

[Chapter](../README.md) | [Repository](../../README.md)

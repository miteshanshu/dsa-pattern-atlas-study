# Endpoint-family dominance

This pattern removes a family of candidates after recording a bound that covers every member. For the container score, an endpoint is the family key. Its farthest surviving partner already gives the largest possible width, and a shorter endpoint caps every partner height.

[Source note](../notes/10-container-with-most-water.md) | [Chapter](../README.md) | [Repository](../../README.md)

## Recognition and preconditions

There must be fixed ordered positions, nonnegative heights and an objective equal to positive width times the smaller endpoint height. Heights need not be sorted. A pair problem alone is not enough. I need an endpoint-specific upper bound for every skipped partner.

For h[l]<=h[r] and l<k<r, width(l,k)*min(h[l],h[k]) <= width(l,k)*h[l] <= width(l,r)*h[l]. Thus recording(l,r) covers every remaining pair using l. The symmetric argument covers r when it is shorter. If an argument only says the next pair might improve, it has not established this family bound.

## Visual certificate

![Diagram: endpoint-family-template](../diagrams/endpoint-family-template.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Fixed ordered positions and nonnegative heights"] --> B["For each endpoint: can I bound all partners?"]
 B --> C{"Container cap and shrinking width?"}
 C -->|Yes| D["Measure candidate, then retire bounded family"]
 C -->|No| E["Do not force this pointer rule"]
 D --> F["Best bounds every excluded pair"]
 F --> G["Empty candidate interval certifies optimum"]
```

</details>

[Editable source](../diagrams/endpoint-family-template.mmd).

## Baseline, choice and proof

All-pairs enumeration is quadratic and complete. The optimized scan starts with the full interval, records the current score and retires a shorter endpoint. The invariant says every excluded pair is bounded by best. Every move preserves it and decreases the active gap. At exhaustion no pair is left unaccounted for. A recorded witness attains best.

The greedy choice concerns safe retirement, not locally maximizing the next score. On [2,9,1,8], candidate scores 6,16,1 produce best 16. The final low score does not undo the certificate for earlier discarded families.

## Template implementation

This full class is independent of the repository core and uses only the Java standard library. Its contract is unit-spaced nonnegative int heights, long area and no input mutation. Empty and singleton return 0. The core additionally returns witnesses and work counts and supports ordered physical coordinates.

```java
public final class EndpointFamilyTemplate {
    private EndpointFamilyTemplate() {}

    /** Unit-spaced nonnegative int heights, no mutation, zero for fewer than two walls. */
    public static long maximumArea(int[] heights) {
        java.util.Objects.requireNonNull(heights, "heights");
        for (int height : heights)
            if (height < 0) throw new IllegalArgumentException("negative height");
        int left = 0, right = heights.length - 1;
        long best = 0;
        while (left < right) {
            long current = ((long) right - left) * Math.min(heights[left], heights[right]);
            if (current > best) best = current;
            // Record the widest remaining partner before retiring its shorter endpoint.
            if (heights[left] <= heights[right]) left++;
            else right--;
        }
        return best;
    }
}
```

## Worked example

For [1,100,100], measure(0,2), area 2. The height 1 wall caps its only nearer partner at 1, so retire 0. The next pair(1,2) has area 100. A rule that moves the taller right endpoint first sees area 1 and misses 100. The [failure comparison](../comparisons/container-score-contracts.md) separates current-area observations from valid deletion rules.

## Variants and costs

Equal-height endpoints can move either way after their pair is recorded. Skipping consecutive heights no greater than the recorded cap removes more dominated families without changing O(n) time. One-step traversal measures n-1 pairs when n>=2; all-pairs measures n(n-1)/2. The template validates first and then scans, so complete time is O(n), auxiliary space O(1).

Strictly increasing physical coordinates keep the same proof if width is their difference. This requires different arithmetic and input checks, shown in the full source note. Negative heights, slanted lines, arbitrary pair scores or all-tie enumeration are outside this template. Do not apply its output contract to those tasks.

## Practice and revision

Use [verified practice](../problem-sets/container-dominance-practice.md). Explain why zeros invalidate a strict-decrease claim, why sorting changes the objective, why saving only the last score fails and why an arbitrary tie-break is not all optimum pairs. Compare [convergence](../notes/01-opposite-direction-two-pointers.md), [sorted pair sum](../notes/03-pair-sum-in-sorted-array.md) and [the earlier endpoint guide](../../patterns/opposite-endpoint-container.md). Each movement needs its own proof.

# Validation, range ownership and real flip positions

[Sliding Window](../README.md) | [Repository root](../../README.md)

## The checked call owns its snapshot

The reusable API clones a nonnull int array and checks every value is 0 or 1. Negative budgets are rejected; budgets larger than length are valid. Validation is whole-input even if a short answer or whole-array answer looks immediate. A call with [1,1,2] and Integer.MAX_VALUE is rejected rather than returning length 3.

Empty input returns Range(0,0,0). With budget zero and all zeros, no positive range is feasible and the same canonical empty is returned. All positive ranges use [start,end), length=end-start and the exact zero count. Equal longest lengths choose the smaller start. This is an at-most budget: extra unused flips are not required.

Range validates nonnegative ordered positions and a plausible zero count, but it cannot know an array it never received. Plan copies its flip-index list, checks the count matches range.zeros and requires strictly increasing positions inside the range. These are shape checks, not semantic source verification. A caller can construct a plausible Plan whose index points at a one in some unrelated source. Only producer methods build a plan from their validated snapshot.

## Plan construction and memory

plan first finds the repaired best range, then walks that range and collects its zero positions in ascending original order. Flipping exactly those source zeros is sufficient and necessary to make that chosen range ones. It need not spend the entire budget. The input is not changed. Returned lists cannot be edited, and changing the caller's array after the call does not change the range or list. Concurrent mutation during cloning is outside the guarantee.

The snapshot costs O(n). The plan retains O(z) integer positions for z zeros in the chosen range. The scan has O(1) scalar state but that does not make the full checked call constant-space. Plan construction adds one linear pass, so total time remains O(n).

trace records one repaired Step per right endpoint until cap is reached and continues the complete scan. inspected always equals n. retained steps are O(min(cap,n)); each contains the then-current best Range, not a full copy of the input. A negative cap is rejected. Shape validation on Step and Trace does not authenticate a caller's fabricated history.

## Integer limits

Range lengths and counts never exceed the input's int length. The code avoids budget+1 and prefix+budget. zeroBlocks checks budget against zero count first. prefixSearch uses Math.addExact for n+1 and an upper midpoint based on distance. Allocation failure is still possible; arithmetic checks do not promise unlimited memory. No long sum is needed because this cost counts bits rather than arbitrary weights.

Changing the model to weighted nonnegative repair costs could use a long budget and sum, but that is another contract. Negative repair costs break monotone rejection. Fixed-width bit flips change other positions and require parity, not merely counting initial zeros. Use the [operation comparison](../comparisons/flips-budget-versus-deletion-and-parity.md) before adapting the template.

## Visual reasoning

![Diagram: Validation, range ownership and real flip positions](../diagrams/flips-contract-plan.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
A["Clone and validate all binary values"] --> B["Find earliest longest affordable range"]
B --> C["Scan only chosen source range"]
C --> D["Collect actual zero indices in order"]
D --> E["Immutable Plan: range plus flip positions"]
E --> F["Shape checks are not source provenance"]
```

</details>

The [editable diagram](../diagrams/flips-contract-plan.mmd) and [SVG export](../diagrams/flips-contract-plan.svg) keep this argument separate from the other guides.

# Equality belongs to the prefix being skipped

[Main note](../06-searching-algorithms/notes/06-upper-bound.md) · [Repository](../README.md)

Use `[1,3,3,3,8,12]`, target three. Returning an equal position would look plausible but answer the wrong question. Eight at index four is the first strictly greater value.


![Diagram: Equality belongs to the prefix being skipped](diagrams/upper-bound-equal-block-and-sentinel.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values 1,3,3,3,8,12; target 3"] --> B["Bounds 0 to 6: index 3 is equal"]
 B --> C["Skip equality: low becomes 4"]
 C --> D["Bounds 4 to 6: index 5 is greater"]
 D --> E["Keep candidate: high becomes 5"]
 E --> F["Bounds 4 to 5: index 4 is greater"]
 F --> G["high becomes 4; return index 4"]
```

</details>

## Exact loop trace

| Unknown range | Probe | Update |
| --- | --- | --- |
| `[0,6)` | index 3, value 3 | Equality rejected, low becomes 4. |
| `[4,6)` | index 5, value 12 | Greater accepted, high becomes 5. |
| `[4,5)` | index 4, value 8 | Greater accepted, high becomes 4. |

At convergence, positions zero through three are at most target and positions four onward are greater. Returning one, two or three could be correct for exact search but not upper bound. The diagnostic API records each row before updating bounds.

## No successor and all successors

For target twelve, probe index three then five. Both are at most twelve, so low moves four then six. Return six without reading values at six. End is a coordinate, not a value or an instruction to wrap.

For target zero every value qualifies. Probe indices three, one and zero, each moving high left. Return zero. For absent target four, return four even though four is absent. Lower and upper boundaries coincide for this absent value.

## Nonzero subrange

Search `[2,5)` with target three. Its values are `[3,3,8]`. Middle three is equal, so low becomes four. Middle four is greater, so high becomes four. Return absolute index four, not local offset two. Count at most is `4-2=2`; count greater is `5-4=1`.

Searching `[4,4)` returns four immediately. Both selected counts are zero. No midpoint is read. Values outside the range are irrelevant to the result and checked-order validation.

## Two boundaries enclose equals

Lower three is one; upper three is four. Equal indices occupy `[1,4)`. For absent four, both boundaries are four. Subtracting one from upper without checking membership would point at a three and falsely call it an occurrence of four.

Official 34 therefore computes lower, checks equality, then uses upper minus one. Its [solution](../solutions/upper-bound-744-34-and-1385.md) preserves that absence check. This application is not completion of later Atlas06.07.

## Numeric safety and ownership

No int value exceeds `Integer.MAX_VALUE`. The upper-bound result for that target is end. An int target increment would wrap to minimum and could return beginning instead. The library uses direct comparison with a long threshold, including both long extremes.

Trace construction copies the step list. Clearing its source list later cannot erase recorded steps, and returned steps cannot be cleared. Search does not copy the input array because it never writes to it. Concurrent input changes can still invalidate reasoning; immutable trace ownership does not imply thread safety.

Predict the answer for all-equal input with equal, smaller and larger targets. Recompute the nonzero-range count if from changes to three. Explain why accepted middle remains a candidate. The [comparison](../comparisons/upper-bound-lower-bound-and-exact-search.md) contrasts this with an equality-returning loop.

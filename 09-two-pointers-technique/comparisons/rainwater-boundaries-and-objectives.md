# Rainwater bounds and look-alike objectives

[Chapter](../README.md) | [Repository](../../README.md)

I choose the state after deciding what becomes final. The same pair of inward-moving indices can certify a sum contribution, eliminate candidate pairs or swap two destinations. Pointer direction does not identify the proof.

## Column sum or one rectangle

[Rainwater](../notes/11-trapping-rain-water.md) sums depths above solid bars. [Container With Most Water](../notes/10-container-with-most-water.md) maximizes one endpoint rectangle and ignores the interior bar shapes. On [3,0,3], these answers are 3 and 6. Sorting terrain would destroy both problems' original widths or adjacency. A sorted two-sum rule is not useful here.

## Four ways to obtain the same rainwater sum

Repeated scanning is the direct baseline, quadratic time with constant state. Prefix/suffix stores exact inclusive bounds, linear time with linear auxiliary arrays. Running-bound convergence keeps two inclusive summaries, settling one column per iteration in linear time and constant auxiliary space. Global-peak split first finds a known maximum, then scans inward from each outer end up to it, also linear time and constant auxiliary space.

A monotonic stack is a different existing [array-chapter method](../../patterns/monotonic-stack-basins.md): it closes horizontal layers when a taller right wall arrives. Its linear total work comes from each index being pushed and popped at most once, with linear worst-case storage. One popped rectangle is not necessarily an entire puddle. These alternatives are independent methods, not stages every program runs.

## Three valid timing conventions

The [new template](../templates/CertifiedRainColumns.java) updates both current endpoint maxima before comparison, settles the current smaller-bound endpoint, then moves. It starts with every column unresolved and uses left <= right.

The [existing native 42](../solutions/rain-42.md) starts with the two edge bars settled. It compares bounds, moves inward, updates the newly reached bar and adds its contribution. Its left < right condition fits that state. The earlier [array core](../../04-arrays/src/main/java/atlas/arrays/RainWater.java) instead compares maxima of processed outside ranges, reads the selected current bar, updates that side and settles it. A new record bar contributes zero even if it overtakes the old opposite bound. Each convention needs its own invariant.

A current-height comparison also has correct formulations. Its proof needs the historical opposite-wall guarantee, not the unsupported claim that a current bar comparison alone orders arbitrary remembered maxima. Do not label all current-height variants wrong, or all max-comparison variants wrong. Name precisely which ranges and update order the code uses.

## Output and transfer limits

A scalar pointer walk uses constant auxiliary state. Returning n column depths requires n output slots. It need not require two extra maximum arrays; our core writes each slot when its contribution becomes final. The returned array is detached, not a view of terrain. Changing it does not alter the input or future calls.

Easy 1299 asks for a strict-right maximum and overwrites the input. Medium 739 asks for the distance to the first strictly warmer future day, so an unresolved index stack matters. Hard 42 sums depths using two inclusive bounds. They share directional information, not interchangeable answers. The [transfer guide](../explanations/running-rainwater-transfer.md) names the differences.

A stream without a final right wall cannot generally finalize all water from a left maximum alone. A 2D grid can leak along paths not represented by one left/right line. Variable bar widths need an explicit width model and arithmetic bounds. This lesson intentionally implements none of those extensions.

## Visual explanation

![Diagram: rainwater-objectives](../diagrams/rainwater-objectives.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 subgraph R[Rainwater column methods]
 direction TB
 A["Rescan inclusive bounds<br/>Quadratic time, constant state"]
 B["Prefix and suffix arrays<br/>Linear time, linear arrays"]
 C["Running certified bounds<br/>Linear time, constant state"]
 D["Split at global peak<br/>Linear time, constant state"]
 A ~~~ B
 B ~~~ C
 C ~~~ D
 end
 subgraph O[Different objectives]
 direction TB
 E["Container: maximum pair rectangle<br/>Retire dominated endpoint families"]
 F["Stack: newly closed water layers<br/>Charge each index push and pop"]
 E ~~~ F
 end
 R ~~~ O
```

</details>

[Editable diagram](../diagrams/rainwater-objectives.mmd).

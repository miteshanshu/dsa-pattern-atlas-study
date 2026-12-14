# Area, witnesses and physical widths

A correct maximum area does not settle every possible output contract. I check tied witnesses and horizontal geometry separately.

[Main note](../notes/10-container-with-most-water.md) | [Chapter](../README.md) | [Repository](../../README.md)

## Zero ties are real pairs

For [0,0,0,0], all six pairs have area 0. Enumeration visits(0,1) first and retains it. One-step convergence visits(0,3) first and retains it. Run skipping also records(0,3), then skips to a meeting point in one scored iteration. Both witnesses are valid. An area 0 result is not automatically a no-pair result.

Empty input and one wall do have no pair, so their indices are(-1,-1). Initial best=-1 lets the first zero-area legal pair replace that sentinel. Returning area 0 alone cannot distinguish those contracts.

## Visual certificate

![Diagram: container-ties-geometry](../diagrams/container-ties-geometry.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose the output and width contract"] --> B{"Which question?"}
 B -->|Witness| C["Four zero walls: all six pairs tie"]
 C --> D["Enumeration gives 0,1; convergence gives 0,3"]
 B -->|Geometry| E["Coordinates 0,1,100; heights 10,10,1"]
 E --> F["Physical width gives100; index width gives10"]
 D --> G["Any witness is not all witnesses"]
 F --> H["Ordered positions keep proof; width must be real"]
```

</details>

[Editable source](../diagrams/container-ties-geometry.mmd).

## Equality does not need lookahead

If both endpoints have height c, the recorded widest pair bounds every narrower pair keeping either endpoint. Either endpoint can move. Both can move for the area/any-witness contract. Looking at the next heights is unnecessary for correctness. It also cannot make the walk enumerate every optimum.

For n zero heights there are n(n-1)/2 maximizing pairs. Any API that returns them all needs quadratic output in this case. A linear one-witness algorithm cannot silently promise that different result.

## Nonuniform coordinates change the answer

Take positions[0,1,100] and heights[10,10,1]. The legal scores are(0,1)=10, (0,2)=100 and(1,2)=99. Physical maximum is 100. If I mistakenly use index distance instead, the scores become 10,2,1 and return 10.

The same retirement proof still works with physical widths because strictly increasing coordinates make every interior partner closer. The first cap 1 candidate at(0,2) has width 100 and area 100. Retiring 2 removes only narrower cap-at-most 1 alternatives. This is an extension derived from the inequality, not the official unit-spacing problem.

## Full-int geometry needs subtraction care

Coordinates Integer.MIN_VALUE and Integer.MAX_VALUE differ by 4294967295, not-1. Cast before subtracting. With both heights 2147483647, area is 9223372030412324865. This is below Long.MAX_VALUE, but an int difference or product would already have wrapped. The core's width helper makes the cast before subtraction. It does not accept arbitrary long coordinates.

## Reject rather than silently reorder

Coordinate and height arrays need equal lengths. Coordinates must strictly increase, so duplicates and descending pairs reject. Heights must be nonnegative. Null rejects. The methods neither sort pairs nor clone and silently repair input. Arrays remain unchanged on every successful call.

The [demo](../src/main/java/atlas/twopointers/ContainerDominanceDemo.java) prints area 49, the two zero-tie witnesses, physical 100 versus unit 10 and the full-int area. Predict the output first, then run it. The [practice route](../problem-sets/container-dominance-practice.md) keeps official problem promises separate from these checked-library extensions.

# Which pairs did one move remove?

I can audit the greedy walk by naming the endpoint family removed at each step. This is more useful than looking only at a growing best value.

[Main note](../notes/10-container-with-most-water.md) | [Chapter](../README.md) | [Repository](../../README.md)

## Input and all-pairs baseline

Use heights[2,9,1,8] at positions 0,1,2,3. The six distinct pairs score: (0,1)=2, (0,2)=2, (0,3)=6, (1,2)=1, (1,3)=16 and(2,3)=1. The maximum is 16 at(1,3). This enumeration is an independent way to check the following trace.

## Visual certificate

![Diagram: container-family-trace](../diagrams/container-family-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Heights 2,9,1,8; active 0 to 3"] --> B["Pair 0,3: area6; best6"]
 B --> C["Retire0: its two nearer partners are bounded"]
 C --> D["Pair 1,3: area16; best16"]
 D --> E["Retire3: pair 2,3 is bounded"]
 E --> F["Pair 1,2: area1; best remains16"]
 F --> G["Retire2; no distinct active pair remains"]
```

</details>

[Editable source](../diagrams/container-family-trace.mmd).

## Entry 1: active[0,3]

The current width is 3 and cap is 2. Record area 6 and best 6. Because left is shorter, every nearer partner of 0 has cap at most 2 and width at most 2. Pair(0,1) and pair(0,2) cannot beat 6. Retire 0. Three pairs using 0 have now been measured or bounded.

## Entry 2: active[1,3]

Width 2 and cap 8 produce 16. Save best 16 and witness(1,3). Right is shorter. Its only remaining nearer partner is 2, with width 1 and cap at most 8. Pair(2,3) cannot beat 16. Retire 3. Already excluded pairs remain bounded because best did not decrease.

## Entry 3: active[1,2]

Width 1 and cap 1 produce 1. Keep best 16. Right is shorter again. After retiring 2 the active indices meet at 1, so no distinct pair remains. Pair(1,2) was measured directly. All six pairs are accounted for without pretending every area was calculated by the linear algorithm.

## Counts and invariant

The one-step walk measures 3 pairs and retires 3 endpoints. It bounds 3 other pairs. Generally the measured pairs and retired families partition the original n(n-1)/2 pairs when each family is assigned to its first retired endpoint. This is a proof device, not an extra quadratic collection stored by the implementation.

Every excluded pair is at most best. Initially this is vacuous. Record first, then discard the bounded family. At the end everything is excluded and the saved witness achieves best. That is why a later candidate 1 cannot invalidate an earlier answer 16.

## Run-skipping variant

For the same input the first cap 2 can retire 0 and then stops at height 9; the right endpoint height 8 stays. The next cap 8 at(1,3) records 16, retires 3 and skips the intervening height 1 at 2. It measures 2 pairs, not 3, and still retires 3 endpoints. Skipping does not promise a particular constant-factor saving on every input.

## Questions to check

Why must area be recorded before advancing? Which pair certifies all remaining partners of a discarded endpoint? What changes at cap 0? Can I count all tied witnesses from this trace? Why not? Run the core's three methods and compare pair counts while allowing traversal-specific witnesses. See [ties and geometry](container-ties-and-coordinates.md).

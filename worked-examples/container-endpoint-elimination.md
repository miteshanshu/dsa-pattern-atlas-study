# Trace measured pairs and eliminated families

I want a trace that explains the missing pairs, not only the pairs a pointer loop happens to visit. Use heights `[2,9,1,8]`. The baseline measures six legal pairs. The one-endpoint scan measures three. The other three are not ignored without reason; each belongs to a family bounded by an earlier measurement.

## Enumerate the baseline first

| Pair | Width | Cap | Area |
| --- | --- | --- | --- |
| 0,1 | 1 | 2 | 2 |
| 0,2 | 2 | 1 | 2 |
| 0,3 | 3 | 2 | 6 |
| 1,2 | 1 | 1 | 1 |
| 1,3 | 2 | 8 | 16 |
| 2,3 | 1 | 1 | 1 |

The maximum area is sixteen at `(1,3)`. The proof of the optimized walk must show why none of its skipped pairs can do better.

## First measurement removes the left family

Start at `(0,3)`, area six. The left height two is shorter than the right height eight. Any other pair retaining position zero has usable height at most two and width at most two. Its area is at most four, already bounded by six. The actual skipped areas at `(0,1)` and `(0,2)` are two and two.

Save `(0,3)` as the current best and remove endpoint zero. The active interval becomes `[1,3]`. Every pair outside that interval is now bounded by the saved best.

## Second measurement removes the right family

Measure `(1,3)`, area sixteen. Update best and witness to sixteen and `(1,3)`. The right height eight is shorter than the left height nine. Any closer partner for right endpoint three has width at most one and usable height at most eight, so no such pair can beat sixteen. The remaining skipped pair `(2,3)` actually has area one.

Remove endpoint three. The active interval becomes `[1,2]`.

## Third measurement finishes the active interval

Measure `(1,2)`, area one. Do not replace best sixteen with the current area. Remove the shorter right endpoint two. The endpoints meet at one, so no distinct active pair remains.

We measured `(0,3)`, `(1,3)` and `(1,2)`. We bounded `(0,1)`, `(0,2)` and `(2,3)`. These are all six legal pairs, with no missing family. The returned pair attains sixteen, so this is an attainable maximum rather than only an upper bound.

![Diagram: container endpoint elimination](diagrams/container-endpoint-elimination.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Active 0..3; measure 0,3 = 6"] --> B["Discard family 0,1 and 0,2; each at most 6"]
 B --> C["Active 1..3; measure 1,3 = 16"]
 C --> D["Discard family 2,3; at most 16"]
 D --> E["Active 1..2; measure 1,2 = 1"]
 E --> F["Endpoints meet; saved pair 1,3 gives 16"]
```

</details>

[Editable source](diagrams/container-endpoint-elimination.mmd).

## Why moving the taller endpoint is not justified

Use `[1,100,100,1]`. The widest pair `(0,3)` has area three. If a wrong rule moves the taller endpoint and chooses right on equality, it next measures `(0,2)` with area two. Right is now taller, so the same wrong rule removes it, then measures `(0,1)` with area one. It returns three and never measures the true optimum `(1,2)`, area one hundred.

The correct rule chooses left on the first equal pair, then removes the shorter right height one, reaching `(1,2)`. The mistake is not that narrowing width is bad. Every inward scan narrows width. The mistake is deleting a family without a valid cap proof.

## Equality and witness contracts

For `[0,0,0]`, the baseline's first legal pair is `(0,1)`, so it keeps that zero-area witness. The one-endpoint scan first measures `(0,2)` and keeps it. An equality branch that moves both ends also keeps `(0,2)`, then ends without measuring `(0,1)`.

All three methods return the same optimal numeric area. They intentionally need not return the same pair. An interview request for every maximum pair or a particular tied pair changes the task. It cannot be satisfied merely by changing `>` to `>=` without proving that the desired witness is visited.

## Check the longer official trace

For `[1,8,6,2,5,4,8,3,7]`, ordinary left-on-equality areas are `8,49,18,40,24,6,10,4`. Equal-endpoints-together areas are `8,49,18,40,12,10,2`. Both retain `(1,8)` and area forty-nine. The ordinary method measures eight pairs; the equal-end method measures seven and removes eight endpoints in total.

The best is found early, but the complete API still validates and scans rather than claiming early optimality without a bound. Read the [full note](../04-arrays/notes/24-container-with-most-water.md) for actual implementation, output counters and input policies.

## Reproduce the compiled demo

Run from the repository root after the normal Java 17 build:

```sh
mvn --batch-mode clean verify
java -cp 04-arrays/target/classes atlas.arrays.WaterContainersDemo
```

The actual eight output lines are:

```text
all pairs: Work[area=49, left=1, right=8, candidates=36, moves=0]
one endpoint: Work[area=49, left=1, right=8, candidates=8, moves=8]
equal ends together: Work[area=49, left=1, right=8, candidates=7, moves=8]
zero-area all-pairs witness: Work[area=0, left=0, right=1, candidates=3, moves=0]
zero-area inward witness: Work[area=0, left=0, right=2, candidates=2, moves=2]
container area: 8
trapped volume: 4
full-int area: 4294967294
```

The library uses long area. Its checked official adapter returns int only at the bounded judge interface. Neither method mutates input. The counter differences are expected and are not evidence that one implementation inspected every pair.

## Questions to answer without the table

Which pairs disappear when endpoint zero is removed? Every still-active pair using zero, not pairs whose two endpoints remain inside. Why is the second maximum retained after area drops to one? Best records all measured history. What proves skipped pairs are safe? Each is bounded by a candidate already included in best. Does skipping an optimum always break correctness? It breaks all-optimum enumeration, but a maximum-area method can skip tied witnesses while retaining one optimum.

[Endpoint pattern](../patterns/opposite-endpoint-container.md) | [Container versus rain water](../comparisons/container-vs-trapped-rain-water.md) | [Practice](../problem-sets/container-endpoint-contracts.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)
